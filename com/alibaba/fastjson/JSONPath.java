package com.alibaba.fastjson;

import com.GlobalProxyLancet;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexerBase;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.serializer.FieldSerializer;
import com.alibaba.fastjson.serializer.JavaBeanSerializer;
import com.alibaba.fastjson.serializer.ObjectSerializer;
import com.alibaba.fastjson.serializer.SerializeConfig;
import com.alibaba.fastjson.util.TypeUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Pattern;

/* loaded from: classes49.dex */
public class JSONPath implements JSONAware {
    public static ConcurrentMap<String, JSONPath> pathCache = new ConcurrentHashMap(128, 0.75f, 1);
    public boolean hasRefSegment;
    public ParserConfig parserConfig;
    public final String path;
    public Segment[] segments;
    public SerializeConfig serializeConfig;

    /* loaded from: classes48.dex */
    public interface Filter {
        boolean apply(JSONPath jSONPath, Object obj, Object obj2, Object obj3);
    }

    public enum Operator {
        EQ,
        NE,
        GT,
        GE,
        LT,
        LE,
        LIKE,
        NOT_LIKE,
        RLIKE,
        NOT_RLIKE,
        IN,
        NOT_IN,
        BETWEEN,
        NOT_BETWEEN,
        And,
        Or,
        REG_MATCH
    }

    public interface Segment {
        Object eval(JSONPath jSONPath, Object obj, Object obj2);

        void extract(JSONPath jSONPath, DefaultJSONParser defaultJSONParser, Context context);
    }

    public String getPath() {
        return this.path;
    }

    @Override // com.alibaba.fastjson.JSONAware
    public String toJSONString() {
        return JSON.toJSONString(this.path);
    }

    public static class JSONPathParser {
        public char ch;
        public boolean hasRefSegment;
        public int level;
        public final String path;
        public int pos;

        public static boolean isDigitFirst(char c) {
            if (c == '-' || c == '+') {
                return true;
            }
            return c >= '0' && c <= '9';
        }

        public char getNextChar() {
            return this.path.charAt(this.pos);
        }

        public boolean isEOF() {
            if (this.pos >= this.path.length()) {
                return true;
            }
            return false;
        }

        public void next() {
            String str = this.path;
            int i = this.pos;
            this.pos = i + 1;
            this.ch = str.charAt(i);
        }

        public long readLongValue() {
            int i = this.pos - 1;
            char c = this.ch;
            if (c == '+' || c == '-') {
                next();
            }
            while (true) {
                char c2 = this.ch;
                if (c2 < '0' || c2 > '9') {
                    break;
                }
                next();
            }
            return Long.parseLong(this.path.substring(i, this.pos - 1));
        }

        public String readString() {
            int i;
            char c = this.ch;
            next();
            int i2 = this.pos - 1;
            while (this.ch != c && !isEOF()) {
                next();
            }
            String str = this.path;
            if (isEOF()) {
                i = this.pos;
            } else {
                i = this.pos - 1;
            }
            String strSubstring = str.substring(i2, i);
            accept(c);
            return strSubstring;
        }

        public final void skipWhitespace() {
            while (true) {
                char c = this.ch;
                if (c <= ' ') {
                    if (c == ' ' || c == '\r' || c == '\n' || c == '\t' || c == '\f' || c == '\b') {
                        next();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }

        public Segment[] explain() {
            String str = this.path;
            if (str != null && str.length() != 0) {
                Segment[] segmentArr = new Segment[8];
                while (true) {
                    Segment segement = readSegement();
                    if (segement == null) {
                        break;
                    }
                    if (segement instanceof PropertySegment) {
                        PropertySegment propertySegment = (PropertySegment) segement;
                        if (propertySegment.deep || !propertySegment.propertyName.equals("*")) {
                        }
                    }
                    int i = this.level;
                    if (i == segmentArr.length) {
                        Segment[] segmentArr2 = new Segment[(i * 3) / 2];
                        System.arraycopy(segmentArr, 0, segmentArr2, 0, i);
                        segmentArr = segmentArr2;
                    }
                    int i2 = this.level;
                    this.level = i2 + 1;
                    segmentArr[i2] = segement;
                }
                int i3 = this.level;
                if (i3 == segmentArr.length) {
                    return segmentArr;
                }
                Segment[] segmentArr3 = new Segment[i3];
                System.arraycopy(segmentArr, 0, segmentArr3, 0, i3);
                return segmentArr3;
            }
            throw new IllegalArgumentException();
        }

        public String readName() {
            skipWhitespace();
            char c = this.ch;
            if (c != '\\' && !Character.isJavaIdentifierStart(c)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("illeal jsonpath syntax. ");
                sb.append(this.path);
                throw new JSONPathException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = new StringBuilder();
            while (!isEOF()) {
                char c2 = this.ch;
                if (c2 == '\\') {
                    next();
                    sb2.append(this.ch);
                    if (isEOF()) {
                        return sb2.toString();
                    }
                    next();
                } else {
                    if (!Character.isJavaIdentifierPart(c2)) {
                        break;
                    }
                    sb2.append(this.ch);
                    next();
                }
            }
            if (isEOF() && Character.isJavaIdentifierPart(this.ch)) {
                sb2.append(this.ch);
            }
            return sb2.toString();
        }

        public Object readValue() {
            skipWhitespace();
            if (isDigitFirst(this.ch)) {
                return Long.valueOf(readLongValue());
            }
            char c = this.ch;
            if (c != '\"' && c != '\'') {
                if (c == 'n') {
                    if ("null".equals(readName())) {
                        return null;
                    }
                    throw new JSONPathException(this.path);
                }
                throw new UnsupportedOperationException();
            }
            return readString();
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x009b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.alibaba.fastjson.JSONPath.Operator readOp() {
            /*
                r6 = this;
                char r1 = r6.ch
                r2 = 61
                if (r1 != r2) goto L45
                r6.next()
                char r1 = r6.ch
                r0 = 126(0x7e, float:1.77E-43)
                if (r1 != r0) goto L3a
                r6.next()
                com.alibaba.fastjson.JSONPath$Operator r0 = com.alibaba.fastjson.JSONPath.Operator.REG_MATCH
            L14:
                if (r0 != 0) goto L39
            L16:
                java.lang.String r1 = r6.readName()
                java.lang.String r0 = "not"
                boolean r0 = r0.equalsIgnoreCase(r1)
                java.lang.String r5 = "between"
                java.lang.String r4 = "in"
                java.lang.String r3 = "rlike"
                java.lang.String r2 = "like"
                if (r0 == 0) goto L9b
                r6.skipWhitespace()
                java.lang.String r1 = r6.readName()
                boolean r0 = r2.equalsIgnoreCase(r1)
                if (r0 == 0) goto L7a
                com.alibaba.fastjson.JSONPath$Operator r0 = com.alibaba.fastjson.JSONPath.Operator.NOT_LIKE
            L39:
                return r0
            L3a:
                if (r1 != r2) goto L42
                r6.next()
                com.alibaba.fastjson.JSONPath$Operator r0 = com.alibaba.fastjson.JSONPath.Operator.EQ
                goto L14
            L42:
                com.alibaba.fastjson.JSONPath$Operator r0 = com.alibaba.fastjson.JSONPath.Operator.EQ
                goto L14
            L45:
                r0 = 33
                if (r1 != r0) goto L52
                r6.next()
                r6.accept(r2)
                com.alibaba.fastjson.JSONPath$Operator r0 = com.alibaba.fastjson.JSONPath.Operator.NE
                goto L14
            L52:
                r0 = 60
                if (r1 != r0) goto L66
                r6.next()
                char r0 = r6.ch
                if (r0 != r2) goto L63
                r6.next()
                com.alibaba.fastjson.JSONPath$Operator r0 = com.alibaba.fastjson.JSONPath.Operator.LE
                goto L14
            L63:
                com.alibaba.fastjson.JSONPath$Operator r0 = com.alibaba.fastjson.JSONPath.Operator.LT
                goto L14
            L66:
                r0 = 62
                if (r1 != r0) goto L16
                r6.next()
                char r0 = r6.ch
                if (r0 != r2) goto L77
                r6.next()
                com.alibaba.fastjson.JSONPath$Operator r0 = com.alibaba.fastjson.JSONPath.Operator.GE
                goto L14
            L77:
                com.alibaba.fastjson.JSONPath$Operator r0 = com.alibaba.fastjson.JSONPath.Operator.GT
                goto L14
            L7a:
                boolean r0 = r3.equalsIgnoreCase(r1)
                if (r0 == 0) goto L83
                com.alibaba.fastjson.JSONPath$Operator r0 = com.alibaba.fastjson.JSONPath.Operator.NOT_RLIKE
                return r0
            L83:
                boolean r0 = r4.equalsIgnoreCase(r1)
                if (r0 == 0) goto L8c
                com.alibaba.fastjson.JSONPath$Operator r0 = com.alibaba.fastjson.JSONPath.Operator.NOT_IN
                return r0
            L8c:
                boolean r0 = r5.equalsIgnoreCase(r1)
                if (r0 == 0) goto L95
                com.alibaba.fastjson.JSONPath$Operator r0 = com.alibaba.fastjson.JSONPath.Operator.NOT_BETWEEN
                return r0
            L95:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
            L9b:
                java.lang.String r0 = "nin"
                boolean r0 = r0.equalsIgnoreCase(r1)
                if (r0 == 0) goto La6
                com.alibaba.fastjson.JSONPath$Operator r0 = com.alibaba.fastjson.JSONPath.Operator.NOT_IN
                return r0
            La6:
                boolean r0 = r2.equalsIgnoreCase(r1)
                if (r0 == 0) goto Laf
                com.alibaba.fastjson.JSONPath$Operator r0 = com.alibaba.fastjson.JSONPath.Operator.LIKE
                return r0
            Laf:
                boolean r0 = r3.equalsIgnoreCase(r1)
                if (r0 == 0) goto Lb8
                com.alibaba.fastjson.JSONPath$Operator r0 = com.alibaba.fastjson.JSONPath.Operator.RLIKE
                return r0
            Lb8:
                boolean r0 = r4.equalsIgnoreCase(r1)
                if (r0 == 0) goto Lc1
                com.alibaba.fastjson.JSONPath$Operator r0 = com.alibaba.fastjson.JSONPath.Operator.IN
                return r0
            Lc1:
                boolean r0 = r5.equalsIgnoreCase(r1)
                if (r0 == 0) goto Lca
                com.alibaba.fastjson.JSONPath$Operator r0 = com.alibaba.fastjson.JSONPath.Operator.BETWEEN
                return r0
            Lca:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.JSONPath.JSONPathParser.readOp():com.alibaba.fastjson.JSONPath$Operator");
        }

        public Segment readSegement() {
            boolean z = true;
            if (this.level == 0 && this.path.length() == 1) {
                if (isDigitFirst(this.ch)) {
                    return new ArrayAccessSegment(this.ch - '0');
                }
                char c = this.ch;
                if (c < 'a' ? !(c < 'A' || c > 'Z') : c <= 'z') {
                    return new PropertySegment(Character.toString(c), false);
                }
            }
            while (!isEOF()) {
                skipWhitespace();
                char c2 = this.ch;
                if (c2 == '$') {
                    next();
                } else {
                    if (c2 != '.' && c2 != '/') {
                        if (c2 == '[') {
                            return parseArrayAccess(true);
                        }
                        if (this.level == 0) {
                            return new PropertySegment(readName(), false);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("not support jsonpath : ");
                        sb.append(this.path);
                        throw new JSONPathException(StringBuilderCache.release(sb));
                    }
                    next();
                    if (c2 == '.' && this.ch == '.') {
                        next();
                        int length = this.path.length();
                        int i = this.pos;
                        if (length > i + 3 && this.ch == '[' && this.path.charAt(i) == '*' && this.path.charAt(this.pos + 1) == ']' && this.path.charAt(this.pos + 2) == '.') {
                            next();
                            next();
                            next();
                            next();
                        }
                    } else {
                        z = false;
                    }
                    char c3 = this.ch;
                    if (c3 == '*') {
                        if (!isEOF()) {
                            next();
                        }
                        if (z) {
                            return WildCardSegment.instance_deep;
                        }
                        return WildCardSegment.instance;
                    }
                    if (isDigitFirst(c3)) {
                        return parseArrayAccess(false);
                    }
                    String name = readName();
                    if (this.ch == '(') {
                        next();
                        if (this.ch == ')') {
                            if (!isEOF()) {
                                next();
                            }
                            if (!"size".equals(name) && !"length".equals(name)) {
                                if ("max".equals(name)) {
                                    return MaxSegment.instance;
                                }
                                if ("min".equals(name)) {
                                    return MinSegment.instance;
                                }
                                if ("keySet".equals(name)) {
                                    return KeySetSegment.instance;
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("not support jsonpath : ");
                                sb2.append(this.path);
                                throw new JSONPathException(StringBuilderCache.release(sb2));
                            }
                            return SizeSegment.instance;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("not support jsonpath : ");
                        sb3.append(this.path);
                        throw new JSONPathException(StringBuilderCache.release(sb3));
                    }
                    return new PropertySegment(name, z);
                }
            }
            return null;
        }

        public JSONPathParser(String str) {
            this.path = str;
            next();
        }

        public Segment parseArrayAccess(boolean z) {
            Object arrayAccessFilter = parseArrayAccessFilter(z);
            if (arrayAccessFilter instanceof Segment) {
                return (Segment) arrayAccessFilter;
            }
            return new FilterSegment((Filter) arrayAccessFilter);
        }

        public void accept(char c) {
            if (this.ch == c) {
                if (!isEOF()) {
                    next();
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("expect '");
                sb.append(c);
                sb.append(", but '");
                sb.append(this.ch);
                sb.append("'");
                throw new JSONPathException(StringBuilderCache.release(sb));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0026 A[LOOP:0: B:12:0x0020->B:14:0x0026, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x000e A[PHI: r2
          0x000e: PHI (r2v2 boolean) = (r2v0 boolean), (r2v3 boolean) binds: [B:16:0x002b, B:6:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.alibaba.fastjson.JSONPath.Filter filterRest(com.alibaba.fastjson.JSONPath.Filter r5) {
            /*
                r4 = this;
                char r0 = r4.ch
                r3 = 0
                r1 = 38
                if (r0 != r1) goto L2a
                r2 = 1
            L8:
                char r0 = r4.getNextChar()
                if (r0 == r1) goto L1a
            Le:
                char r0 = r4.ch
                r1 = 124(0x7c, float:1.74E-43)
                if (r0 != r1) goto L3a
                char r0 = r4.getNextChar()
                if (r0 != r1) goto L3a
            L1a:
                r4.next()
                r4.next()
            L20:
                char r1 = r4.ch
                r0 = 32
                if (r1 != r0) goto L2e
                r4.next()
                goto L20
            L2a:
                r2 = 0
                if (r0 != r1) goto Le
                goto L8
            L2e:
                java.lang.Object r1 = r4.parseArrayAccessFilter(r3)
                com.alibaba.fastjson.JSONPath$Filter r1 = (com.alibaba.fastjson.JSONPath.Filter) r1
                com.alibaba.fastjson.JSONPath$FilterGroup r0 = new com.alibaba.fastjson.JSONPath$FilterGroup
                r0.<init>(r5, r1, r2)
                return r0
            L3a:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.JSONPath.JSONPathParser.filterRest(com.alibaba.fastjson.JSONPath$Filter):com.alibaba.fastjson.JSONPath$Filter");
        }

        public double readDoubleValue(long j) {
            int i = this.pos - 1;
            next();
            while (true) {
                char c = this.ch;
                if (c < '0' || c > '9') {
                    break;
                }
                next();
            }
            return Double.parseDouble(this.path.substring(i, this.pos - 1)) + j;
        }

        public Segment buildArraySegement(String str) {
            int length = str.length();
            int i = 0;
            char cCharAt = str.charAt(0);
            int i2 = 1;
            int i3 = length - 1;
            char cCharAt2 = str.charAt(i3);
            int iIndexOf = str.indexOf(44);
            int i4 = -1;
            if (str.length() > 2 && cCharAt == '\'' && cCharAt2 == '\'') {
                if (iIndexOf == -1) {
                    return new PropertySegment(str.substring(1, i3), false);
                }
                String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                String[] strArr = new String[strArrSplit.length];
                while (i < strArrSplit.length) {
                    String str2 = strArrSplit[i];
                    strArr[i] = str2.substring(1, str2.length() - 1);
                    i++;
                }
                return new MultiPropertySegment(strArr);
            }
            int iIndexOf2 = str.indexOf(58);
            if (iIndexOf == -1) {
                if (iIndexOf2 == -1) {
                    if (TypeUtils.isNumber(str)) {
                        try {
                            return new ArrayAccessSegment(Integer.parseInt(str));
                        } catch (NumberFormatException unused) {
                            return new PropertySegment(str, false);
                        }
                    }
                    if (str.charAt(0) == '\"' && str.charAt(str.length() - 1) == '\"') {
                        str = str.substring(1, str.length() - 1);
                    }
                    return new PropertySegment(str, false);
                }
            } else if (iIndexOf != -1) {
                String[] strArrSplit2 = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                int[] iArr = new int[strArrSplit2.length];
                while (i < strArrSplit2.length) {
                    iArr[i] = Integer.parseInt(strArrSplit2[i]);
                    i++;
                }
                return new MultiIndexSegment(iArr);
            }
            if (iIndexOf2 != -1) {
                String[] strArrSplit3 = str.split(Constants.COLON_SEPARATOR);
                int length2 = strArrSplit3.length;
                int[] iArr2 = new int[length2];
                for (int i5 = 0; i5 < strArrSplit3.length; i5++) {
                    String str3 = strArrSplit3[i5];
                    if (str3.length() == 0) {
                        if (i5 == 0) {
                            iArr2[i5] = 0;
                        } else {
                            throw new UnsupportedOperationException();
                        }
                    } else {
                        iArr2[i5] = Integer.parseInt(str3);
                    }
                }
                int i6 = iArr2[0];
                if (length2 > 1) {
                    i4 = iArr2[1];
                    if (length2 == 3) {
                        i2 = iArr2[2];
                    }
                    if (i4 >= 0 && i4 < i6) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("end must greater than or equals start. start ");
                        sb.append(i6);
                        sb.append(",  end ");
                        sb.append(i4);
                        throw new UnsupportedOperationException(StringBuilderCache.release(sb));
                    }
                    if (i2 <= 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("step must greater than zero : ");
                        sb2.append(i2);
                        throw new UnsupportedOperationException(StringBuilderCache.release(sb2));
                    }
                }
                return new RangeSegment(i6, i4, i2);
            }
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Removed duplicated region for block: B:109:0x016f  */
        /* JADX WARN: Removed duplicated region for block: B:162:0x0223  */
        /* JADX WARN: Removed duplicated region for block: B:165:0x022b A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:166:0x022c  */
        /* JADX WARN: Removed duplicated region for block: B:185:0x026b  */
        /* JADX WARN: Removed duplicated region for block: B:188:0x0273 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:189:0x0274  */
        /* JADX WARN: Removed duplicated region for block: B:208:0x02b3  */
        /* JADX WARN: Removed duplicated region for block: B:211:0x02bb A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:212:0x02bc  */
        /* JADX WARN: Removed duplicated region for block: B:222:0x02db A[LOOP:9: B:220:0x02d7->B:222:0x02db, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:272:0x039f  */
        /* JADX WARN: Removed duplicated region for block: B:274:0x03a5  */
        /* JADX WARN: Removed duplicated region for block: B:276:0x03aa  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0063  */
        /* JADX WARN: Removed duplicated region for block: B:463:0x039b A[EDGE_INSN: B:463:0x039b->B:270:0x039b BREAK  A[LOOP:9: B:220:0x02d7->B:222:0x02db], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00b5  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object parseArrayAccessFilter(boolean r24) {
            /*
                Method dump skipped, instructions count: 1506
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.JSONPath.JSONPathParser.parseArrayAccessFilter(boolean):java.lang.Object");
        }
    }

    public void init() {
        if (this.segments != null) {
            return;
        }
        if ("*".equals(this.path)) {
            this.segments = new Segment[]{WildCardSegment.instance};
            return;
        }
        JSONPathParser jSONPathParser = new JSONPathParser(this.path);
        this.segments = jSONPathParser.explain();
        this.hasRefSegment = jSONPathParser.hasRefSegment;
    }

    /* renamed from: com.alibaba.fastjson.JSONPath$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$alibaba$fastjson$JSONPath$Operator;

        static {
            int[] iArr = new int[Operator.values().length];
            $SwitchMap$com$alibaba$fastjson$JSONPath$Operator = iArr;
            try {
                iArr[Operator.EQ.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$alibaba$fastjson$JSONPath$Operator[Operator.NE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$alibaba$fastjson$JSONPath$Operator[Operator.GE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$alibaba$fastjson$JSONPath$Operator[Operator.GT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$alibaba$fastjson$JSONPath$Operator[Operator.LE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$alibaba$fastjson$JSONPath$Operator[Operator.LT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static class ArrayAccessSegment implements Segment {
        public final int index;

        public ArrayAccessSegment(int i) {
            this.index = i;
        }

        public boolean remove(JSONPath jSONPath, Object obj) {
            return jSONPath.removeArrayItem(jSONPath, obj, this.index);
        }

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public Object eval(JSONPath jSONPath, Object obj, Object obj2) {
            return jSONPath.getArrayItem(obj2, this.index);
        }

        public boolean setValue(JSONPath jSONPath, Object obj, Object obj2) {
            return jSONPath.setArrayItem(jSONPath, obj, this.index, obj2);
        }

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public void extract(JSONPath jSONPath, DefaultJSONParser defaultJSONParser, Context context) {
            if (((JSONLexerBase) defaultJSONParser.lexer).seekArrayToItem(this.index) && context.eval) {
                context.object = defaultJSONParser.parse();
            }
        }
    }

    public static class FilterSegment implements Segment {
        public final Filter filter;

        public FilterSegment(Filter filter) {
            this.filter = filter;
        }

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public void extract(JSONPath jSONPath, DefaultJSONParser defaultJSONParser, Context context) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public Object eval(JSONPath jSONPath, Object obj, Object obj2) {
            if (obj2 == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            if (obj2 instanceof Iterable) {
                for (Object obj3 : (Iterable) obj2) {
                    if (this.filter.apply(jSONPath, obj, obj2, obj3)) {
                        jSONArray.add(obj3);
                    }
                }
                return jSONArray;
            }
            if (!this.filter.apply(jSONPath, obj, obj2, obj2)) {
                return null;
            }
            return obj2;
        }
    }

    public static class MultiIndexSegment implements Segment {
        public final int[] indexes;

        public MultiIndexSegment(int[] iArr) {
            this.indexes = iArr;
        }

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public Object eval(JSONPath jSONPath, Object obj, Object obj2) {
            JSONArray jSONArray = new JSONArray(this.indexes.length);
            int i = 0;
            while (true) {
                int[] iArr = this.indexes;
                if (i < iArr.length) {
                    jSONArray.add(jSONPath.getArrayItem(obj2, iArr[i]));
                    i++;
                } else {
                    return jSONArray;
                }
            }
        }

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public void extract(JSONPath jSONPath, DefaultJSONParser defaultJSONParser, Context context) {
            if (context.eval) {
                Object obj = defaultJSONParser.parse();
                if (obj instanceof List) {
                    int[] iArr = this.indexes;
                    int length = iArr.length;
                    int[] iArr2 = new int[length];
                    boolean z = false;
                    System.arraycopy(iArr, 0, iArr2, 0, length);
                    if (iArr2[0] >= 0) {
                        z = true;
                    }
                    List list = (List) obj;
                    if (z) {
                        for (int size = list.size() - 1; size >= 0; size--) {
                            if (Arrays.binarySearch(iArr2, size) < 0) {
                                list.remove(size);
                            }
                        }
                        context.object = list;
                        return;
                    }
                }
            }
            throw new UnsupportedOperationException();
        }
    }

    public static class WildCardSegment implements Segment {
        public static final WildCardSegment instance = new WildCardSegment(false);
        public static final WildCardSegment instance_deep = new WildCardSegment(true);
        public boolean deep;

        public WildCardSegment(boolean z) {
            this.deep = z;
        }

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public Object eval(JSONPath jSONPath, Object obj, Object obj2) {
            if (!this.deep) {
                return jSONPath.getPropertyValues(obj2);
            }
            ArrayList arrayList = new ArrayList();
            jSONPath.deepGetPropertyValues(obj2, arrayList);
            return arrayList;
        }

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public void extract(JSONPath jSONPath, DefaultJSONParser defaultJSONParser, Context context) {
            if (context.eval) {
                Object obj = defaultJSONParser.parse();
                if (this.deep) {
                    ArrayList arrayList = new ArrayList();
                    jSONPath.deepGetPropertyValues(obj, arrayList);
                    context.object = arrayList;
                    return;
                } else {
                    if (obj instanceof JSONObject) {
                        Collection<Object> collectionValues = ((JSONObject) obj).values();
                        JSONArray jSONArray = new JSONArray(collectionValues.size());
                        Iterator<Object> it = collectionValues.iterator();
                        while (it.hasNext()) {
                            jSONArray.add(it.next());
                        }
                        context.object = jSONArray;
                        return;
                    }
                    if (obj instanceof JSONArray) {
                        context.object = obj;
                        return;
                    }
                }
            }
            throw new JSONException("TODO");
        }
    }

    public static Map<String, Object> paths(Object obj) {
        return paths(obj, SerializeConfig.globalInstance);
    }

    public static class NotNullSegement implements Filter {
        public final String propertyName;
        public final long propertyNameHash;

        public NotNullSegement(String str) {
            this.propertyName = str;
            this.propertyNameHash = TypeUtils.fnv1a_64(str);
        }

        @Override // com.alibaba.fastjson.JSONPath.Filter
        public boolean apply(JSONPath jSONPath, Object obj, Object obj2, Object obj3) {
            if (jSONPath.getPropertyValue(obj3, this.propertyName, this.propertyNameHash) != null) {
                return true;
            }
            return false;
        }
    }

    public static class NullSegement implements Filter {
        public final String propertyName;
        public final long propertyNameHash;

        public NullSegement(String str) {
            this.propertyName = str;
            this.propertyNameHash = TypeUtils.fnv1a_64(str);
        }

        @Override // com.alibaba.fastjson.JSONPath.Filter
        public boolean apply(JSONPath jSONPath, Object obj, Object obj2, Object obj3) {
            if (jSONPath.getPropertyValue(obj3, this.propertyName, this.propertyNameHash) == null) {
                return true;
            }
            return false;
        }
    }

    public JSONPath(String str) {
        this(str, SerializeConfig.getGlobalInstance(), ParserConfig.getGlobalInstance());
    }

    public static boolean isDouble(Class<?> cls) {
        if (cls != Float.class && cls != Double.class) {
            return false;
        }
        return true;
    }

    public JavaBeanDeserializer getJavaBeanDeserializer(Class<?> cls) {
        ObjectDeserializer deserializer = this.parserConfig.getDeserializer(cls);
        if (deserializer instanceof JavaBeanDeserializer) {
            return (JavaBeanDeserializer) deserializer;
        }
        return null;
    }

    public JavaBeanSerializer getJavaBeanSerializer(Class<?> cls) {
        ObjectSerializer objectWriter = this.serializeConfig.getObjectWriter(cls);
        if (objectWriter instanceof JavaBeanSerializer) {
            return (JavaBeanSerializer) objectWriter;
        }
        return null;
    }

    public static class MultiPropertySegment implements Segment {
        public final String[] propertyNames;
        public final long[] propertyNamesHash;

        public MultiPropertySegment(String[] strArr) {
            this.propertyNames = strArr;
            this.propertyNamesHash = new long[strArr.length];
            int i = 0;
            while (true) {
                long[] jArr = this.propertyNamesHash;
                if (i < jArr.length) {
                    jArr[i] = TypeUtils.fnv1a_64(strArr[i]);
                    i++;
                } else {
                    return;
                }
            }
        }

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public Object eval(JSONPath jSONPath, Object obj, Object obj2) {
            ArrayList arrayList = new ArrayList(this.propertyNames.length);
            int i = 0;
            while (true) {
                String[] strArr = this.propertyNames;
                if (i < strArr.length) {
                    arrayList.add(jSONPath.getPropertyValue(obj2, strArr[i], this.propertyNamesHash[i]));
                    i++;
                } else {
                    return arrayList;
                }
            }
        }

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public void extract(JSONPath jSONPath, DefaultJSONParser defaultJSONParser, Context context) {
            JSONArray jSONArray;
            Object objIntegerValue;
            JSONLexerBase jSONLexerBase = (JSONLexerBase) defaultJSONParser.lexer;
            Object obj = context.object;
            if (obj == null) {
                jSONArray = new JSONArray();
                context.object = jSONArray;
            } else {
                jSONArray = (JSONArray) obj;
            }
            for (int size = jSONArray.size(); size < this.propertyNamesHash.length; size++) {
                jSONArray.add(null);
            }
            do {
                int iSeekObjectToField = jSONLexerBase.seekObjectToField(this.propertyNamesHash);
                if (jSONLexerBase.matchStat == 3) {
                    int i = jSONLexerBase.token();
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                objIntegerValue = defaultJSONParser.parse();
                            } else {
                                objIntegerValue = jSONLexerBase.stringVal();
                                jSONLexerBase.nextToken(16);
                            }
                        } else {
                            objIntegerValue = jSONLexerBase.decimalValue();
                            jSONLexerBase.nextToken(16);
                        }
                    } else {
                        objIntegerValue = jSONLexerBase.integerValue();
                        jSONLexerBase.nextToken(16);
                    }
                    jSONArray.set(iSeekObjectToField, objIntegerValue);
                } else {
                    return;
                }
            } while (jSONLexerBase.token() == 16);
        }
    }

    public static boolean isInt(Class<?> cls) {
        if (cls != Byte.class && cls != Short.class && cls != Integer.class && cls != Long.class) {
            return false;
        }
        return true;
    }

    public Object eval(Object obj) {
        if (obj == null) {
            return null;
        }
        init();
        int i = 0;
        Object objEval = obj;
        while (true) {
            Segment[] segmentArr = this.segments;
            if (i < segmentArr.length) {
                objEval = segmentArr[i].eval(this, obj, objEval);
                i++;
            } else {
                return objEval;
            }
        }
    }

    public Set<?> keySet(Object obj) {
        if (obj == null) {
            return null;
        }
        init();
        int i = 0;
        Object objEval = obj;
        while (true) {
            Segment[] segmentArr = this.segments;
            if (i < segmentArr.length) {
                objEval = segmentArr[i].eval(this, obj, objEval);
                i++;
            } else {
                return evalKeySet(objEval);
            }
        }
    }

    public int size(Object obj) {
        if (obj == null) {
            return -1;
        }
        init();
        int i = 0;
        Object objEval = obj;
        while (true) {
            Segment[] segmentArr = this.segments;
            if (i < segmentArr.length) {
                objEval = segmentArr[i].eval(this, obj, objEval);
                i++;
            } else {
                return evalSize(objEval);
            }
        }
    }

    public static JSONPath compile(String str) {
        if (str != null) {
            JSONPath jSONPath = pathCache.get(str);
            if (jSONPath == null) {
                JSONPath jSONPath2 = new JSONPath(str);
                if (pathCache.size() < 1024) {
                    pathCache.putIfAbsent(str, jSONPath2);
                    return pathCache.get(str);
                }
                return jSONPath2;
            }
            return jSONPath;
        }
        throw new JSONPathException("jsonpath can not be null");
    }

    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        init();
        Object obj2 = obj;
        int i = 0;
        while (true) {
            Segment[] segmentArr = this.segments;
            if (i < segmentArr.length) {
                Object objEval = segmentArr[i].eval(this, obj, obj2);
                if (objEval == null) {
                    return false;
                }
                if (objEval == Collections.EMPTY_LIST && (obj2 instanceof List)) {
                    return ((List) obj2).contains(objEval);
                }
                i++;
                obj2 = objEval;
            } else {
                return true;
            }
        }
    }

    public Collection<Object> getPropertyValues(Object obj) {
        JavaBeanSerializer javaBeanSerializer = getJavaBeanSerializer(obj.getClass());
        if (javaBeanSerializer != null) {
            try {
                return javaBeanSerializer.getFieldValues(obj);
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("jsonpath error, path ");
                sb.append(this.path);
                throw new JSONPathException(StringBuilderCache.release(sb), e);
            }
        }
        if (obj instanceof Map) {
            return ((Map) obj).values();
        }
        if (obj instanceof Collection) {
            return (Collection) obj;
        }
        throw new UnsupportedOperationException();
    }

    public Set<?> evalKeySet(Object obj) {
        JavaBeanSerializer javaBeanSerializer;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Map) {
            return ((Map) obj).keySet();
        }
        if ((obj instanceof Collection) || (obj instanceof Object[]) || obj.getClass().isArray() || (javaBeanSerializer = getJavaBeanSerializer(obj.getClass())) == null) {
            return null;
        }
        try {
            return javaBeanSerializer.getFieldNames(obj);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("evalKeySet error : ");
            sb.append(this.path);
            throw new JSONPathException(StringBuilderCache.release(sb), e);
        }
    }

    public int evalSize(Object obj) {
        if (obj == null) {
            return -1;
        }
        if (obj instanceof Collection) {
            return ((Collection) obj).size();
        }
        if (obj instanceof Object[]) {
            return ((Object[]) obj).length;
        }
        if (obj.getClass().isArray()) {
            return Array.getLength(obj);
        }
        if (obj instanceof Map) {
            Iterator it = ((Map) obj).values().iterator();
            int i = 0;
            while (it.hasNext()) {
                if (it.next() != null) {
                    i++;
                }
            }
            return i;
        }
        JavaBeanSerializer javaBeanSerializer = getJavaBeanSerializer(obj.getClass());
        if (javaBeanSerializer == null) {
            return -1;
        }
        try {
            return javaBeanSerializer.getSize(obj);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("evalSize error : ");
            sb.append(this.path);
            throw new JSONPathException(StringBuilderCache.release(sb), e);
        }
    }

    public boolean remove(Object obj) {
        boolean z = false;
        if (obj == null) {
            return false;
        }
        init();
        Object objEval = obj;
        int i = 0;
        while (true) {
            Segment[] segmentArr = this.segments;
            if (i < segmentArr.length) {
                if (i == segmentArr.length - 1) {
                    Segment[] segmentArr2 = this.segments;
                    Segment segment = segmentArr2[segmentArr2.length - 1];
                    if (segment instanceof PropertySegment) {
                        PropertySegment propertySegment = (PropertySegment) segment;
                        if ((objEval instanceof Collection) && segmentArr2.length > 1) {
                            Segment segment2 = segmentArr2[segmentArr2.length - 2];
                            if ((segment2 instanceof RangeSegment) || (segment2 instanceof MultiIndexSegment)) {
                                Iterator it = ((Collection) objEval).iterator();
                                while (it.hasNext()) {
                                    if (propertySegment.remove(this, it.next())) {
                                        z = true;
                                    }
                                }
                                return z;
                            }
                        }
                        return propertySegment.remove(this, objEval);
                    }
                    if (segment instanceof ArrayAccessSegment) {
                        return ((ArrayAccessSegment) segment).remove(this, objEval);
                    }
                    throw new UnsupportedOperationException();
                }
                objEval = segmentArr[i].eval(this, obj, objEval);
                if (objEval == null) {
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        return false;
    }

    public Object extract(DefaultJSONParser defaultJSONParser) {
        boolean z;
        Object obj;
        if (defaultJSONParser == null) {
            return null;
        }
        init();
        if (this.hasRefSegment) {
            return eval(defaultJSONParser.parse());
        }
        if (this.segments.length == 0) {
            return defaultJSONParser.parse();
        }
        Context context = null;
        int i = 0;
        while (true) {
            Segment[] segmentArr = this.segments;
            if (i < segmentArr.length) {
                Segment segment = segmentArr[i];
                boolean z2 = true;
                if (i == segmentArr.length - 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (context != null && (obj = context.object) != null) {
                    context.object = segment.eval(this, null, obj);
                } else {
                    if (!z) {
                        Segment segment2 = segmentArr[i + 1];
                        if ((!(segment instanceof PropertySegment) || !((PropertySegment) segment).deep || (!(segment2 instanceof ArrayAccessSegment) && !(segment2 instanceof MultiIndexSegment) && !(segment2 instanceof MultiPropertySegment) && !(segment2 instanceof SizeSegment) && !(segment2 instanceof PropertySegment) && !(segment2 instanceof FilterSegment))) && ((!(segment2 instanceof ArrayAccessSegment) || ((ArrayAccessSegment) segment2).index >= 0) && !(segment2 instanceof FilterSegment) && !(segment instanceof WildCardSegment))) {
                            z2 = false;
                        }
                    }
                    Context context2 = new Context(context, z2);
                    segment.extract(this, defaultJSONParser, context2);
                    context = context2;
                }
                i++;
            } else {
                return context.object;
            }
        }
    }

    public static class Context {
        public final boolean eval;
        public Object object;
        public final Context parent;

        public Context(Context context, boolean z) {
            this.parent = context;
            this.eval = z;
        }
    }

    public boolean set(Object obj, Object obj2) {
        return set(obj, obj2, true);
    }

    public static class PropertySegment implements Segment {
        public final boolean deep;
        public final String propertyName;
        public final long propertyNameHash;

        public PropertySegment(String str, boolean z) {
            this.propertyName = str;
            this.propertyNameHash = TypeUtils.fnv1a_64(str);
            this.deep = z;
        }

        public boolean remove(JSONPath jSONPath, Object obj) {
            return jSONPath.removePropertyValue(obj, this.propertyName, this.deep);
        }

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public Object eval(JSONPath jSONPath, Object obj, Object obj2) {
            if (this.deep) {
                ArrayList arrayList = new ArrayList();
                jSONPath.deepScan(obj2, this.propertyName, arrayList);
                return arrayList;
            }
            return jSONPath.getPropertyValue(obj2, this.propertyName, this.propertyNameHash);
        }

        public void setValue(JSONPath jSONPath, Object obj, Object obj2) {
            if (this.deep) {
                jSONPath.deepSet(obj, this.propertyName, this.propertyNameHash, obj2);
            } else {
                jSONPath.setPropertyValue(obj, this.propertyName, this.propertyNameHash, obj2);
            }
        }

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public void extract(JSONPath jSONPath, DefaultJSONParser defaultJSONParser, Context context) {
            Object objIntegerValue;
            Object objIntegerValue2;
            JSONArray jSONArray;
            Object objIntegerValue3;
            JSONLexerBase jSONLexerBase = (JSONLexerBase) defaultJSONParser.lexer;
            if (this.deep && context.object == null) {
                context.object = new JSONArray();
            }
            if (jSONLexerBase.token() == 14) {
                if ("*".equals(this.propertyName)) {
                    return;
                }
                jSONLexerBase.nextToken();
                if (this.deep) {
                    jSONArray = (JSONArray) context.object;
                } else {
                    jSONArray = new JSONArray();
                }
                while (true) {
                    int i = jSONLexerBase.token();
                    if (i != 12) {
                        if (i != 14) {
                            switch (i) {
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                    jSONLexerBase.nextToken();
                                    break;
                            }
                        } else if (this.deep) {
                            extract(jSONPath, defaultJSONParser, context);
                        } else {
                            jSONLexerBase.skipObject(false);
                        }
                    } else {
                        boolean z = this.deep;
                        if (z) {
                            extract(jSONPath, defaultJSONParser, context);
                        } else {
                            int iSeekObjectToField = jSONLexerBase.seekObjectToField(this.propertyNameHash, z);
                            if (iSeekObjectToField == 3) {
                                int i2 = jSONLexerBase.token();
                                if (i2 != 2) {
                                    if (i2 != 4) {
                                        objIntegerValue3 = defaultJSONParser.parse();
                                    } else {
                                        objIntegerValue3 = jSONLexerBase.stringVal();
                                        jSONLexerBase.nextToken();
                                    }
                                } else {
                                    objIntegerValue3 = jSONLexerBase.integerValue();
                                    jSONLexerBase.nextToken();
                                }
                                jSONArray.add(objIntegerValue3);
                                if (jSONLexerBase.token() == 13) {
                                    jSONLexerBase.nextToken();
                                } else {
                                    jSONLexerBase.skipObject(false);
                                }
                            } else if (iSeekObjectToField == -1) {
                                continue;
                            } else if (!this.deep) {
                                jSONLexerBase.skipObject(false);
                            } else {
                                throw new UnsupportedOperationException(jSONLexerBase.info());
                            }
                        }
                    }
                    if (jSONLexerBase.token() == 15) {
                        jSONLexerBase.nextToken();
                        if (!this.deep && jSONArray.size() > 0) {
                            context.object = jSONArray;
                            return;
                        }
                        return;
                    }
                    if (jSONLexerBase.token() == 16) {
                        jSONLexerBase.nextToken();
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("illegal json : ");
                        sb.append(jSONLexerBase.info());
                        throw new JSONException(StringBuilderCache.release(sb));
                    }
                }
            } else {
                boolean z2 = this.deep;
                if (!z2) {
                    if (jSONLexerBase.seekObjectToField(this.propertyNameHash, z2) == 3 && context.eval) {
                        int i3 = jSONLexerBase.token();
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 4) {
                                    objIntegerValue2 = defaultJSONParser.parse();
                                } else {
                                    objIntegerValue2 = jSONLexerBase.stringVal();
                                    jSONLexerBase.nextToken(16);
                                }
                            } else {
                                objIntegerValue2 = jSONLexerBase.decimalValue();
                                jSONLexerBase.nextToken(16);
                            }
                        } else {
                            objIntegerValue2 = jSONLexerBase.integerValue();
                            jSONLexerBase.nextToken(16);
                        }
                        if (context.eval) {
                            context.object = objIntegerValue2;
                            return;
                        }
                        return;
                    }
                    return;
                }
                while (true) {
                    int iSeekObjectToField2 = jSONLexerBase.seekObjectToField(this.propertyNameHash, this.deep);
                    if (iSeekObjectToField2 == -1) {
                        return;
                    }
                    if (iSeekObjectToField2 == 3) {
                        if (context.eval) {
                            int i4 = jSONLexerBase.token();
                            if (i4 != 2) {
                                if (i4 != 3) {
                                    if (i4 != 4) {
                                        objIntegerValue = defaultJSONParser.parse();
                                    } else {
                                        objIntegerValue = jSONLexerBase.stringVal();
                                        jSONLexerBase.nextToken(16);
                                    }
                                } else {
                                    objIntegerValue = jSONLexerBase.decimalValue();
                                    jSONLexerBase.nextToken(16);
                                }
                            } else {
                                objIntegerValue = jSONLexerBase.integerValue();
                                jSONLexerBase.nextToken(16);
                            }
                            if (context.eval) {
                                Object obj = context.object;
                                if (obj instanceof List) {
                                    List list = (List) obj;
                                    if (list.size() == 0 && (objIntegerValue instanceof List)) {
                                        context.object = objIntegerValue;
                                    } else {
                                        list.add(objIntegerValue);
                                    }
                                } else {
                                    context.object = objIntegerValue;
                                }
                            }
                        }
                    } else if (iSeekObjectToField2 == 1 || iSeekObjectToField2 == 2) {
                        extract(jSONPath, defaultJSONParser, context);
                    }
                }
            }
        }
    }

    public static boolean contains(Object obj, String str) {
        if (obj == null) {
            return false;
        }
        return compile(str).contains(obj);
    }

    public static Object eval(Object obj, String str) {
        return compile(str).eval(obj);
    }

    public static Object extract(String str, String str2) {
        return extract(str, str2, ParserConfig.global, JSON.DEFAULT_PARSER_FEATURE, new Feature[0]);
    }

    public static Set<?> keySet(Object obj, String str) {
        JSONPath jSONPathCompile = compile(str);
        return jSONPathCompile.evalKeySet(jSONPathCompile.eval(obj));
    }

    public static Map<String, Object> paths(Object obj, SerializeConfig serializeConfig) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        IdentityHashMap identityHashMap = new IdentityHashMap();
        HashMap map = new HashMap();
        paths(identityHashMap, map, "/", obj, serializeConfig);
        return map;
    }

    public static Object read(String str, String str2) {
        return compile(str2).eval(JSON.parse(str));
    }

    public static boolean remove(Object obj, String str) {
        return compile(str).remove(obj);
    }

    public static int size(Object obj, String str) {
        JSONPath jSONPathCompile = compile(str);
        return jSONPathCompile.evalSize(jSONPathCompile.eval(obj));
    }

    public static boolean eq(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        if (obj.getClass() == obj2.getClass()) {
            return obj.equals(obj2);
        }
        if (obj instanceof Number) {
            if (!(obj2 instanceof Number)) {
                return false;
            }
            return eqNotNull((Number) obj, (Number) obj2);
        }
        return obj.equals(obj2);
    }

    public static Object reserveToArray(Object obj, String... strArr) {
        JSONArray jSONArray = new JSONArray();
        if (strArr != null && strArr.length != 0) {
            for (String str : strArr) {
                JSONPath jSONPathCompile = compile(str);
                jSONPathCompile.init();
                jSONArray.add(jSONPathCompile.eval(obj));
            }
        }
        return jSONArray;
    }

    public static Object reserveToObject(Object obj, String... strArr) {
        Object objEval;
        if (strArr != null && strArr.length != 0) {
            JSONObject jSONObject = new JSONObject(true);
            for (String str : strArr) {
                JSONPath jSONPathCompile = compile(str);
                jSONPathCompile.init();
                Segment[] segmentArr = jSONPathCompile.segments;
                if ((segmentArr[segmentArr.length - 1] instanceof PropertySegment) && (objEval = jSONPathCompile.eval(obj)) != null) {
                    jSONPathCompile.set(jSONObject, objEval);
                }
            }
            return jSONObject;
        }
        return obj;
    }

    public boolean containsValue(Object obj, Object obj2) {
        Object objEval = eval(obj);
        if (objEval == obj2) {
            return true;
        }
        if (objEval == null) {
            return false;
        }
        if (objEval instanceof Iterable) {
            Iterator it = ((Iterable) objEval).iterator();
            while (it.hasNext()) {
                if (eq(it.next(), obj2)) {
                    return true;
                }
            }
            return false;
        }
        return eq(objEval, obj2);
    }

    public void deepGetPropertyValues(Object obj, List<Object> list) {
        Collection fieldValues;
        Class<?> cls = obj.getClass();
        JavaBeanSerializer javaBeanSerializer = getJavaBeanSerializer(cls);
        if (javaBeanSerializer != null) {
            try {
                fieldValues = javaBeanSerializer.getFieldValues(obj);
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("jsonpath error, path ");
                sb.append(this.path);
                throw new JSONPathException(StringBuilderCache.release(sb), e);
            }
        } else if (obj instanceof Map) {
            fieldValues = ((Map) obj).values();
        } else {
            if (obj instanceof Collection) {
                fieldValues = (Collection) obj;
            }
            throw new UnsupportedOperationException(cls.getName());
        }
        if (fieldValues != null) {
            for (Object obj2 : fieldValues) {
                if (obj2 != null && !ParserConfig.isPrimitive2(obj2.getClass())) {
                    deepGetPropertyValues(obj2, list);
                } else {
                    list.add(obj2);
                }
            }
            return;
        }
        throw new UnsupportedOperationException(cls.getName());
    }

    public static boolean eqNotNull(Number number, Number number2) {
        Class<?> cls = number.getClass();
        boolean zIsInt = isInt(cls);
        Class<?> cls2 = number2.getClass();
        boolean zIsInt2 = isInt(cls2);
        if (number instanceof BigDecimal) {
            BigDecimal bigDecimal = (BigDecimal) number;
            if (zIsInt2) {
                return bigDecimal.equals(BigDecimal.valueOf(TypeUtils.longExtractValue(number2)));
            }
        }
        if (zIsInt) {
            if (zIsInt2) {
                if (number.longValue() == number2.longValue()) {
                    return true;
                }
                return false;
            }
            if (number2 instanceof BigInteger) {
                return BigInteger.valueOf(number.longValue()).equals(number);
            }
        } else if (zIsInt2 && (number instanceof BigInteger)) {
            return ((BigInteger) number).equals(BigInteger.valueOf(TypeUtils.longExtractValue(number2)));
        }
        boolean zIsDouble = isDouble(cls);
        boolean zIsDouble2 = isDouble(cls2);
        if (((zIsDouble && (zIsDouble2 || zIsInt2)) || (zIsDouble2 && zIsInt)) && number.doubleValue() == number2.doubleValue()) {
            return true;
        }
        return false;
    }

    public void arrayAdd(Object obj, Object... objArr) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (objArr == null || objArr.length == 0 || obj == null) {
            return;
        }
        init();
        int i = 0;
        Object obj2 = null;
        Object objEval = obj;
        int i2 = 0;
        while (true) {
            Segment[] segmentArr = this.segments;
            if (i2 >= segmentArr.length) {
                break;
            }
            if (i2 == segmentArr.length - 1) {
                obj2 = objEval;
            }
            objEval = segmentArr[i2].eval(this, obj, objEval);
            i2++;
        }
        if (objEval != null) {
            if (objEval instanceof Collection) {
                Collection collection = (Collection) objEval;
                int length = objArr.length;
                while (i < length) {
                    collection.add(objArr[i]);
                    i++;
                }
                return;
            }
            Class<?> cls = objEval.getClass();
            if (cls.isArray()) {
                int length2 = Array.getLength(objEval);
                Object objNewInstance = Array.newInstance(cls.getComponentType(), objArr.length + length2);
                System.arraycopy(objEval, 0, objNewInstance, 0, length2);
                while (i < objArr.length) {
                    Array.set(objNewInstance, length2 + i, objArr[i]);
                    i++;
                }
                Segment segment = this.segments[r1.length - 1];
                if (segment instanceof PropertySegment) {
                    ((PropertySegment) segment).setValue(this, obj2, objNewInstance);
                    return;
                } else {
                    if (segment instanceof ArrayAccessSegment) {
                        ((ArrayAccessSegment) segment).setValue(this, obj2, objNewInstance);
                        return;
                    }
                    throw new UnsupportedOperationException();
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unsupported array put operation. ");
            sb.append(cls);
            throw new JSONException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("value not found in path ");
        sb2.append(this.path);
        throw new JSONPathException(StringBuilderCache.release(sb2));
    }

    public Object getArrayItem(Object obj, int i) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (i >= 0) {
                if (i >= list.size()) {
                    return null;
                }
                return list.get(i);
            }
            if (Math.abs(i) > list.size()) {
                return null;
            }
            return list.get(list.size() + i);
        }
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            if (i >= 0) {
                if (i >= length) {
                    return null;
                }
                return Array.get(obj, i);
            }
            if (Math.abs(i) > length) {
                return null;
            }
            return Array.get(obj, length + i);
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            Object obj2 = map.get(Integer.valueOf(i));
            if (obj2 == null) {
                return map.get(Integer.toString(i));
            }
            return obj2;
        }
        if (obj instanceof Collection) {
            int i2 = 0;
            for (Object obj3 : (Collection) obj) {
                if (i2 == i) {
                    return obj3;
                }
                i2++;
            }
            return null;
        }
        throw new UnsupportedOperationException();
    }

    public static int compare(Object obj, Object obj2) {
        Object d;
        Object f;
        if (obj.getClass() == obj2.getClass()) {
            return ((Comparable) obj).compareTo(obj2);
        }
        Class<?> cls = obj.getClass();
        Class<?> cls2 = obj2.getClass();
        if (cls == BigDecimal.class) {
            if (cls2 == Integer.class) {
                f = new BigDecimal(((Integer) obj2).intValue());
            } else if (cls2 == Long.class) {
                f = new BigDecimal(((Long) obj2).longValue());
            } else if (cls2 == Float.class) {
                f = new BigDecimal(((Float) obj2).floatValue());
            } else if (cls2 == Double.class) {
                f = new BigDecimal(((Double) obj2).doubleValue());
            }
            obj2 = f;
        } else if (cls == Long.class) {
            if (cls2 == Integer.class) {
                f = new Long(((Integer) obj2).intValue());
                obj2 = f;
            } else {
                if (cls2 == BigDecimal.class) {
                    d = new BigDecimal(((Long) obj).longValue());
                } else if (cls2 == Float.class) {
                    d = new Float(((Long) obj).longValue());
                } else if (cls2 == Double.class) {
                    d = new Double(((Long) obj).longValue());
                }
                obj = d;
            }
        } else if (cls == Integer.class) {
            if (cls2 == Long.class) {
                d = new Long(((Integer) obj).intValue());
            } else if (cls2 == BigDecimal.class) {
                d = new BigDecimal(((Integer) obj).intValue());
            } else if (cls2 == Float.class) {
                d = new Float(((Integer) obj).intValue());
            } else if (cls2 == Double.class) {
                d = new Double(((Integer) obj).intValue());
            }
            obj = d;
        } else if (cls == Double.class) {
            if (cls2 == Integer.class) {
                f = new Double(((Integer) obj2).intValue());
            } else if (cls2 == Long.class) {
                f = new Double(((Long) obj2).longValue());
            } else if (cls2 == Float.class) {
                f = new Double(((Float) obj2).floatValue());
            }
            obj2 = f;
        } else if (cls == Float.class) {
            if (cls2 == Integer.class) {
                f = new Float(((Integer) obj2).intValue());
            } else if (cls2 == Long.class) {
                f = new Float(((Long) obj2).longValue());
            } else if (cls2 == Double.class) {
                d = new Double(((Float) obj).floatValue());
                obj = d;
            }
            obj2 = f;
        }
        return ((Comparable) obj).compareTo(obj2);
    }

    public static class KeySetSegment implements Segment {
        public static final KeySetSegment instance = new KeySetSegment();

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public Object eval(JSONPath jSONPath, Object obj, Object obj2) {
            return jSONPath.evalKeySet(obj2);
        }

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public void extract(JSONPath jSONPath, DefaultJSONParser defaultJSONParser, Context context) {
            throw new UnsupportedOperationException();
        }
    }

    public static class MaxSegment implements Segment {
        public static final MaxSegment instance = new MaxSegment();

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public void extract(JSONPath jSONPath, DefaultJSONParser defaultJSONParser, Context context) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public Object eval(JSONPath jSONPath, Object obj, Object obj2) {
            if (obj instanceof Collection) {
                Object obj3 = null;
                for (Object obj4 : (Collection) obj) {
                    if (obj4 != null && (obj3 == null || JSONPath.compare(obj3, obj4) < 0)) {
                        obj3 = obj4;
                    }
                }
                return obj3;
            }
            throw new UnsupportedOperationException();
        }
    }

    public static class MinSegment implements Segment {
        public static final MinSegment instance = new MinSegment();

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public void extract(JSONPath jSONPath, DefaultJSONParser defaultJSONParser, Context context) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public Object eval(JSONPath jSONPath, Object obj, Object obj2) {
            if (obj instanceof Collection) {
                Object obj3 = null;
                for (Object obj4 : (Collection) obj) {
                    if (obj4 != null && (obj3 == null || JSONPath.compare(obj3, obj4) > 0)) {
                        obj3 = obj4;
                    }
                }
                return obj3;
            }
            throw new UnsupportedOperationException();
        }
    }

    public static class RangeSegment implements Segment {
        public final int end;
        public final int start;
        public final int step;

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public void extract(JSONPath jSONPath, DefaultJSONParser defaultJSONParser, Context context) {
            throw new UnsupportedOperationException();
        }

        public RangeSegment(int i, int i2, int i3) {
            this.start = i;
            this.end = i2;
            this.step = i3;
        }

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public Object eval(JSONPath jSONPath, Object obj, Object obj2) {
            int iIntValue = SizeSegment.instance.eval(jSONPath, obj, obj2).intValue();
            int i = this.start;
            if (i < 0) {
                i += iIntValue;
            }
            int i2 = this.end;
            if (i2 < 0) {
                i2 += iIntValue;
            }
            int i3 = ((i2 - i) / this.step) + 1;
            if (i3 == -1) {
                return null;
            }
            ArrayList arrayList = new ArrayList(i3);
            while (i <= i2 && i < iIntValue) {
                arrayList.add(jSONPath.getArrayItem(obj2, i));
                i += this.step;
            }
            return arrayList;
        }
    }

    public static class SizeSegment implements Segment {
        public static final SizeSegment instance = new SizeSegment();

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public void extract(JSONPath jSONPath, DefaultJSONParser defaultJSONParser, Context context) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson.JSONPath.Segment
        public Integer eval(JSONPath jSONPath, Object obj, Object obj2) {
            return Integer.valueOf(jSONPath.evalSize(obj2));
        }
    }

    public static void arrayAdd(Object obj, String str, Object... objArr) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        compile(str).arrayAdd(obj, objArr);
    }

    public static class DoubleOpSegement implements Filter {
        public final Operator op;
        public final String propertyName;
        public final long propertyNameHash;
        public final double value;

        public DoubleOpSegement(String str, double d, Operator operator) {
            this.propertyName = str;
            this.value = d;
            this.op = operator;
            this.propertyNameHash = TypeUtils.fnv1a_64(str);
        }

        @Override // com.alibaba.fastjson.JSONPath.Filter
        public boolean apply(JSONPath jSONPath, Object obj, Object obj2, Object obj3) {
            Object propertyValue = jSONPath.getPropertyValue(obj3, this.propertyName, this.propertyNameHash);
            if (propertyValue == null || !(propertyValue instanceof Number)) {
                return false;
            }
            double dDoubleValue = ((Number) propertyValue).doubleValue();
            switch (AnonymousClass1.$SwitchMap$com$alibaba$fastjson$JSONPath$Operator[this.op.ordinal()]) {
                case 1:
                    if (dDoubleValue == this.value) {
                    }
                    break;
                case 2:
                    if (dDoubleValue != this.value) {
                    }
                    break;
                case 3:
                    if (dDoubleValue >= this.value) {
                    }
                    break;
                case 4:
                    if (dDoubleValue > this.value) {
                    }
                    break;
                case 5:
                    if (dDoubleValue <= this.value) {
                    }
                    break;
                case 6:
                    if (dDoubleValue < this.value) {
                    }
                    break;
            }
            return false;
        }
    }

    public static class IntInSegement implements Filter {
        public final boolean not;
        public final String propertyName;
        public final long propertyNameHash;
        public final long[] values;

        public IntInSegement(String str, long[] jArr, boolean z) {
            this.propertyName = str;
            this.propertyNameHash = TypeUtils.fnv1a_64(str);
            this.values = jArr;
            this.not = z;
        }

        @Override // com.alibaba.fastjson.JSONPath.Filter
        public boolean apply(JSONPath jSONPath, Object obj, Object obj2, Object obj3) {
            Object propertyValue = jSONPath.getPropertyValue(obj3, this.propertyName, this.propertyNameHash);
            if (propertyValue == null) {
                return false;
            }
            if (propertyValue instanceof Number) {
                long jLongExtractValue = TypeUtils.longExtractValue((Number) propertyValue);
                for (long j : this.values) {
                    if (j == jLongExtractValue) {
                        return !this.not;
                    }
                }
            }
            return this.not;
        }
    }

    public static class IntObjInSegement implements Filter {
        public final boolean not;
        public final String propertyName;
        public final long propertyNameHash;
        public final Long[] values;

        public IntObjInSegement(String str, Long[] lArr, boolean z) {
            this.propertyName = str;
            this.propertyNameHash = TypeUtils.fnv1a_64(str);
            this.values = lArr;
            this.not = z;
        }

        @Override // com.alibaba.fastjson.JSONPath.Filter
        public boolean apply(JSONPath jSONPath, Object obj, Object obj2, Object obj3) {
            Object propertyValue = jSONPath.getPropertyValue(obj3, this.propertyName, this.propertyNameHash);
            int i = 0;
            if (propertyValue == null) {
                Long[] lArr = this.values;
                int length = lArr.length;
                while (i < length) {
                    if (lArr[i] == null) {
                        return !this.not;
                    }
                    i++;
                }
                return this.not;
            }
            if (propertyValue instanceof Number) {
                long jLongExtractValue = TypeUtils.longExtractValue((Number) propertyValue);
                Long[] lArr2 = this.values;
                int length2 = lArr2.length;
                while (i < length2) {
                    Long l = lArr2[i];
                    if (l != null && l.longValue() == jLongExtractValue) {
                        return !this.not;
                    }
                    i++;
                }
            }
            return this.not;
        }
    }

    public static class IntOpSegement implements Filter {
        public final Operator op;
        public final String propertyName;
        public final long propertyNameHash;
        public final long value;
        public BigDecimal valueDecimal;
        public Double valueDouble;
        public Float valueFloat;

        public IntOpSegement(String str, long j, Operator operator) {
            this.propertyName = str;
            this.propertyNameHash = TypeUtils.fnv1a_64(str);
            this.value = j;
            this.op = operator;
        }

        @Override // com.alibaba.fastjson.JSONPath.Filter
        public boolean apply(JSONPath jSONPath, Object obj, Object obj2, Object obj3) {
            Object propertyValue = jSONPath.getPropertyValue(obj3, this.propertyName, this.propertyNameHash);
            if (propertyValue == null || !(propertyValue instanceof Number)) {
                return false;
            }
            if (propertyValue instanceof BigDecimal) {
                if (this.valueDecimal == null) {
                    this.valueDecimal = BigDecimal.valueOf(this.value);
                }
                int iCompareTo = this.valueDecimal.compareTo((BigDecimal) propertyValue);
                switch (AnonymousClass1.$SwitchMap$com$alibaba$fastjson$JSONPath$Operator[this.op.ordinal()]) {
                    case 1:
                        if (iCompareTo == 0) {
                        }
                        break;
                    case 2:
                        if (iCompareTo != 0) {
                        }
                        break;
                    case 3:
                        if (iCompareTo <= 0) {
                        }
                        break;
                    case 4:
                        if (iCompareTo < 0) {
                        }
                        break;
                    case 5:
                        if (iCompareTo >= 0) {
                        }
                        break;
                    case 6:
                        if (iCompareTo > 0) {
                        }
                        break;
                }
                return false;
            }
            if (propertyValue instanceof Float) {
                if (this.valueFloat == null) {
                    this.valueFloat = Float.valueOf(this.value);
                }
                int iCompareTo2 = this.valueFloat.compareTo((Float) propertyValue);
                switch (AnonymousClass1.$SwitchMap$com$alibaba$fastjson$JSONPath$Operator[this.op.ordinal()]) {
                    case 1:
                        if (iCompareTo2 == 0) {
                        }
                        break;
                    case 2:
                        if (iCompareTo2 != 0) {
                        }
                        break;
                    case 3:
                        if (iCompareTo2 <= 0) {
                        }
                        break;
                    case 4:
                        if (iCompareTo2 < 0) {
                        }
                        break;
                    case 5:
                        if (iCompareTo2 >= 0) {
                        }
                        break;
                    case 6:
                        if (iCompareTo2 > 0) {
                        }
                        break;
                }
                return false;
            }
            if (propertyValue instanceof Double) {
                if (this.valueDouble == null) {
                    this.valueDouble = Double.valueOf(this.value);
                }
                int iCompareTo3 = this.valueDouble.compareTo((Double) propertyValue);
                switch (AnonymousClass1.$SwitchMap$com$alibaba$fastjson$JSONPath$Operator[this.op.ordinal()]) {
                    case 1:
                        if (iCompareTo3 == 0) {
                        }
                        break;
                    case 2:
                        if (iCompareTo3 != 0) {
                        }
                        break;
                    case 3:
                        if (iCompareTo3 <= 0) {
                        }
                        break;
                    case 4:
                        if (iCompareTo3 < 0) {
                        }
                        break;
                    case 5:
                        if (iCompareTo3 >= 0) {
                        }
                        break;
                    case 6:
                        if (iCompareTo3 > 0) {
                        }
                        break;
                }
                return false;
            }
            long jLongExtractValue = TypeUtils.longExtractValue((Number) propertyValue);
            switch (AnonymousClass1.$SwitchMap$com$alibaba$fastjson$JSONPath$Operator[this.op.ordinal()]) {
                case 1:
                    if (jLongExtractValue == this.value) {
                    }
                    break;
                case 2:
                    if (jLongExtractValue != this.value) {
                    }
                    break;
                case 3:
                    if (jLongExtractValue >= this.value) {
                    }
                    break;
                case 4:
                    if (jLongExtractValue > this.value) {
                    }
                    break;
                case 5:
                    if (jLongExtractValue <= this.value) {
                    }
                    break;
                case 6:
                    if (jLongExtractValue < this.value) {
                    }
                    break;
            }
            return false;
        }
    }

    public static class RefOpSegement implements Filter {
        public final Operator op;
        public final String propertyName;
        public final long propertyNameHash;
        public final Segment refSgement;

        public RefOpSegement(String str, Segment segment, Operator operator) {
            this.propertyName = str;
            this.refSgement = segment;
            this.op = operator;
            this.propertyNameHash = TypeUtils.fnv1a_64(str);
        }

        @Override // com.alibaba.fastjson.JSONPath.Filter
        public boolean apply(JSONPath jSONPath, Object obj, Object obj2, Object obj3) {
            Object propertyValue = jSONPath.getPropertyValue(obj3, this.propertyName, this.propertyNameHash);
            if (propertyValue == null || !(propertyValue instanceof Number)) {
                return false;
            }
            Object objEval = this.refSgement.eval(jSONPath, obj, obj);
            if ((objEval instanceof Integer) || (objEval instanceof Long) || (objEval instanceof Short) || (objEval instanceof Byte)) {
                long jLongExtractValue = TypeUtils.longExtractValue((Number) objEval);
                if (!(propertyValue instanceof Integer) && !(propertyValue instanceof Long) && !(propertyValue instanceof Short) && !(propertyValue instanceof Byte)) {
                    if (propertyValue instanceof BigDecimal) {
                        int iCompareTo = BigDecimal.valueOf(jLongExtractValue).compareTo((BigDecimal) propertyValue);
                        switch (AnonymousClass1.$SwitchMap$com$alibaba$fastjson$JSONPath$Operator[this.op.ordinal()]) {
                            case 1:
                                if (iCompareTo != 0) {
                                    return false;
                                }
                                return true;
                            case 2:
                                if (iCompareTo == 0) {
                                    return false;
                                }
                                return true;
                            case 3:
                                if (iCompareTo > 0) {
                                    return false;
                                }
                                return true;
                            case 4:
                                if (iCompareTo >= 0) {
                                    return false;
                                }
                                return true;
                            case 5:
                                if (iCompareTo < 0) {
                                    return false;
                                }
                                return true;
                            case 6:
                                if (iCompareTo <= 0) {
                                    return false;
                                }
                                return true;
                            default:
                                return false;
                        }
                    }
                } else {
                    long jLongExtractValue2 = TypeUtils.longExtractValue((Number) propertyValue);
                    switch (AnonymousClass1.$SwitchMap$com$alibaba$fastjson$JSONPath$Operator[this.op.ordinal()]) {
                        case 1:
                            if (jLongExtractValue2 != jLongExtractValue) {
                                return false;
                            }
                            return true;
                        case 2:
                            if (jLongExtractValue2 == jLongExtractValue) {
                                return false;
                            }
                            return true;
                        case 3:
                            if (jLongExtractValue2 < jLongExtractValue) {
                                return false;
                            }
                            return true;
                        case 4:
                            if (jLongExtractValue2 <= jLongExtractValue) {
                                return false;
                            }
                            return true;
                        case 5:
                            if (jLongExtractValue2 > jLongExtractValue) {
                                return false;
                            }
                            return true;
                        case 6:
                            if (jLongExtractValue2 >= jLongExtractValue) {
                                return false;
                            }
                            return true;
                    }
                }
            }
            throw new UnsupportedOperationException();
        }
    }

    public static class RegMatchSegement implements Filter {
        public final Operator op;
        public final Pattern pattern;
        public final String propertyName;
        public final long propertyNameHash;

        public RegMatchSegement(String str, Pattern pattern, Operator operator) {
            this.propertyName = str;
            this.propertyNameHash = TypeUtils.fnv1a_64(str);
            this.pattern = pattern;
            this.op = operator;
        }

        @Override // com.alibaba.fastjson.JSONPath.Filter
        public boolean apply(JSONPath jSONPath, Object obj, Object obj2, Object obj3) {
            Object propertyValue = jSONPath.getPropertyValue(obj3, this.propertyName, this.propertyNameHash);
            if (propertyValue == null) {
                return false;
            }
            return this.pattern.matcher(propertyValue.toString()).matches();
        }
    }

    public static class StringInSegement implements Filter {
        public final boolean not;
        public final String propertyName;
        public final long propertyNameHash;
        public final String[] values;

        public StringInSegement(String str, String[] strArr, boolean z) {
            this.propertyName = str;
            this.propertyNameHash = TypeUtils.fnv1a_64(str);
            this.values = strArr;
            this.not = z;
        }

        @Override // com.alibaba.fastjson.JSONPath.Filter
        public boolean apply(JSONPath jSONPath, Object obj, Object obj2, Object obj3) {
            Object propertyValue = jSONPath.getPropertyValue(obj3, this.propertyName, this.propertyNameHash);
            for (String str : this.values) {
                if (str == propertyValue) {
                    return !this.not;
                }
                if (str != null && str.equals(propertyValue)) {
                    return !this.not;
                }
            }
            return this.not;
        }
    }

    public static class StringOpSegement implements Filter {
        public final Operator op;
        public final String propertyName;
        public final long propertyNameHash;
        public final String value;

        public StringOpSegement(String str, String str2, Operator operator) {
            this.propertyName = str;
            this.propertyNameHash = TypeUtils.fnv1a_64(str);
            this.value = str2;
            this.op = operator;
        }

        @Override // com.alibaba.fastjson.JSONPath.Filter
        public boolean apply(JSONPath jSONPath, Object obj, Object obj2, Object obj3) {
            Object propertyValue = jSONPath.getPropertyValue(obj3, this.propertyName, this.propertyNameHash);
            Operator operator = this.op;
            if (operator == Operator.EQ) {
                return this.value.equals(propertyValue);
            }
            if (operator == Operator.NE) {
                return !this.value.equals(propertyValue);
            }
            if (propertyValue == null) {
                return false;
            }
            int iCompareTo = this.value.compareTo(propertyValue.toString());
            Operator operator2 = this.op;
            if (operator2 == Operator.GE) {
                if (iCompareTo <= 0) {
                    return true;
                }
                return false;
            }
            if (operator2 == Operator.GT) {
                if (iCompareTo < 0) {
                    return true;
                }
                return false;
            }
            if (operator2 == Operator.LE) {
                if (iCompareTo >= 0) {
                    return true;
                }
                return false;
            }
            if (operator2 == Operator.LT && iCompareTo > 0) {
                return true;
            }
            return false;
        }
    }

    public static boolean containsValue(Object obj, String str, Object obj2) {
        return compile(str).containsValue(obj, obj2);
    }

    public static boolean set(Object obj, String str, Object obj2) {
        return compile(str).set(obj, obj2);
    }

    /* loaded from: classes48.dex */
    public static class FilterGroup implements Filter {
        public boolean and;
        public List<Filter> fitlers;

        public FilterGroup(Filter filter, Filter filter2, boolean z) {
            ArrayList arrayList = new ArrayList(2);
            this.fitlers = arrayList;
            arrayList.add(filter);
            this.fitlers.add(filter2);
            this.and = z;
        }

        @Override // com.alibaba.fastjson.JSONPath.Filter
        public boolean apply(JSONPath jSONPath, Object obj, Object obj2, Object obj3) {
            if (this.and) {
                Iterator<Filter> it = this.fitlers.iterator();
                while (it.hasNext()) {
                    if (!it.next().apply(jSONPath, obj, obj2, obj3)) {
                        return false;
                    }
                }
                return true;
            }
            Iterator<Filter> it2 = this.fitlers.iterator();
            while (it2.hasNext()) {
                if (it2.next().apply(jSONPath, obj, obj2, obj3)) {
                    return true;
                }
            }
            return false;
        }
    }

    public static class RlikeSegement implements Filter {
        public final boolean not;
        public final Pattern pattern;
        public final String propertyName;
        public final long propertyNameHash;

        public RlikeSegement(String str, String str2, boolean z) {
            this.propertyName = str;
            this.propertyNameHash = TypeUtils.fnv1a_64(str);
            this.pattern = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str2);
            this.not = z;
        }

        @Override // com.alibaba.fastjson.JSONPath.Filter
        public boolean apply(JSONPath jSONPath, Object obj, Object obj2, Object obj3) {
            Object propertyValue = jSONPath.getPropertyValue(obj3, this.propertyName, this.propertyNameHash);
            if (propertyValue == null) {
                return false;
            }
            boolean zMatches = this.pattern.matcher(propertyValue.toString()).matches();
            if (this.not) {
                return !zMatches;
            }
            return zMatches;
        }
    }

    public static class ValueSegment implements Filter {
        public boolean eq;
        public final String propertyName;
        public final long propertyNameHash;
        public final Object value;

        public ValueSegment(String str, Object obj, boolean z) {
            this.eq = true;
            if (obj != null) {
                this.propertyName = str;
                this.propertyNameHash = TypeUtils.fnv1a_64(str);
                this.value = obj;
                this.eq = z;
                return;
            }
            throw new IllegalArgumentException("value is null");
        }

        @Override // com.alibaba.fastjson.JSONPath.Filter
        public boolean apply(JSONPath jSONPath, Object obj, Object obj2, Object obj3) {
            boolean zEquals = this.value.equals(jSONPath.getPropertyValue(obj3, this.propertyName, this.propertyNameHash));
            if (!this.eq) {
                return !zEquals;
            }
            return zEquals;
        }
    }

    public JSONPath(String str, SerializeConfig serializeConfig, ParserConfig parserConfig) {
        if (str != null && str.length() != 0) {
            this.path = str;
            this.serializeConfig = serializeConfig;
            this.parserConfig = parserConfig;
            return;
        }
        throw new JSONPathException("json-path can not be null or empty");
    }

    public boolean removeArrayItem(JSONPath jSONPath, Object obj, int i) {
        if (obj instanceof List) {
            List list = (List) obj;
            if (i >= 0) {
                if (i >= list.size()) {
                    return false;
                }
                list.remove(i);
                return true;
            }
            int size = list.size() + i;
            if (size < 0) {
                return false;
            }
            list.remove(size);
            return true;
        }
        Class<?> cls = obj.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unsupported set operation.");
        sb.append(cls);
        throw new JSONPathException(StringBuilderCache.release(sb));
    }

    public boolean removePropertyValue(Object obj, String str, boolean z) {
        JavaBeanDeserializer javaBeanDeserializer;
        boolean z2 = true;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (map.remove(str) == null) {
                z2 = false;
            }
            if (z) {
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    removePropertyValue(it.next(), str, z);
                }
            }
            return z2;
        }
        ObjectDeserializer deserializer = this.parserConfig.getDeserializer(obj.getClass());
        if ((deserializer instanceof JavaBeanDeserializer) && (javaBeanDeserializer = (JavaBeanDeserializer) deserializer) != null) {
            FieldDeserializer fieldDeserializer = javaBeanDeserializer.getFieldDeserializer(str);
            if (fieldDeserializer != null) {
                fieldDeserializer.setValue(obj, (String) null);
            } else {
                z2 = false;
            }
            if (z) {
                for (Object obj2 : getPropertyValues(obj)) {
                    if (obj2 != null) {
                        removePropertyValue(obj2, str, z);
                    }
                }
            }
            return z2;
        }
        if (z) {
            return false;
        }
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean set(java.lang.Object r10, java.lang.Object r11, boolean r12) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r9 = this;
            r8 = 0
            if (r10 != 0) goto L4
            return r8
        L4:
            r9.init()
            r6 = 0
            r3 = r10
            r5 = 0
            r2 = r6
        Lb:
            com.alibaba.fastjson.JSONPath$Segment[] r1 = r9.segments
            int r0 = r1.length
            r7 = 1
            if (r5 >= r0) goto L7f
            r4 = r1[r5]
            java.lang.Object r1 = r4.eval(r9, r10, r3)
            if (r1 != 0) goto L5d
            com.alibaba.fastjson.JSONPath$Segment[] r1 = r9.segments
            int r0 = r1.length
            int r0 = r0 - r7
            if (r5 >= r0) goto L7c
            int r0 = r5 + 1
            r1 = r1[r0]
        L23:
            boolean r0 = r1 instanceof com.alibaba.fastjson.JSONPath.PropertySegment
            if (r0 == 0) goto L72
            boolean r0 = r4 instanceof com.alibaba.fastjson.JSONPath.PropertySegment
            if (r0 == 0) goto L6c
            r0 = r4
            com.alibaba.fastjson.JSONPath$PropertySegment r0 = (com.alibaba.fastjson.JSONPath.PropertySegment) r0
            java.lang.String r1 = r0.propertyName
            java.lang.Class r0 = r3.getClass()
            com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer r0 = r9.getJavaBeanDeserializer(r0)
            if (r0 == 0) goto L6c
            com.alibaba.fastjson.parser.deserializer.FieldDeserializer r0 = r0.getFieldDeserializer(r1)
            com.alibaba.fastjson.util.FieldInfo r0 = r0.fieldInfo
            java.lang.Class<?> r2 = r0.fieldClass
            com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer r1 = r9.getJavaBeanDeserializer(r2)
            if (r1 == 0) goto L6c
            com.alibaba.fastjson.util.JavaBeanInfo r0 = r1.beanInfo
            java.lang.reflect.Constructor<?> r0 = r0.defaultConstructor
            if (r0 == 0) goto L7e
            java.lang.Object r1 = r1.createInstance(r6, r2)
            if (r1 == 0) goto L83
        L54:
            boolean r0 = r4 instanceof com.alibaba.fastjson.JSONPath.PropertySegment
            if (r0 == 0) goto L62
            com.alibaba.fastjson.JSONPath$PropertySegment r4 = (com.alibaba.fastjson.JSONPath.PropertySegment) r4
            r4.setValue(r9, r3, r1)
        L5d:
            int r5 = r5 + 1
            r2 = r3
            r3 = r1
            goto Lb
        L62:
            boolean r0 = r4 instanceof com.alibaba.fastjson.JSONPath.ArrayAccessSegment
            if (r0 == 0) goto L83
            com.alibaba.fastjson.JSONPath$ArrayAccessSegment r4 = (com.alibaba.fastjson.JSONPath.ArrayAccessSegment) r4
            r4.setValue(r9, r3, r1)
            goto L5d
        L6c:
            com.alibaba.fastjson.JSONObject r1 = new com.alibaba.fastjson.JSONObject
            r1.<init>()
            goto L54
        L72:
            boolean r0 = r1 instanceof com.alibaba.fastjson.JSONPath.ArrayAccessSegment
            if (r0 == 0) goto L83
            com.alibaba.fastjson.JSONArray r1 = new com.alibaba.fastjson.JSONArray
            r1.<init>()
            goto L54
        L7c:
            r1 = r6
            goto L23
        L7e:
            return r8
        L7f:
            r3 = r2
            if (r3 != 0) goto L83
            return r8
        L83:
            com.alibaba.fastjson.JSONPath$Segment[] r1 = r9.segments
            int r0 = r1.length
            int r0 = r0 - r7
            r1 = r1[r0]
            boolean r0 = r1 instanceof com.alibaba.fastjson.JSONPath.PropertySegment
            if (r0 == 0) goto L93
            com.alibaba.fastjson.JSONPath$PropertySegment r1 = (com.alibaba.fastjson.JSONPath.PropertySegment) r1
            r1.setValue(r9, r3, r11)
            return r7
        L93:
            boolean r0 = r1 instanceof com.alibaba.fastjson.JSONPath.ArrayAccessSegment
            if (r0 == 0) goto L9e
            com.alibaba.fastjson.JSONPath$ArrayAccessSegment r1 = (com.alibaba.fastjson.JSONPath.ArrayAccessSegment) r1
            boolean r0 = r1.setValue(r9, r3, r11)
            return r0
        L9e:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.JSONPath.set(java.lang.Object, java.lang.Object, boolean):boolean");
    }

    public void deepScan(Object obj, String str, List<Object> list) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object value = entry.getValue();
                if (str.equals(entry.getKey())) {
                    if (value instanceof Collection) {
                        list.addAll((Collection) value);
                    } else {
                        list.add(value);
                    }
                } else if (value != null && !ParserConfig.isPrimitive2(value.getClass())) {
                    deepScan(value, str, list);
                }
            }
            return;
        }
        if (obj instanceof Collection) {
            for (Object obj2 : (Collection) obj) {
                if (!ParserConfig.isPrimitive2(obj2.getClass())) {
                    deepScan(obj2, str, list);
                }
            }
            return;
        }
        JavaBeanSerializer javaBeanSerializer = getJavaBeanSerializer(obj.getClass());
        if (javaBeanSerializer != null) {
            try {
                FieldSerializer fieldSerializer = javaBeanSerializer.getFieldSerializer(str);
                if (fieldSerializer != null) {
                    try {
                        try {
                            list.add(fieldSerializer.getPropertyValueDirect(obj));
                            return;
                        } catch (InvocationTargetException e) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("getFieldValue error.");
                            sb.append(str);
                            throw new JSONException(StringBuilderCache.release(sb), e);
                        }
                    } catch (IllegalAccessException e2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getFieldValue error.");
                        sb2.append(str);
                        throw new JSONException(StringBuilderCache.release(sb2), e2);
                    }
                }
                Iterator<Object> it = javaBeanSerializer.getFieldValues(obj).iterator();
                while (it.hasNext()) {
                    deepScan(it.next(), str, list);
                }
                return;
            } catch (Exception e3) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("jsonpath error, path ");
                sb3.append(this.path);
                sb3.append(", segement ");
                sb3.append(str);
                throw new JSONPathException(StringBuilderCache.release(sb3), e3);
            }
        }
        if (obj instanceof List) {
            List list2 = (List) obj;
            for (int i = 0; i < list2.size(); i++) {
                deepScan(list2.get(i), str, list);
            }
        }
    }

    public Object getPropertyValue(Object obj, String str, long j) {
        Object object = obj;
        JSONArray jSONArray = null;
        if (object == null) {
            return null;
        }
        if (object instanceof String) {
            try {
                object = JSON.parseObject((String) object);
            } catch (Exception unused) {
            }
        }
        if (object instanceof Map) {
            Map map = (Map) object;
            Object obj2 = map.get(str);
            if (obj2 == null) {
                if (5614464919154503228L == j || -1580386065683472715L == j) {
                    return Integer.valueOf(map.size());
                }
                return obj2;
            }
            return obj2;
        }
        JavaBeanSerializer javaBeanSerializer = getJavaBeanSerializer(object.getClass());
        if (javaBeanSerializer != null) {
            try {
                return javaBeanSerializer.getFieldValue(object, str, j, false);
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("jsonpath error, path ");
                sb.append(this.path);
                sb.append(", segement ");
                sb.append(str);
                throw new JSONPathException(StringBuilderCache.release(sb), e);
            }
        }
        int i = 0;
        if (object instanceof List) {
            List list = (List) object;
            if (5614464919154503228L == j || -1580386065683472715L == j) {
                return Integer.valueOf(list.size());
            }
            while (i < list.size()) {
                Object obj3 = list.get(i);
                if (obj3 == list) {
                    if (jSONArray == null) {
                        jSONArray = new JSONArray(list.size());
                    }
                    jSONArray.add(obj3);
                } else {
                    Object propertyValue = getPropertyValue(obj3, str, j);
                    if (propertyValue instanceof Collection) {
                        Collection<? extends Object> collection = (Collection) propertyValue;
                        if (jSONArray == null) {
                            jSONArray = new JSONArray(list.size());
                        }
                        jSONArray.addAll(collection);
                    } else if (propertyValue != null) {
                        if (jSONArray == null) {
                            jSONArray = new JSONArray(list.size());
                        }
                        jSONArray.add(propertyValue);
                    }
                }
                i++;
            }
            if (jSONArray == null) {
                return Collections.emptyList();
            }
            return jSONArray;
        }
        if (object instanceof Object[]) {
            Object[] objArr = (Object[]) object;
            if (5614464919154503228L != j && -1580386065683472715L != j) {
                JSONArray jSONArray2 = new JSONArray(objArr.length);
                while (i < objArr.length) {
                    Object[] objArr2 = objArr[i];
                    if (objArr2 == objArr) {
                        jSONArray2.add(objArr2);
                    } else {
                        Object propertyValue2 = getPropertyValue(objArr2, str, j);
                        if (propertyValue2 instanceof Collection) {
                            jSONArray2.addAll((Collection) propertyValue2);
                        } else if (propertyValue2 != null) {
                            jSONArray2.add(propertyValue2);
                        }
                    }
                    i++;
                }
                return jSONArray2;
            }
            return Integer.valueOf(objArr.length);
        }
        if (object instanceof Enum) {
            Enum r4 = (Enum) object;
            if (-4270347329889690746L == j) {
                return r4.name();
            }
            if (-1014497654951707614L == j) {
                return Integer.valueOf(r4.ordinal());
            }
        }
        if (object instanceof Calendar) {
            Calendar calendar = (Calendar) object;
            if (8963398325558730460L == j) {
                return Integer.valueOf(calendar.get(1));
            }
            if (-811277319855450459L == j) {
                return Integer.valueOf(calendar.get(2));
            }
            if (-3851359326990528739L == j) {
                return Integer.valueOf(calendar.get(5));
            }
            if (4647432019745535567L == j) {
                return Integer.valueOf(calendar.get(11));
            }
            if (6607618197526598121L == j) {
                return Integer.valueOf(calendar.get(12));
            }
            if (-6586085717218287427L == j) {
                return Integer.valueOf(calendar.get(13));
            }
        }
        return null;
    }

    public static class IntBetweenSegement implements Filter {
        public final long endValue;
        public final boolean not;
        public final String propertyName;
        public final long propertyNameHash;
        public final long startValue;

        public IntBetweenSegement(String str, long j, long j2, boolean z) {
            this.propertyName = str;
            this.propertyNameHash = TypeUtils.fnv1a_64(str);
            this.startValue = j;
            this.endValue = j2;
            this.not = z;
        }

        @Override // com.alibaba.fastjson.JSONPath.Filter
        public boolean apply(JSONPath jSONPath, Object obj, Object obj2, Object obj3) {
            Object propertyValue = jSONPath.getPropertyValue(obj3, this.propertyName, this.propertyNameHash);
            if (propertyValue == null) {
                return false;
            }
            if (propertyValue instanceof Number) {
                long jLongExtractValue = TypeUtils.longExtractValue((Number) propertyValue);
                if (jLongExtractValue >= this.startValue && jLongExtractValue <= this.endValue) {
                    return !this.not;
                }
            }
            return this.not;
        }
    }

    public static class MatchSegement implements Filter {
        public final String[] containsValues;
        public final String endsWithValue;
        public final int minLength;
        public final boolean not;
        public final String propertyName;
        public final long propertyNameHash;
        public final String startsWithValue;

        @Override // com.alibaba.fastjson.JSONPath.Filter
        public boolean apply(JSONPath jSONPath, Object obj, Object obj2, Object obj3) {
            int length;
            Object propertyValue = jSONPath.getPropertyValue(obj3, this.propertyName, this.propertyNameHash);
            if (propertyValue == null) {
                return false;
            }
            String string = propertyValue.toString();
            if (string.length() < this.minLength) {
                return this.not;
            }
            String str = this.startsWithValue;
            if (str != null) {
                if (!string.startsWith(str)) {
                    return this.not;
                }
                length = this.startsWithValue.length();
            } else {
                length = 0;
            }
            String[] strArr = this.containsValues;
            if (strArr != null) {
                for (String str2 : strArr) {
                    int iIndexOf = string.indexOf(str2, length);
                    if (iIndexOf == -1) {
                        return this.not;
                    }
                    length = iIndexOf + str2.length();
                }
            }
            String str3 = this.endsWithValue;
            if (str3 != null && !string.endsWith(str3)) {
                return this.not;
            }
            return !this.not;
        }

        public MatchSegement(String str, String str2, String str3, String[] strArr, boolean z) {
            int length;
            this.propertyName = str;
            this.propertyNameHash = TypeUtils.fnv1a_64(str);
            this.startsWithValue = str2;
            this.endsWithValue = str3;
            this.containsValues = strArr;
            this.not = z;
            if (str2 != null) {
                length = str2.length();
            } else {
                length = 0;
            }
            length = str3 != null ? length + str3.length() : length;
            if (strArr != null) {
                for (String str4 : strArr) {
                    length += str4.length();
                }
            }
            this.minLength = length;
        }
    }

    public boolean setArrayItem(JSONPath jSONPath, Object obj, int i, Object obj2) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        if (obj instanceof List) {
            List list = (List) obj;
            if (i >= 0) {
                list.set(i, obj2);
                return true;
            }
            list.set(list.size() + i, obj2);
            return true;
        }
        Class<?> cls = obj.getClass();
        if (cls.isArray()) {
            int length = Array.getLength(obj);
            if (i >= 0) {
                if (i < length) {
                    Array.set(obj, i, obj2);
                }
            } else if (Math.abs(i) <= length) {
                Array.set(obj, length + i, obj2);
                return true;
            }
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unsupported set operation.");
        sb.append(cls);
        throw new JSONPathException(StringBuilderCache.release(sb));
    }

    public boolean setPropertyValue(Object obj, String str, long j, Object obj2) {
        JavaBeanDeserializer javaBeanDeserializer;
        if (obj instanceof Map) {
            ((Map) obj).put(str, obj2);
            return true;
        }
        if (obj instanceof List) {
            for (Object obj3 : (List) obj) {
                if (obj3 != null) {
                    setPropertyValue(obj3, str, j, obj2);
                }
            }
            return true;
        }
        ObjectDeserializer deserializer = this.parserConfig.getDeserializer(obj.getClass());
        if ((deserializer instanceof JavaBeanDeserializer) && (javaBeanDeserializer = (JavaBeanDeserializer) deserializer) != null) {
            FieldDeserializer fieldDeserializer = javaBeanDeserializer.getFieldDeserializer(j);
            if (fieldDeserializer == null) {
                return false;
            }
            fieldDeserializer.setValue(obj, obj2);
            return true;
        }
        throw new UnsupportedOperationException();
    }

    public void deepSet(Object obj, String str, long j, Object obj2) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (map.containsKey(str)) {
                map.get(str);
                map.put(str, obj2);
                return;
            } else {
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    deepSet(it.next(), str, j, obj2);
                }
                return;
            }
        }
        Class<?> cls = obj.getClass();
        JavaBeanDeserializer javaBeanDeserializer = getJavaBeanDeserializer(cls);
        if (javaBeanDeserializer != null) {
            try {
                FieldDeserializer fieldDeserializer = javaBeanDeserializer.getFieldDeserializer(str);
                if (fieldDeserializer != null) {
                    fieldDeserializer.setValue(obj, obj2);
                    return;
                }
                Iterator<Object> it2 = getJavaBeanSerializer(cls).getObjectFieldValues(obj).iterator();
                while (it2.hasNext()) {
                    deepSet(it2.next(), str, j, obj2);
                }
                return;
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("jsonpath error, path ");
                sb.append(this.path);
                sb.append(", segement ");
                sb.append(str);
                throw new JSONPathException(StringBuilderCache.release(sb), e);
            }
        }
        if (obj instanceof List) {
            List list = (List) obj;
            for (int i = 0; i < list.size(); i++) {
                deepSet(list.get(i), str, j, obj2);
            }
        }
    }

    public static Object extract(String str, String str2, ParserConfig parserConfig, int i, Feature... featureArr) {
        DefaultJSONParser defaultJSONParser = new DefaultJSONParser(str, parserConfig, i | Feature.OrderedField.mask);
        Object objExtract = compile(str2).extract(defaultJSONParser);
        defaultJSONParser.lexer.close();
        return objExtract;
    }

    public static void paths(Map<Object, String> map, Map<String, Object> map2, String str, Object obj, SerializeConfig serializeConfig) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        StringBuilder sb;
        StringBuilder sb2;
        StringBuilder sb3;
        StringBuilder sb4;
        if (obj == null) {
            return;
        }
        int i = 0;
        if (map.put(obj, str) != null && !(obj instanceof String) && !(obj instanceof Number) && !(obj instanceof Date) && !(obj instanceof UUID)) {
            return;
        }
        map2.put(str, obj);
        if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                if (key instanceof String) {
                    if (str.equals("/")) {
                        sb4 = StringBuilderCache.get();
                    } else {
                        sb4 = StringBuilderCache.get();
                        sb4.append(str);
                    }
                    sb4.append("/");
                    sb4.append(key);
                    paths(map, map2, StringBuilderCache.release(sb4), entry.getValue(), serializeConfig);
                }
            }
            return;
        }
        if (obj instanceof Collection) {
            for (Object obj2 : (Collection) obj) {
                if (str.equals("/")) {
                    sb3 = StringBuilderCache.get();
                } else {
                    sb3 = StringBuilderCache.get();
                    sb3.append(str);
                }
                sb3.append("/");
                sb3.append(i);
                paths(map, map2, StringBuilderCache.release(sb3), obj2, serializeConfig);
                i++;
            }
            return;
        }
        Class<?> cls = obj.getClass();
        if (cls.isArray()) {
            int length = Array.getLength(obj);
            while (i < length) {
                Object obj3 = Array.get(obj, i);
                if (str.equals("/")) {
                    sb2 = StringBuilderCache.get();
                } else {
                    sb2 = StringBuilderCache.get();
                    sb2.append(str);
                }
                sb2.append("/");
                sb2.append(i);
                paths(map, map2, StringBuilderCache.release(sb2), obj3, serializeConfig);
                i++;
            }
            return;
        }
        if (!ParserConfig.isPrimitive2(cls) && !cls.isEnum()) {
            ObjectSerializer objectWriter = serializeConfig.getObjectWriter(cls);
            if (objectWriter instanceof JavaBeanSerializer) {
                try {
                    for (Map.Entry<String, Object> entry2 : ((JavaBeanSerializer) objectWriter).getFieldValuesMap(obj).entrySet()) {
                        String key2 = entry2.getKey();
                        if (key2 instanceof String) {
                            if (str.equals("/")) {
                                sb = StringBuilderCache.get();
                                sb.append("/");
                                sb.append(key2);
                            } else {
                                sb = StringBuilderCache.get();
                                sb.append(str);
                                sb.append("/");
                                sb.append(key2);
                            }
                            paths(map, map2, StringBuilderCache.release(sb), entry2.getValue(), serializeConfig);
                        }
                    }
                } catch (Exception e) {
                    throw new JSONException("toJSON error", e);
                }
            }
        }
    }
}
