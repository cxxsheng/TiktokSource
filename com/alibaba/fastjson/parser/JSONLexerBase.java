package com.alibaba.fastjson.parser;

import androidx.core.view.MotionEventCompat;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.util.IOUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.io.Closeable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;

/* loaded from: classes49.dex */
public abstract class JSONLexerBase implements JSONLexer, Closeable {
    public static final ThreadLocal<char[]> SBUF_LOCAL = new ThreadLocal<>();
    public static final int[] digits;
    public static final char[] typeFieldName;
    public int bp;
    public Calendar calendar;
    public char ch;
    public int eofPos;
    public int features;
    public boolean hasSpecial;
    public int matchStat;
    public int np;
    public int pos;
    public char[] sbuf;
    public int sp;
    public String stringDefaultValue;
    public int token;
    public TimeZone timeZone = JSON.defaultTimeZone;
    public Locale locale = JSON.defaultLocale;

    public static boolean isWhitespace(char c) {
        if (c <= ' ') {
            return c == ' ' || c == '\n' || c == '\r' || c == '\t' || c == '\f' || c == '\b';
        }
        return false;
    }

    public abstract String addSymbol(int i, int i2, int i3, SymbolTable symbolTable);

    public abstract void arrayCopy(int i, char[] cArr, int i2, int i3);

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public abstract byte[] bytesValue();

    public abstract boolean charArrayCompare(char[] cArr);

    public abstract char charAt(int i);

    public abstract void copyTo(int i, int i2, char[] cArr);

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public abstract BigDecimal decimalValue();

    public abstract int indexOf(char c, int i);

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public String info() {
        return "";
    }

    public abstract boolean isEOF();

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public abstract char next();

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public abstract String numberString();

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void resetStringPosition() {
        this.sp = 0;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public abstract String stringVal();

    public abstract String subString(int i, int i2);

    public abstract char[] sub_chars(int i, int i2);

    public Calendar getCalendar() {
        return this.calendar;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final char getCurrent() {
        return this.ch;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public int getFeatures() {
        return this.features;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public Locale getLocale() {
        return this.locale;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public TimeZone getTimeZone() {
        return this.timeZone;
    }

    public final int matchStat() {
        return this.matchStat;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final int pos() {
        return this.pos;
    }

    public final String stringDefaultValue() {
        return this.stringDefaultValue;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final int token() {
        return this.token;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void nextTokenWithColon() {
        nextTokenWithChar(':');
    }

    public final void scanNullOrNew() {
        scanNullOrNew(true);
    }

    public void skipArray() {
        throw new UnsupportedOperationException();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final String tokenName() {
        return JSONToken.name(this.token);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        char[] cArr = this.sbuf;
        if (cArr.length <= 8192) {
            SBUF_LOCAL.set(cArr);
        }
        this.sbuf = null;
    }

    public double doubleValue() {
        return Double.parseDouble(numberString());
    }

    public void skipObject() {
        throw new UnsupportedOperationException();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public boolean isBlankInput() {
        int i = 0;
        while (true) {
            char cCharAt = charAt(i);
            if (cCharAt == 26) {
                this.token = 20;
                return true;
            }
            if (!isWhitespace(cCharAt)) {
                return false;
            }
            i++;
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public float floatValue() throws NumberFormatException {
        char cCharAt;
        String strNumberString = numberString();
        float f = Float.parseFloat(strNumberString);
        if ((f == 0.0f || f == Float.POSITIVE_INFINITY) && (cCharAt = strNumberString.charAt(0)) > '0' && cCharAt <= '9') {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("float overflow : ");
            sb.append(strNumberString);
            throw new JSONException(StringBuilderCache.release(sb));
        }
        return f;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final boolean isRef() {
        if (this.sp != 4 || charAt(this.np + 1) != '$' || charAt(this.np + 2) != 'r' || charAt(this.np + 3) != 'e' || charAt(this.np + 4) != 'f') {
            return false;
        }
        return true;
    }

    public final void nextIdent() {
        while (isWhitespace(this.ch)) {
            next();
        }
        char c = this.ch;
        if (c != '_' && c != '$' && !Character.isLetter(c)) {
            nextToken();
        } else {
            scanIdent();
        }
    }

    public void skipComment() {
        char c;
        next();
        char c2 = this.ch;
        if (c2 != '/') {
            if (c2 == '*') {
                next();
                while (true) {
                    char c3 = this.ch;
                    if (c3 != 26) {
                        if (c3 == '*') {
                            next();
                            if (this.ch == '/') {
                                next();
                                return;
                            }
                        } else {
                            next();
                        }
                    } else {
                        return;
                    }
                }
            } else {
                throw new JSONException("invalid comment");
            }
        } else {
            do {
                next();
                c = this.ch;
                if (c == '\n') {
                    next();
                    return;
                }
            } while (c != 26);
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void skipWhitespace() {
        while (true) {
            char c = this.ch;
            if (c <= '/') {
                if (c != ' ' && c != '\r' && c != '\n' && c != '\t' && c != '\f' && c != '\b') {
                    if (c == '/') {
                        skipComment();
                    } else {
                        return;
                    }
                } else {
                    next();
                }
            } else {
                return;
            }
        }
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\"");
        sb.append(JSON.DEFAULT_TYPE_KEY);
        sb.append("\":\"");
        typeFieldName = StringBuilderCache.release(sb).toCharArray();
        digits = new int[103];
        int i = 48;
        do {
            digits[i] = i - 48;
            i++;
        } while (i <= 57);
        int i2 = 97;
        do {
            digits[i2] = (i2 - 97) + 10;
            i2++;
        } while (i2 <= 102);
        int i3 = 65;
        do {
            digits[i3] = (i3 - 65) + 10;
            i3++;
        } while (i3 <= 70);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final int intValue() {
        int i;
        boolean z;
        int i2 = 0;
        if (this.np == -1) {
            this.np = 0;
        }
        int i3 = this.np;
        int i4 = this.sp + i3;
        if (charAt(i3) == '-') {
            i3++;
            i = Integer.MIN_VALUE;
            z = true;
        } else {
            i = -2147483647;
            z = false;
        }
        if (i3 < i4) {
            i2 = -(charAt(i3) - '0');
            i3++;
        }
        while (i3 < i4) {
            int i5 = i3 + 1;
            char cCharAt = charAt(i3);
            if (cCharAt != 'L' && cCharAt != 'S' && cCharAt != 'B') {
                int i6 = cCharAt - '0';
                if (i2 >= -214748364) {
                    int i7 = i2 * 10;
                    if (i7 >= i + i6) {
                        i2 = i7 - i6;
                        i3 = i5;
                    } else {
                        throw new NumberFormatException(numberString());
                    }
                } else {
                    throw new NumberFormatException(numberString());
                }
            } else {
                i3 = i5;
                break;
            }
        }
        if (z) {
            if (i3 > this.np + 1) {
                return i2;
            }
            throw new NumberFormatException(numberString());
        }
        return -i2;
    }

    public final void scanIdent() {
        this.np = this.bp - 1;
        this.hasSpecial = false;
        do {
            this.sp++;
            next();
        } while (Character.isLetterOrDigit(this.ch));
        String strStringVal = stringVal();
        if ("null".equalsIgnoreCase(strStringVal)) {
            this.token = 8;
            return;
        }
        if ("new".equals(strStringVal)) {
            this.token = 9;
            return;
        }
        if ("true".equals(strStringVal)) {
            this.token = 6;
            return;
        }
        if ("false".equals(strStringVal)) {
            this.token = 7;
            return;
        }
        if ("undefined".equals(strStringVal)) {
            this.token = 23;
            return;
        }
        if ("Set".equals(strStringVal)) {
            this.token = 21;
        } else if ("TreeSet".equals(strStringVal)) {
            this.token = 22;
        } else {
            this.token = 18;
        }
    }

    public final void scanTrue() {
        if (this.ch == 't') {
            next();
            if (this.ch == 'r') {
                next();
                if (this.ch == 'u') {
                    next();
                    if (this.ch == 'e') {
                        next();
                        char c = this.ch;
                        if (c != ' ' && c != ',' && c != '}' && c != ']' && c != '\n' && c != '\r' && c != '\t' && c != 26 && c != '\f' && c != '\b' && c != ':' && c != '/') {
                            throw new JSONException("scan true error");
                        }
                        this.token = 6;
                        return;
                    }
                    throw new JSONException("error parse true");
                }
                throw new JSONException("error parse true");
            }
            throw new JSONException("error parse true");
        }
        throw new JSONException("error parse true");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0070 -> B:15:0x003e). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Number integerValue() {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.integerValue():java.lang.Number");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0083  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0050 -> B:10:0x0026). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long longValue() {
        /*
            r12 = this;
            int r1 = r12.np
            r0 = -1
            r8 = 0
            if (r1 != r0) goto L8
            r12.np = r8
        L8:
            int r2 = r12.np
            int r7 = r12.sp
            int r7 = r7 + r2
            char r1 = r12.charAt(r2)
            r0 = 45
            if (r1 != r0) goto L55
            int r2 = r2 + 1
            r10 = -9223372036854775808
            r8 = 1
        L1a:
            if (r2 >= r7) goto L52
            int r9 = r2 + 1
            char r0 = r12.charAt(r2)
            int r0 = r0 + (-48)
            int r0 = -r0
            long r5 = (long) r0
        L26:
            r2 = r9
        L27:
            if (r2 >= r7) goto L70
            int r9 = r2 + 1
            char r1 = r12.charAt(r2)
            r0 = 76
            if (r1 == r0) goto L6f
            r0 = 83
            if (r1 == r0) goto L6f
            r0 = 66
            if (r1 == r0) goto L6f
            int r3 = r1 + (-48)
            r1 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 < 0) goto L65
            r0 = 10
            long r5 = r5 * r0
            long r3 = (long) r3
            long r1 = r10 + r3
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 < 0) goto L5b
            long r5 = r5 - r3
            goto L26
        L52:
            r5 = 0
            goto L27
        L55:
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L1a
        L5b:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r0 = r12.numberString()
            r1.<init>(r0)
            throw r1
        L65:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r0 = r12.numberString()
            r1.<init>(r0)
            throw r1
        L6f:
            r2 = r9
        L70:
            if (r8 == 0) goto L83
            int r0 = r12.np
            int r0 = r0 + 1
            if (r2 <= r0) goto L79
            return r5
        L79:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r0 = r12.numberString()
            r1.<init>(r0)
            throw r1
        L83:
            long r0 = -r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.longValue():long");
    }

    public final void scanFalse() {
        if (this.ch == 'f') {
            next();
            if (this.ch == 'a') {
                next();
                if (this.ch == 'l') {
                    next();
                    if (this.ch == 's') {
                        next();
                        if (this.ch == 'e') {
                            next();
                            char c = this.ch;
                            if (c != ' ' && c != ',' && c != '}' && c != ']' && c != '\n' && c != '\r' && c != '\t' && c != 26 && c != '\f' && c != '\b' && c != ':' && c != '/') {
                                throw new JSONException("scan false error");
                            }
                            this.token = 7;
                            return;
                        }
                        throw new JSONException("error parse false");
                    }
                    throw new JSONException("error parse false");
                }
                throw new JSONException("error parse false");
            }
            throw new JSONException("error parse false");
        }
        throw new JSONException("error parse false");
    }

    public final void scanHex() {
        char next;
        if (this.ch == 'x') {
            next();
            if (this.ch == '\'') {
                this.np = this.bp;
                next();
                if (this.ch == '\'') {
                    next();
                    this.token = 26;
                    return;
                }
                while (true) {
                    next = next();
                    if (next < '0') {
                        break;
                    }
                    if (next > '9') {
                        if (next < 'A') {
                            break;
                        } else if (next > 'F') {
                            break;
                        }
                    }
                    this.sp++;
                }
                if (next == '\'') {
                    this.sp++;
                    next();
                    this.token = 26;
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("illegal state. ");
                sb.append(next);
                throw new JSONException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("illegal state. ");
            sb2.append(this.ch);
            throw new JSONException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("illegal state. ");
        sb3.append(this.ch);
        throw new JSONException(StringBuilderCache.release(sb3));
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void scanNumber() {
        boolean z;
        this.np = this.bp;
        if (this.ch == '-') {
            this.sp++;
            next();
        }
        while (true) {
            char c = this.ch;
            if (c >= '0') {
                if (c > '9') {
                    break;
                }
                this.sp++;
                next();
            } else if (c == '.') {
                this.sp++;
                next();
                while (true) {
                    char c2 = this.ch;
                    if (c2 < '0' || c2 > '9') {
                        break;
                    }
                    this.sp++;
                    next();
                }
                z = true;
            }
        }
        z = false;
        char c3 = this.ch;
        if (c3 == 'L' || c3 == 'S' || c3 == 'B') {
            this.sp++;
            next();
        } else {
            if (c3 == 'F' || c3 == 'D') {
                this.sp++;
                next();
            } else if (c3 == 'e' || c3 == 'E') {
                this.sp++;
                next();
                char c4 = this.ch;
                if (c4 == '+' || c4 == '-') {
                    this.sp++;
                    next();
                }
                while (true) {
                    char c5 = this.ch;
                    if (c5 < '0') {
                        break;
                    }
                    if (c5 <= '9') {
                        this.sp++;
                        next();
                    } else if (c5 == 'D' || c5 == 'F') {
                        this.sp++;
                        next();
                    }
                }
            }
            this.token = 3;
        }
        if (!z) {
            this.token = 2;
            return;
        }
        this.token = 3;
    }

    private void scanStringSingleQuote() {
        char next;
        char next2;
        boolean z;
        this.np = this.bp;
        this.hasSpecial = false;
        while (true) {
            char next3 = next();
            if (next3 == '\'') {
                this.token = 4;
                next();
                return;
            }
            if (next3 == 26) {
                if (!isEOF()) {
                    putChar((char) 26);
                } else {
                    throw new JSONException("unclosed single-quote string");
                }
            } else {
                boolean z2 = true;
                if (next3 == '\\') {
                    if (!this.hasSpecial) {
                        this.hasSpecial = true;
                        int i = this.sp;
                        char[] cArr = this.sbuf;
                        if (i > cArr.length) {
                            char[] cArr2 = new char[i * 2];
                            System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                            this.sbuf = cArr2;
                        }
                        copyTo(this.np + 1, this.sp, this.sbuf);
                    }
                    char next4 = next();
                    if (next4 != '\"') {
                        if (next4 != '\'') {
                            if (next4 != 'F') {
                                if (next4 != '\\') {
                                    if (next4 != 'b') {
                                        if (next4 != 'f') {
                                            if (next4 != 'n') {
                                                if (next4 != 'r') {
                                                    if (next4 != 'x') {
                                                        switch (next4) {
                                                            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                                                                putChar('/');
                                                                break;
                                                            case '0':
                                                                putChar((char) 0);
                                                                break;
                                                            case '1':
                                                                putChar((char) 1);
                                                                break;
                                                            case '2':
                                                                putChar((char) 2);
                                                                break;
                                                            case '3':
                                                                putChar((char) 3);
                                                                break;
                                                            case '4':
                                                                putChar((char) 4);
                                                                break;
                                                            case '5':
                                                                putChar((char) 5);
                                                                break;
                                                            case '6':
                                                                putChar((char) 6);
                                                                break;
                                                            case '7':
                                                                putChar((char) 7);
                                                                break;
                                                            default:
                                                                switch (next4) {
                                                                    case 't':
                                                                        putChar('\t');
                                                                        break;
                                                                    case 'u':
                                                                        putChar((char) Integer.parseInt(new String(new char[]{next(), next(), next(), next()}), 16));
                                                                        break;
                                                                    case 'v':
                                                                        putChar((char) 11);
                                                                        break;
                                                                    default:
                                                                        this.ch = next4;
                                                                        throw new JSONException("unclosed single-quote string");
                                                                }
                                                        }
                                                    } else {
                                                        next = next();
                                                        next2 = next();
                                                        if (next < '0' || (next > '9' && (next < 'a' ? next < 'A' || next > 'F' : next > 'f'))) {
                                                            z = false;
                                                        } else {
                                                            z = true;
                                                        }
                                                        if (next2 < '0' || (next2 > '9' && (next2 < 'a' ? next2 < 'A' || next2 > 'F' : next2 > 'f'))) {
                                                            z2 = false;
                                                        }
                                                        if (z && z2) {
                                                            int[] iArr = digits;
                                                            putChar((char) ((iArr[next] * 16) + iArr[next2]));
                                                        }
                                                    }
                                                } else {
                                                    putChar('\r');
                                                }
                                            } else {
                                                putChar('\n');
                                            }
                                        }
                                    } else {
                                        putChar('\b');
                                    }
                                } else {
                                    putChar('\\');
                                }
                            }
                            putChar('\f');
                        } else {
                            putChar('\'');
                        }
                    } else {
                        putChar('\"');
                    }
                } else if (!this.hasSpecial) {
                    this.sp++;
                } else {
                    int i2 = this.sp;
                    char[] cArr3 = this.sbuf;
                    if (i2 == cArr3.length) {
                        putChar(next3);
                    } else {
                        this.sp = i2 + 1;
                        cArr3[i2] = next3;
                    }
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalid escape character \\x");
        sb.append(next);
        sb.append(next2);
        throw new JSONException(StringBuilderCache.release(sb));
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void nextToken() {
        this.sp = 0;
        while (true) {
            this.pos = this.bp;
            char c = this.ch;
            if (c == '/') {
                skipComment();
            } else {
                if (c == '\"') {
                    scanString();
                    return;
                }
                if (c == ',') {
                    next();
                    this.token = 16;
                    return;
                }
                if (c >= '0') {
                    if (c <= '9') {
                        scanNumber();
                        return;
                    }
                } else if (c == '-') {
                    scanNumber();
                    return;
                }
                switch (c) {
                    case '\b':
                    case '\t':
                    case '\n':
                    case '\f':
                    case '\r':
                    case ' ':
                        next();
                        break;
                    case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                        if (isEnabled(Feature.AllowSingleQuotes)) {
                            scanStringSingleQuote();
                            return;
                        }
                        throw new JSONException("Feature.AllowSingleQuotes is false");
                    case '(':
                        next();
                        this.token = 10;
                        return;
                    case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                        next();
                        this.token = 11;
                        return;
                    case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                        next();
                        scanNumber();
                        return;
                    case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                        next();
                        this.token = 25;
                        return;
                    case ':':
                        next();
                        this.token = 17;
                        return;
                    case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                        next();
                        this.token = 24;
                        return;
                    case 'N':
                    case 'S':
                    case 'T':
                    case 'u':
                        scanIdent();
                        return;
                    case '[':
                        next();
                        this.token = 14;
                        return;
                    case ']':
                        next();
                        this.token = 15;
                        return;
                    case 'f':
                        scanFalse();
                        return;
                    case 'n':
                        scanNullOrNew();
                        return;
                    case 't':
                        scanTrue();
                        return;
                    case 'x':
                        scanHex();
                        return;
                    case '{':
                        next();
                        this.token = 12;
                        return;
                    case '}':
                        next();
                        this.token = 13;
                        return;
                    default:
                        if (isEOF()) {
                            if (this.token != 20) {
                                this.token = 20;
                                int i = this.bp;
                                this.pos = i;
                                this.eofPos = i;
                                return;
                            }
                            throw new JSONException("EOF error");
                        }
                        char c2 = this.ch;
                        if (c2 > 31 && c2 != 127) {
                            lexError("illegal.char", String.valueOf((int) c2));
                            next();
                            return;
                        } else {
                            next();
                            break;
                        }
                        break;
                }
            }
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void scanString() {
        char next;
        char next2;
        boolean z;
        this.np = this.bp;
        this.hasSpecial = false;
        while (true) {
            char next3 = next();
            if (next3 == '\"') {
                this.token = 4;
                this.ch = next();
                return;
            }
            if (next3 == 26) {
                if (!isEOF()) {
                    putChar((char) 26);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unclosed string : ");
                    sb.append(next3);
                    throw new JSONException(StringBuilderCache.release(sb));
                }
            } else {
                boolean z2 = true;
                if (next3 == '\\') {
                    if (!this.hasSpecial) {
                        this.hasSpecial = true;
                        int i = this.sp;
                        char[] cArr = this.sbuf;
                        if (i >= cArr.length) {
                            int length = cArr.length * 2;
                            if (i <= length) {
                                i = length;
                            }
                            char[] cArr2 = new char[i];
                            System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                            this.sbuf = cArr2;
                        }
                        copyTo(this.np + 1, this.sp, this.sbuf);
                    }
                    char next4 = next();
                    if (next4 != '\"') {
                        if (next4 != '\'') {
                            if (next4 != 'F') {
                                if (next4 != '\\') {
                                    if (next4 != 'b') {
                                        if (next4 != 'f') {
                                            if (next4 != 'n') {
                                                if (next4 != 'r') {
                                                    if (next4 != 'x') {
                                                        switch (next4) {
                                                            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                                                                putChar('/');
                                                                break;
                                                            case '0':
                                                                putChar((char) 0);
                                                                break;
                                                            case '1':
                                                                putChar((char) 1);
                                                                break;
                                                            case '2':
                                                                putChar((char) 2);
                                                                break;
                                                            case '3':
                                                                putChar((char) 3);
                                                                break;
                                                            case '4':
                                                                putChar((char) 4);
                                                                break;
                                                            case '5':
                                                                putChar((char) 5);
                                                                break;
                                                            case '6':
                                                                putChar((char) 6);
                                                                break;
                                                            case '7':
                                                                putChar((char) 7);
                                                                break;
                                                            default:
                                                                switch (next4) {
                                                                    case 't':
                                                                        putChar('\t');
                                                                        break;
                                                                    case 'u':
                                                                        putChar((char) Integer.parseInt(new String(new char[]{next(), next(), next(), next()}), 16));
                                                                        break;
                                                                    case 'v':
                                                                        putChar((char) 11);
                                                                        break;
                                                                    default:
                                                                        this.ch = next4;
                                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                                        sb2.append("unclosed string : ");
                                                                        sb2.append(next4);
                                                                        throw new JSONException(StringBuilderCache.release(sb2));
                                                                }
                                                        }
                                                    } else {
                                                        next = next();
                                                        next2 = next();
                                                        if (next < '0' || (next > '9' && (next < 'a' ? next < 'A' || next > 'F' : next > 'f'))) {
                                                            z = false;
                                                        } else {
                                                            z = true;
                                                        }
                                                        if (next2 < '0' || (next2 > '9' && (next2 < 'a' ? next2 < 'A' || next2 > 'F' : next2 > 'f'))) {
                                                            z2 = false;
                                                        }
                                                        if (z && z2) {
                                                            int[] iArr = digits;
                                                            putChar((char) ((iArr[next] * 16) + iArr[next2]));
                                                        }
                                                    }
                                                } else {
                                                    putChar('\r');
                                                }
                                            } else {
                                                putChar('\n');
                                            }
                                        }
                                    } else {
                                        putChar('\b');
                                    }
                                } else {
                                    putChar('\\');
                                }
                            }
                            putChar('\f');
                        } else {
                            putChar('\'');
                        }
                    } else {
                        putChar('\"');
                    }
                } else if (!this.hasSpecial) {
                    this.sp++;
                } else {
                    int i2 = this.sp;
                    char[] cArr3 = this.sbuf;
                    if (i2 == cArr3.length) {
                        putChar(next3);
                    } else {
                        this.sp = i2 + 1;
                        cArr3[i2] = next3;
                    }
                }
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("invalid escape character \\x");
        sb3.append(next);
        sb3.append(next2);
        throw new JSONException(StringBuilderCache.release(sb3));
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public void setLocale(Locale locale) {
        this.locale = locale;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public void setTimeZone(TimeZone timeZone) {
        this.timeZone = timeZone;
    }

    public void setToken(int i) {
        this.token = i;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final boolean isEnabled(Feature feature) {
        return isEnabled(feature.mask);
    }

    public int matchField(long j) {
        throw new UnsupportedOperationException();
    }

    public boolean matchField2(char[] cArr) {
        throw new UnsupportedOperationException();
    }

    public boolean seekArrayToItem(int i) {
        throw new UnsupportedOperationException();
    }

    public int seekObjectToFieldDeepScan(long j) {
        throw new UnsupportedOperationException();
    }

    public void skipObject(boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void nextTokenWithColon(int i) {
        nextTokenWithChar(':');
    }

    public int seekObjectToField(long[] jArr) {
        throw new UnsupportedOperationException();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final boolean isEnabled(int i) {
        if ((i & this.features) != 0) {
            return true;
        }
        return false;
    }

    public final void putChar(char c) {
        int i = this.sp;
        char[] cArr = this.sbuf;
        if (i == cArr.length) {
            char[] cArr2 = new char[cArr.length * 2];
            System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
            this.sbuf = cArr2;
        }
        char[] cArr3 = this.sbuf;
        int i2 = this.sp;
        this.sp = i2 + 1;
        cArr3[i2] = c;
    }

    public JSONLexerBase(int i) {
        this.features = i;
        if ((i & Feature.InitStringFieldAsEmpty.mask) != 0) {
            this.stringDefaultValue = "";
        }
        char[] cArr = SBUF_LOCAL.get();
        this.sbuf = cArr;
        if (cArr == null) {
            this.sbuf = new char[512];
        }
    }

    public Collection<String> newCollectionByType(Class<?> cls) {
        if (cls.isAssignableFrom(HashSet.class)) {
            return new HashSet();
        }
        if (cls.isAssignableFrom(ArrayList.class)) {
            return new ArrayList();
        }
        try {
            return (Collection) cls.newInstance();
        } catch (Exception e) {
            throw new JSONException(e.getMessage(), e);
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final Number decimalValue(boolean z) {
        char cCharAt = charAt((this.np + this.sp) - 1);
        try {
            if (cCharAt == 'F') {
                return Float.valueOf(Float.parseFloat(numberString()));
            }
            if (cCharAt == 'D') {
                return Double.valueOf(Double.parseDouble(numberString()));
            }
            if (z) {
                return decimalValue();
            }
            return Double.valueOf(doubleValue());
        } catch (NumberFormatException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(e.getMessage());
            sb.append(", ");
            sb.append(info());
            throw new JSONException(StringBuilderCache.release(sb));
        }
    }

    public final boolean matchField(char[] cArr) {
        while (!charArrayCompare(cArr)) {
            if (isWhitespace(this.ch)) {
                next();
            } else {
                return false;
            }
        }
        int length = this.bp + cArr.length;
        this.bp = length;
        char cCharAt = charAt(length);
        this.ch = cCharAt;
        if (cCharAt == '{') {
            next();
            this.token = 12;
            return true;
        }
        if (cCharAt == '[') {
            next();
            this.token = 14;
            return true;
        }
        if (cCharAt == 'S' && charAt(this.bp + 1) == 'e' && charAt(this.bp + 2) == 't' && charAt(this.bp + 3) == '[') {
            int i = this.bp + 3;
            this.bp = i;
            this.ch = charAt(i);
            this.token = 21;
            return true;
        }
        nextToken();
        return true;
    }

    public final void nextTokenWithChar(char c) {
        this.sp = 0;
        while (true) {
            char c2 = this.ch;
            if (c2 == c) {
                next();
                nextToken();
                return;
            }
            if (c2 != ' ' && c2 != '\n' && c2 != '\r' && c2 != '\t' && c2 != '\f' && c2 != '\b') {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("not match ");
                sb.append(c);
                sb.append(" - ");
                sb.append(this.ch);
                sb.append(", info : ");
                sb.append(info());
                throw new JSONException(StringBuilderCache.release(sb));
            }
            next();
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final String scanSymbol(SymbolTable symbolTable) {
        skipWhitespace();
        char c = this.ch;
        if (c == '\"') {
            return scanSymbol(symbolTable, '\"');
        }
        if (c == '\'') {
            if (isEnabled(Feature.AllowSingleQuotes)) {
                return scanSymbol(symbolTable, '\'');
            }
            throw new JSONException("syntax error");
        }
        if (c == '}') {
            next();
            this.token = 13;
            return null;
        }
        if (c == ',') {
            next();
            this.token = 16;
            return null;
        }
        if (c == 26) {
            this.token = 20;
            return null;
        }
        if (isEnabled(Feature.AllowUnQuotedFieldNames)) {
            return scanSymbolUnQuoted(symbolTable);
        }
        throw new JSONException("syntax error");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean scanBoolean(char r8) {
        /*
            r7 = this;
            r3 = 0
            r7.matchStat = r3
            int r0 = r7.bp
            char r4 = r7.charAt(r0)
            r0 = 116(0x74, float:1.63E-43)
            r2 = 3
            r6 = 5
            r5 = 101(0x65, float:1.42E-43)
            r1 = -1
            if (r4 != r0) goto L62
            int r0 = r7.bp
            int r0 = r0 + 1
            char r4 = r7.charAt(r0)
            r0 = 114(0x72, float:1.6E-43)
            if (r4 != r0) goto Lc5
            int r0 = r7.bp
            int r0 = r0 + 1
            int r0 = r0 + 1
            char r4 = r7.charAt(r0)
            r0 = 117(0x75, float:1.64E-43)
            if (r4 != r0) goto Lc5
            int r0 = r7.bp
            int r0 = r0 + 1
            int r0 = r0 + 2
            char r0 = r7.charAt(r0)
            if (r0 != r5) goto Lc5
            int r0 = r7.bp
            int r0 = r0 + 4
            char r4 = r7.charAt(r0)
        L40:
            r3 = 1
        L41:
            if (r4 != r8) goto L51
            int r0 = r7.bp
            int r0 = r0 + r6
            r7.bp = r0
            char r0 = r7.charAt(r0)
            r7.ch = r0
            r7.matchStat = r2
            return r3
        L51:
            boolean r0 = isWhitespace(r4)
            if (r0 == 0) goto Lc2
            int r4 = r7.bp
            int r0 = r6 + 1
            int r4 = r4 + r6
            char r4 = r7.charAt(r4)
            r6 = r0
            goto L41
        L62:
            r0 = 102(0x66, float:1.43E-43)
            if (r4 != r0) goto La4
            int r0 = r7.bp
            int r0 = r0 + 1
            char r4 = r7.charAt(r0)
            r0 = 97
            if (r4 != r0) goto Lc8
            int r0 = r7.bp
            int r0 = r0 + 1
            int r0 = r0 + 1
            char r4 = r7.charAt(r0)
            r0 = 108(0x6c, float:1.51E-43)
            if (r4 != r0) goto Lc8
            int r0 = r7.bp
            int r0 = r0 + 1
            int r0 = r0 + 2
            char r4 = r7.charAt(r0)
            r0 = 115(0x73, float:1.61E-43)
            if (r4 != r0) goto Lc8
            int r0 = r7.bp
            int r0 = r0 + 1
            int r0 = r0 + 3
            char r0 = r7.charAt(r0)
            if (r0 != r5) goto Lc8
            int r0 = r7.bp
            int r0 = r0 + 5
            char r4 = r7.charAt(r0)
            r6 = 6
            goto L41
        La4:
            r0 = 49
            if (r4 != r0) goto Lb2
            int r0 = r7.bp
            int r0 = r0 + 1
            char r4 = r7.charAt(r0)
            r6 = 2
            goto L40
        Lb2:
            r0 = 48
            if (r4 != r0) goto Lc0
            int r0 = r7.bp
            int r0 = r0 + 1
            char r4 = r7.charAt(r0)
            r6 = 2
            goto L41
        Lc0:
            r6 = 1
            goto L41
        Lc2:
            r7.matchStat = r1
            return r3
        Lc5:
            r7.matchStat = r1
            return r3
        Lc8:
            r7.matchStat = r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanBoolean(char):boolean");
    }

    public long scanEnumSymbol(char[] cArr) {
        int i;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = cArr.length;
        int i2 = length + 1;
        if (charAt(this.bp + length) != '\"') {
            this.matchStat = -1;
            return 0L;
        }
        long j = -3750763034362895579L;
        while (true) {
            int i3 = i2 + 1;
            char cCharAt = charAt(this.bp + i2);
            if (cCharAt == '\"') {
                int i4 = i3 + 1;
                char cCharAt2 = charAt(this.bp + i3);
                if (cCharAt2 == ',') {
                    int i5 = this.bp + i4;
                    this.bp = i5;
                    this.ch = charAt(i5);
                    this.matchStat = 3;
                    return j;
                }
                if (cCharAt2 == '}') {
                    int i6 = i4 + 1;
                    char cCharAt3 = charAt(this.bp + i4);
                    if (cCharAt3 == ',') {
                        this.token = 16;
                        int i7 = this.bp + i6;
                        this.bp = i7;
                        this.ch = charAt(i7);
                    } else if (cCharAt3 == ']') {
                        this.token = 15;
                        int i8 = this.bp + i6;
                        this.bp = i8;
                        this.ch = charAt(i8);
                    } else if (cCharAt3 == '}') {
                        this.token = 13;
                        int i9 = this.bp + i6;
                        this.bp = i9;
                        this.ch = charAt(i9);
                    } else if (cCharAt3 == 26) {
                        this.token = 20;
                        this.bp += i6 - 1;
                        this.ch = (char) 26;
                    } else {
                        this.matchStat = -1;
                        return 0L;
                    }
                    this.matchStat = 4;
                    return j;
                }
                this.matchStat = -1;
                return 0L;
            }
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                i = cCharAt + ' ';
            } else {
                i = cCharAt;
            }
            j = (j ^ i) * 1099511628211L;
            if (cCharAt == '\\') {
                this.matchStat = -1;
                return 0L;
            }
            i2 = i3;
        }
    }

    public int scanFieldInt(char[] cArr) {
        boolean z;
        int i;
        char cCharAt;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return 0;
        }
        int length = cArr.length;
        int i2 = length + 1;
        char cCharAt2 = charAt(this.bp + length);
        if (cCharAt2 == '-') {
            z = true;
            cCharAt2 = charAt(this.bp + i2);
            i2++;
        } else {
            z = false;
        }
        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
            int i3 = cCharAt2 - '0';
            while (true) {
                i = i2 + 1;
                cCharAt = charAt(this.bp + i2);
                if (cCharAt >= '0') {
                    if (cCharAt > '9') {
                        break;
                    }
                    i3 = (i3 * 10) + (cCharAt - '0');
                    i2 = i;
                } else if (cCharAt == '.') {
                    this.matchStat = -1;
                    return 0;
                }
            }
            if (i3 < 0 ? i3 != Integer.MIN_VALUE || i != 17 || !z : i > cArr.length + 14) {
                this.matchStat = -1;
                return 0;
            }
            if (cCharAt == ',') {
                int i4 = this.bp + i;
                this.bp = i4;
                this.ch = charAt(i4);
                this.matchStat = 3;
                this.token = 16;
                if (z) {
                    return -i3;
                }
                return i3;
            }
            if (cCharAt == '}') {
                int i5 = i + 1;
                char cCharAt3 = charAt(this.bp + i);
                if (cCharAt3 == ',') {
                    this.token = 16;
                    int i6 = this.bp + i5;
                    this.bp = i6;
                    this.ch = charAt(i6);
                } else if (cCharAt3 == ']') {
                    this.token = 15;
                    int i7 = this.bp + i5;
                    this.bp = i7;
                    this.ch = charAt(i7);
                } else if (cCharAt3 == '}') {
                    this.token = 13;
                    int i8 = this.bp + i5;
                    this.bp = i8;
                    this.ch = charAt(i8);
                } else if (cCharAt3 == 26) {
                    this.token = 20;
                    this.bp += i5 - 1;
                    this.ch = (char) 26;
                } else {
                    this.matchStat = -1;
                    return 0;
                }
                this.matchStat = 4;
                if (z) {
                    return -i3;
                }
                return i3;
            }
            this.matchStat = -1;
            return 0;
        }
        this.matchStat = -1;
        return 0;
    }

    public long scanFieldLong(char[] cArr) {
        boolean z;
        int i;
        char cCharAt;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = cArr.length;
        int i2 = length + 1;
        char cCharAt2 = charAt(this.bp + length);
        if (cCharAt2 == '-') {
            cCharAt2 = charAt(this.bp + i2);
            i2++;
            z = true;
        } else {
            z = false;
        }
        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
            long j = cCharAt2 - '0';
            while (true) {
                i = i2 + 1;
                cCharAt = charAt(this.bp + i2);
                if (cCharAt >= '0') {
                    if (cCharAt > '9') {
                        break;
                    }
                    j = (j * 10) + (cCharAt - '0');
                    i2 = i;
                } else if (cCharAt == '.') {
                    this.matchStat = -1;
                    return 0L;
                }
            }
            if (i - cArr.length < 21 && (j >= 0 || (j == Long.MIN_VALUE && z))) {
                if (cCharAt == ',') {
                    int i3 = this.bp + i;
                    this.bp = i3;
                    this.ch = charAt(i3);
                    this.matchStat = 3;
                    this.token = 16;
                    if (z) {
                        return -j;
                    }
                    return j;
                }
                if (cCharAt == '}') {
                    int i4 = i + 1;
                    char cCharAt3 = charAt(this.bp + i);
                    if (cCharAt3 == ',') {
                        this.token = 16;
                        int i5 = this.bp + i4;
                        this.bp = i5;
                        this.ch = charAt(i5);
                    } else if (cCharAt3 == ']') {
                        this.token = 15;
                        int i6 = this.bp + i4;
                        this.bp = i6;
                        this.ch = charAt(i6);
                    } else if (cCharAt3 == '}') {
                        this.token = 13;
                        int i7 = this.bp + i4;
                        this.bp = i7;
                        this.ch = charAt(i7);
                    } else if (cCharAt3 == 26) {
                        this.token = 20;
                        this.bp += i4 - 1;
                        this.ch = (char) 26;
                    } else {
                        this.matchStat = -1;
                        return 0L;
                    }
                    this.matchStat = 4;
                    if (z) {
                        return -j;
                    }
                    return j;
                }
                this.matchStat = -1;
                return 0L;
            }
            this.matchStat = -1;
            return 0L;
        }
        this.matchStat = -1;
        return 0L;
    }

    public long scanFieldSymbol(char[] cArr) {
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = cArr.length;
        int i = length + 1;
        if (charAt(this.bp + length) != '\"') {
            this.matchStat = -1;
            return 0L;
        }
        long j = -3750763034362895579L;
        while (true) {
            int i2 = i + 1;
            char cCharAt = charAt(this.bp + i);
            if (cCharAt == '\"') {
                int i3 = i2 + 1;
                char cCharAt2 = charAt(this.bp + i2);
                if (cCharAt2 == ',') {
                    int i4 = this.bp + i3;
                    this.bp = i4;
                    this.ch = charAt(i4);
                    this.matchStat = 3;
                    return j;
                }
                if (cCharAt2 == '}') {
                    int i5 = i3 + 1;
                    char cCharAt3 = charAt(this.bp + i3);
                    if (cCharAt3 == ',') {
                        this.token = 16;
                        int i6 = this.bp + i5;
                        this.bp = i6;
                        this.ch = charAt(i6);
                    } else if (cCharAt3 == ']') {
                        this.token = 15;
                        int i7 = this.bp + i5;
                        this.bp = i7;
                        this.ch = charAt(i7);
                    } else if (cCharAt3 == '}') {
                        this.token = 13;
                        int i8 = this.bp + i5;
                        this.bp = i8;
                        this.ch = charAt(i8);
                    } else if (cCharAt3 == 26) {
                        this.token = 20;
                        this.bp += i5 - 1;
                        this.ch = (char) 26;
                    } else {
                        this.matchStat = -1;
                        return 0L;
                    }
                    this.matchStat = 4;
                    return j;
                }
                this.matchStat = -1;
                return 0L;
            }
            j = (j ^ cCharAt) * 1099511628211L;
            if (cCharAt == '\\') {
                this.matchStat = -1;
                return 0L;
            }
            i = i2;
        }
    }

    public final void scanNullOrNew(boolean z) {
        if (this.ch == 'n') {
            next();
            char c = this.ch;
            if (c == 'u') {
                next();
                if (this.ch == 'l') {
                    next();
                    if (this.ch == 'l') {
                        next();
                        char c2 = this.ch;
                        if (c2 != ' ' && c2 != ',' && c2 != '}' && c2 != ']' && c2 != '\n' && c2 != '\r' && c2 != '\t' && c2 != 26 && (c2 != ':' ? !(c2 == '\f' || c2 == '\b') : !z)) {
                            throw new JSONException("scan null error");
                        }
                        this.token = 8;
                        return;
                    }
                    throw new JSONException("error parse null");
                }
                throw new JSONException("error parse null");
            }
            if (c == 'e') {
                next();
                if (this.ch == 'w') {
                    next();
                    char c3 = this.ch;
                    if (c3 != ' ' && c3 != ',' && c3 != '}' && c3 != ']' && c3 != '\n' && c3 != '\r' && c3 != '\t' && c3 != 26 && c3 != '\f' && c3 != '\b') {
                        throw new JSONException("scan new error");
                    }
                    this.token = 9;
                    return;
                }
                throw new JSONException("error parse new");
            }
            throw new JSONException("error parse new");
        }
        throw new JSONException("error parse null or new");
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public String scanString(char c) {
        this.matchStat = 0;
        char cCharAt = charAt(this.bp);
        if (cCharAt == 'n') {
            if (charAt(this.bp + 1) == 'u' && charAt(this.bp + 1 + 1) == 'l' && charAt(this.bp + 1 + 2) == 'l') {
                if (charAt(this.bp + 4) == c) {
                    int i = this.bp + 5;
                    this.bp = i;
                    this.ch = charAt(i);
                    this.matchStat = 3;
                    return null;
                }
                this.matchStat = -1;
                return null;
            }
            this.matchStat = -1;
            return null;
        }
        int i2 = 1;
        while (cCharAt != '\"') {
            if (isWhitespace(cCharAt)) {
                cCharAt = charAt(this.bp + i2);
                i2++;
            } else {
                this.matchStat = -1;
                return stringDefaultValue();
            }
        }
        int i3 = this.bp + i2;
        int iIndexOf = indexOf('\"', i3);
        if (iIndexOf != -1) {
            String strSubString = subString(this.bp + i2, iIndexOf - i3);
            if (strSubString.indexOf(92) != -1) {
                while (true) {
                    int i4 = 0;
                    for (int i5 = iIndexOf - 1; i5 >= 0 && charAt(i5) == '\\'; i5--) {
                        i4++;
                    }
                    if (i4 % 2 == 0) {
                        break;
                    }
                    iIndexOf = indexOf('\"', iIndexOf + 1);
                }
                int i6 = iIndexOf - i3;
                strSubString = readString(sub_chars(this.bp + 1, i6), i6);
            }
            int i7 = i2 + (iIndexOf - i3) + 1;
            int i8 = i7 + 1;
            char cCharAt2 = charAt(this.bp + i7);
            while (cCharAt2 != c) {
                if (isWhitespace(cCharAt2)) {
                    cCharAt2 = charAt(this.bp + i8);
                    i8++;
                } else {
                    this.matchStat = -1;
                    return strSubString;
                }
            }
            int i9 = this.bp + i8;
            this.bp = i9;
            this.ch = charAt(i9);
            this.matchStat = 3;
            this.token = 16;
            return strSubString;
        }
        throw new JSONException("unclosed str");
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final String scanSymbolUnQuoted(SymbolTable symbolTable) {
        if (this.token == 1 && this.pos == 0 && this.bp == 1) {
            this.bp = 0;
        }
        boolean[] zArr = IOUtils.firstIdentifierFlags;
        int i = this.ch;
        if (i < zArr.length && !zArr[i]) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("illegal identifier : ");
            sb.append(this.ch);
            sb.append(info());
            throw new JSONException(StringBuilderCache.release(sb));
        }
        boolean[] zArr2 = IOUtils.identifierFlags;
        this.np = this.bp;
        this.sp = 1;
        while (true) {
            char next = next();
            if (next < zArr2.length && !zArr2[next]) {
                break;
            }
            i = (i * 31) + next;
            this.sp++;
        }
        this.ch = charAt(this.bp);
        this.token = 18;
        if (this.sp == 4 && i == 3392903 && charAt(this.np) == 'n' && charAt(this.np + 1) == 'u' && charAt(this.np + 2) == 'l' && charAt(this.np + 3) == 'l') {
            return null;
        }
        if (symbolTable == null) {
            return subString(this.np, this.sp);
        }
        return addSymbol(this.np, this.sp, i, symbolTable);
    }

    public final int scanType(String str) {
        this.matchStat = 0;
        char[] cArr = typeFieldName;
        if (!charArrayCompare(cArr)) {
            return -2;
        }
        int length = this.bp + cArr.length;
        int length2 = str.length();
        for (int i = 0; i < length2; i++) {
            if (str.charAt(i) != charAt(length + i)) {
                return -1;
            }
        }
        int i2 = length + length2;
        if (charAt(i2) != '\"') {
            return -1;
        }
        int i3 = i2 + 1;
        char cCharAt = charAt(i3);
        this.ch = cCharAt;
        if (cCharAt == ',') {
            int i4 = i3 + 1;
            this.ch = charAt(i4);
            this.bp = i4;
            this.token = 16;
            return 3;
        }
        if (cCharAt == '}') {
            i3++;
            char cCharAt2 = charAt(i3);
            this.ch = cCharAt2;
            if (cCharAt2 == ',') {
                this.token = 16;
                i3++;
                this.ch = charAt(i3);
            } else if (cCharAt2 == ']') {
                this.token = 15;
                i3++;
                this.ch = charAt(i3);
            } else if (cCharAt2 == '}') {
                this.token = 13;
                i3++;
                this.ch = charAt(i3);
            } else {
                if (cCharAt2 != 26) {
                    return -1;
                }
                this.token = 20;
            }
            this.matchStat = 4;
        }
        this.bp = i3;
        return this.matchStat;
    }

    public Date scanDate(char c) {
        int i;
        long j;
        Date date;
        int i2;
        boolean z = false;
        this.matchStat = 0;
        char cCharAt = charAt(this.bp);
        if (cCharAt == '\"') {
            int iIndexOf = indexOf('\"', this.bp + 1);
            if (iIndexOf != -1) {
                int i3 = this.bp + 1;
                String strSubString = subString(i3, iIndexOf - i3);
                if (strSubString.indexOf(92) != -1) {
                    while (true) {
                        int i4 = 0;
                        for (int i5 = iIndexOf - 1; i5 >= 0 && charAt(i5) == '\\'; i5--) {
                            i4++;
                        }
                        if (i4 % 2 == 0) {
                            break;
                        }
                        iIndexOf = indexOf('\"', iIndexOf + 1);
                    }
                    int i6 = this.bp;
                    int i7 = iIndexOf - (i6 + 1);
                    strSubString = readString(sub_chars(i6 + 1, i7), i7);
                }
                int i8 = this.bp;
                int i9 = (iIndexOf - (i8 + 1)) + 1 + 1;
                i = i9 + 1;
                cCharAt = charAt(i8 + i9);
                JSONScanner jSONScanner = new JSONScanner(strSubString);
                try {
                    if (jSONScanner.scanISO8601DateIfMatch(false)) {
                        date = jSONScanner.getCalendar().getTime();
                    } else {
                        this.matchStat = -1;
                        return null;
                    }
                } finally {
                    jSONScanner.close();
                }
            } else {
                throw new JSONException("unclosed str");
            }
        } else {
            char c2 = '9';
            i = 2;
            if (cCharAt == '-' || (cCharAt >= '0' && cCharAt <= '9')) {
                if (cCharAt == '-') {
                    cCharAt = charAt(this.bp + 1);
                    z = true;
                } else {
                    i = 1;
                }
                if (cCharAt >= '0' && cCharAt <= '9') {
                    j = cCharAt - '0';
                    while (true) {
                        i2 = i + 1;
                        cCharAt = charAt(this.bp + i);
                        if (cCharAt < '0' || cCharAt > c2) {
                            break;
                        }
                        j = (j * 10) + (cCharAt - '0');
                        i = i2;
                        c2 = '9';
                    }
                    i = i2;
                } else {
                    j = 0;
                }
                if (j < 0) {
                    this.matchStat = -1;
                    return null;
                }
                if (z) {
                    j = -j;
                }
                date = new Date(j);
            } else if (cCharAt == 'n' && charAt(this.bp + 1) == 'u' && charAt(this.bp + 1 + 1) == 'l' && charAt(this.bp + 1 + 2) == 'l') {
                i = 5;
                this.matchStat = 5;
                cCharAt = charAt(this.bp + 4);
                date = null;
            } else {
                this.matchStat = -1;
                return null;
            }
        }
        if (cCharAt == ',') {
            int i10 = this.bp + i;
            this.bp = i10;
            this.ch = charAt(i10);
            this.matchStat = 3;
            this.token = 16;
            return date;
        }
        if (cCharAt == ']') {
            int i11 = i + 1;
            char cCharAt2 = charAt(this.bp + i);
            if (cCharAt2 == ',') {
                this.token = 16;
                int i12 = this.bp + i11;
                this.bp = i12;
                this.ch = charAt(i12);
            } else if (cCharAt2 == ']') {
                this.token = 15;
                int i13 = this.bp + i11;
                this.bp = i13;
                this.ch = charAt(i13);
            } else if (cCharAt2 == '}') {
                this.token = 13;
                int i14 = this.bp + i11;
                this.bp = i14;
                this.ch = charAt(i14);
            } else if (cCharAt2 == 26) {
                this.token = 20;
                this.bp += i11 - 1;
                this.ch = (char) 26;
            } else {
                this.matchStat = -1;
                return null;
            }
            this.matchStat = 4;
            return date;
        }
        this.matchStat = -1;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:97:0x0115, code lost:
    
        r11 = r1;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.math.BigDecimal scanDecimal(char r20) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanDecimal(char):java.math.BigDecimal");
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x00b0, code lost:
    
        r12 = r1;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public double scanDouble(char r20) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanDouble(char):double");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0070, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009e, code lost:
    
        if (r7 < 21) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.math.BigInteger scanFieldBigInteger(char[] r20) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanFieldBigInteger(char[]):java.math.BigInteger");
    }

    public boolean scanFieldBoolean(char[] cArr) {
        int i;
        boolean z;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return false;
        }
        int length = cArr.length;
        int i2 = length + 1;
        char cCharAt = charAt(this.bp + length);
        if (cCharAt == 't') {
            int i3 = i2 + 1;
            if (charAt(this.bp + i2) != 'r') {
                this.matchStat = -1;
                return false;
            }
            int i4 = i3 + 1;
            if (charAt(this.bp + i3) != 'u') {
                this.matchStat = -1;
                return false;
            }
            i = i4 + 1;
            if (charAt(this.bp + i4) != 'e') {
                this.matchStat = -1;
                return false;
            }
            z = true;
        } else if (cCharAt == 'f') {
            int i5 = i2 + 1;
            if (charAt(this.bp + i2) != 'a') {
                this.matchStat = -1;
                return false;
            }
            int i6 = i5 + 1;
            if (charAt(this.bp + i5) != 'l') {
                this.matchStat = -1;
                return false;
            }
            int i7 = i6 + 1;
            if (charAt(this.bp + i6) != 's') {
                this.matchStat = -1;
                return false;
            }
            i = i7 + 1;
            if (charAt(this.bp + i7) != 'e') {
                this.matchStat = -1;
                return false;
            }
            z = false;
        } else {
            this.matchStat = -1;
            return false;
        }
        int i8 = i + 1;
        char cCharAt2 = charAt(this.bp + i);
        if (cCharAt2 == ',') {
            int i9 = this.bp + i8;
            this.bp = i9;
            this.ch = charAt(i9);
            this.matchStat = 3;
            this.token = 16;
            return z;
        }
        if (cCharAt2 == '}') {
            int i10 = i8 + 1;
            char cCharAt3 = charAt(this.bp + i8);
            if (cCharAt3 == ',') {
                this.token = 16;
                int i11 = this.bp + i10;
                this.bp = i11;
                this.ch = charAt(i11);
            } else if (cCharAt3 == ']') {
                this.token = 15;
                int i12 = this.bp + i10;
                this.bp = i12;
                this.ch = charAt(i12);
            } else if (cCharAt3 == '}') {
                this.token = 13;
                int i13 = this.bp + i10;
                this.bp = i13;
                this.ch = charAt(i13);
            } else if (cCharAt3 == 26) {
                this.token = 20;
                this.bp += i10 - 1;
                this.ch = (char) 26;
            } else {
                this.matchStat = -1;
                return false;
            }
            this.matchStat = 4;
            return z;
        }
        this.matchStat = -1;
        return false;
    }

    public Date scanFieldDate(char[] cArr) {
        int i;
        long j;
        Date date;
        boolean z = false;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = cArr.length;
        int i2 = length + 1;
        char cCharAt = charAt(this.bp + length);
        if (cCharAt == '\"') {
            int iIndexOf = indexOf('\"', this.bp + cArr.length + 1);
            if (iIndexOf != -1) {
                int length2 = this.bp + cArr.length + 1;
                String strSubString = subString(length2, iIndexOf - length2);
                if (strSubString.indexOf(92) != -1) {
                    while (true) {
                        int i3 = 0;
                        for (int i4 = iIndexOf - 1; i4 >= 0 && charAt(i4) == '\\'; i4--) {
                            i3++;
                        }
                        if (i3 % 2 == 0) {
                            break;
                        }
                        iIndexOf = indexOf('\"', iIndexOf + 1);
                    }
                    int i5 = this.bp;
                    int length3 = iIndexOf - ((cArr.length + i5) + 1);
                    strSubString = readString(sub_chars(i5 + cArr.length + 1, length3), length3);
                }
                int i6 = this.bp;
                int length4 = i2 + (iIndexOf - ((cArr.length + i6) + 1)) + 1;
                i = length4 + 1;
                cCharAt = charAt(i6 + length4);
                JSONScanner jSONScanner = new JSONScanner(strSubString);
                try {
                    if (jSONScanner.scanISO8601DateIfMatch(false)) {
                        date = jSONScanner.getCalendar().getTime();
                    } else {
                        this.matchStat = -1;
                        return null;
                    }
                } finally {
                    jSONScanner.close();
                }
            } else {
                throw new JSONException("unclosed str");
            }
        } else if (cCharAt == '-' || (cCharAt >= '0' && cCharAt <= '9')) {
            if (cCharAt == '-') {
                cCharAt = charAt(this.bp + i2);
                i2++;
                z = true;
            }
            if (cCharAt >= '0' && cCharAt <= '9') {
                j = cCharAt - '0';
                while (true) {
                    i = i2 + 1;
                    cCharAt = charAt(this.bp + i2);
                    if (cCharAt < '0' || cCharAt > '9') {
                        break;
                    }
                    j = (j * 10) + (cCharAt - '0');
                    i2 = i;
                }
            } else {
                i = i2;
                j = 0;
            }
            if (j < 0) {
                this.matchStat = -1;
                return null;
            }
            if (z) {
                j = -j;
            }
            date = new Date(j);
        } else {
            this.matchStat = -1;
            return null;
        }
        if (cCharAt == ',') {
            int i7 = this.bp + i;
            this.bp = i7;
            this.ch = charAt(i7);
            this.matchStat = 3;
            return date;
        }
        if (cCharAt == '}') {
            int i8 = i + 1;
            char cCharAt2 = charAt(this.bp + i);
            if (cCharAt2 == ',') {
                this.token = 16;
                int i9 = this.bp + i8;
                this.bp = i9;
                this.ch = charAt(i9);
            } else if (cCharAt2 == ']') {
                this.token = 15;
                int i10 = this.bp + i8;
                this.bp = i10;
                this.ch = charAt(i10);
            } else if (cCharAt2 == '}') {
                this.token = 13;
                int i11 = this.bp + i8;
                this.bp = i11;
                this.ch = charAt(i11);
            } else if (cCharAt2 == 26) {
                this.token = 20;
                this.bp += i8 - 1;
                this.ch = (char) 26;
            } else {
                this.matchStat = -1;
                return null;
            }
            this.matchStat = 4;
            return date;
        }
        this.matchStat = -1;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x011d, code lost:
    
        r1 = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.math.BigDecimal scanFieldDecimal(char[] r18) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanFieldDecimal(char[]):java.math.BigDecimal");
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0149, code lost:
    
        r19.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x014b, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01a9, code lost:
    
        r19.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01ab, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float[] scanFieldFloatArray(char[] r20) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanFieldFloatArray(char[]):float[]");
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x011f, code lost:
    
        r9 = r16 + 1;
        r0 = charAt(r19.bp + r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x012a, code lost:
    
        if (r2 == r3.length) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x012c, code lost:
    
        r1 = new float[r2];
        r8 = 0;
        java.lang.System.arraycopy(r3, 0, r1, 0, r2);
        r3 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0134, code lost:
    
        if (r6 < r5.length) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0136, code lost:
    
        r5 = new float[(r5.length * 3) / 2][];
        java.lang.System.arraycopy(r3, r8, r5, r8, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0140, code lost:
    
        r8 = r6 + 1;
        r5[r6] = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0146, code lost:
    
        if (r0 != ',') goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0148, code lost:
    
        r2 = r9 + 1;
        r0 = charAt(r19.bp + r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0152, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0160, code lost:
    
        if (r0 != ']') goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0162, code lost:
    
        r2 = r9 + 1;
        r0 = charAt(r19.bp + r9);
        r6 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x018c, code lost:
    
        r2 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0195, code lost:
    
        r19.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0197, code lost:
    
        return r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0198, code lost:
    
        r19.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x019a, code lost:
    
        return r14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float[][] scanFieldFloatArray2(char[] r20) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanFieldFloatArray2(char[]):float[][]");
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0120, code lost:
    
        r18.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0122, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int[] scanFieldIntArray(char[] r19) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanFieldIntArray(char[]):int[]");
    }

    public String scanFieldString(char[] cArr) {
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return stringDefaultValue();
        }
        int length = cArr.length;
        int i = length + 1;
        if (charAt(this.bp + length) != '\"') {
            this.matchStat = -1;
            return stringDefaultValue();
        }
        int iIndexOf = indexOf('\"', this.bp + cArr.length + 1);
        if (iIndexOf != -1) {
            int length2 = this.bp + cArr.length + 1;
            String strSubString = subString(length2, iIndexOf - length2);
            if (strSubString.indexOf(92) != -1) {
                while (true) {
                    int i2 = 0;
                    for (int i3 = iIndexOf - 1; i3 >= 0 && charAt(i3) == '\\'; i3--) {
                        i2++;
                    }
                    if (i2 % 2 == 0) {
                        break;
                    }
                    iIndexOf = indexOf('\"', iIndexOf + 1);
                }
                int i4 = this.bp;
                int length3 = iIndexOf - ((cArr.length + i4) + 1);
                strSubString = readString(sub_chars(i4 + cArr.length + 1, length3), length3);
            }
            int i5 = this.bp;
            int length4 = i + (iIndexOf - ((cArr.length + i5) + 1)) + 1;
            int i6 = length4 + 1;
            char cCharAt = charAt(i5 + length4);
            if (cCharAt == ',') {
                int i7 = this.bp + i6;
                this.bp = i7;
                this.ch = charAt(i7);
                this.matchStat = 3;
                return strSubString;
            }
            if (cCharAt == '}') {
                int i8 = i6 + 1;
                char cCharAt2 = charAt(this.bp + i6);
                if (cCharAt2 == ',') {
                    this.token = 16;
                    int i9 = this.bp + i8;
                    this.bp = i9;
                    this.ch = charAt(i9);
                } else if (cCharAt2 == ']') {
                    this.token = 15;
                    int i10 = this.bp + i8;
                    this.bp = i10;
                    this.ch = charAt(i10);
                } else if (cCharAt2 == '}') {
                    this.token = 13;
                    int i11 = this.bp + i8;
                    this.bp = i11;
                    this.ch = charAt(i11);
                } else if (cCharAt2 == 26) {
                    this.token = 20;
                    this.bp += i8 - 1;
                    this.ch = (char) 26;
                } else {
                    this.matchStat = -1;
                    return stringDefaultValue();
                }
                this.matchStat = 4;
                return strSubString;
            }
            this.matchStat = -1;
            return stringDefaultValue();
        }
        throw new JSONException("unclosed str");
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final float scanFloat(char c) throws NumberFormatException {
        boolean z;
        int i;
        boolean z2;
        int i2;
        char cCharAt;
        long j;
        boolean z3;
        int i3;
        int i4;
        float f;
        this.matchStat = 0;
        char cCharAt2 = charAt(this.bp);
        if (cCharAt2 == '\"') {
            z = true;
            cCharAt2 = charAt(this.bp + 1);
            i = 2;
        } else {
            z = false;
            i = 1;
        }
        if (cCharAt2 == '-') {
            z2 = true;
            cCharAt2 = charAt(this.bp + i);
            i++;
        } else {
            z2 = false;
        }
        if (cCharAt2 >= '0') {
            if (cCharAt2 <= '9') {
                long j2 = cCharAt2 - '0';
                while (true) {
                    i2 = i + 1;
                    cCharAt = charAt(this.bp + i);
                    if (cCharAt >= '0') {
                        if (cCharAt > '9') {
                            break;
                        }
                        j2 = (j2 * 10) + (cCharAt - '0');
                        i = i2;
                    } else if (cCharAt == '.') {
                        int i5 = i2 + 1;
                        char cCharAt3 = charAt(this.bp + i2);
                        if (cCharAt3 >= '0' && cCharAt3 <= '9') {
                            j2 = (j2 * 10) + (cCharAt3 - '0');
                            j = 10;
                            while (true) {
                                i2 = i5 + 1;
                                cCharAt = charAt(this.bp + i5);
                                if (cCharAt >= '0') {
                                    if (cCharAt > '9') {
                                        break;
                                    }
                                    j2 = (j2 * 10) + (cCharAt - '0');
                                    j *= 10;
                                    i5 = i2;
                                } else {
                                    break;
                                }
                            }
                        } else {
                            this.matchStat = -1;
                            return 0.0f;
                        }
                    }
                }
                j = 1;
                if (cCharAt == 'e' || cCharAt == 'E') {
                    z3 = true;
                    int i6 = i2 + 1;
                    cCharAt = charAt(this.bp + i2);
                    if (cCharAt != '+' && cCharAt != '-') {
                        i2 = i6;
                    } else {
                        int i7 = i6 + 1;
                        cCharAt = charAt(this.bp + i6);
                        i2 = i7;
                    }
                    while (cCharAt >= '0' && cCharAt <= '9') {
                        int i8 = i2 + 1;
                        cCharAt = charAt(this.bp + i2);
                        i2 = i8;
                    }
                } else {
                    z3 = false;
                }
                if (z) {
                    if (cCharAt != '\"') {
                        this.matchStat = -1;
                        return 0.0f;
                    }
                    int i9 = i2 + 1;
                    cCharAt = charAt(this.bp + i2);
                    int i10 = this.bp;
                    i3 = i10 + 1;
                    i4 = ((i10 + i9) - i3) - 2;
                    i2 = i9;
                } else {
                    i3 = this.bp;
                    i4 = ((i3 + i2) - i3) - 1;
                }
                if (!z3 && i4 < 17) {
                    f = (float) (j2 / j);
                    if (z2) {
                        f = -f;
                    }
                } else {
                    f = Float.parseFloat(subString(i3, i4));
                }
                if (cCharAt == c) {
                    int i11 = this.bp + i2;
                    this.bp = i11;
                    this.ch = charAt(i11);
                    this.matchStat = 3;
                    this.token = 16;
                    return f;
                }
                this.matchStat = -1;
                return f;
            }
            if (cCharAt2 == 'n' && charAt(this.bp + i) == 'u' && charAt(this.bp + i + 1) == 'l' && charAt(this.bp + i + 2) == 'l') {
                this.matchStat = 5;
                int i12 = i + 3;
                int i13 = i12 + 1;
                char cCharAt4 = charAt(this.bp + i12);
                if (z && cCharAt4 == '\"') {
                    cCharAt4 = charAt(this.bp + i13);
                    i13++;
                }
                while (cCharAt4 != ',') {
                    if (cCharAt4 == ']') {
                        int i14 = this.bp + i13;
                        this.bp = i14;
                        this.ch = charAt(i14);
                        this.matchStat = 5;
                        this.token = 15;
                        return 0.0f;
                    }
                    if (isWhitespace(cCharAt4)) {
                        cCharAt4 = charAt(this.bp + i13);
                        i13++;
                    } else {
                        this.matchStat = -1;
                        return 0.0f;
                    }
                }
                int i15 = this.bp + i13;
                this.bp = i15;
                this.ch = charAt(i15);
                this.matchStat = 5;
                this.token = 16;
                return 0.0f;
            }
        }
        this.matchStat = -1;
        return 0.0f;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public int scanInt(char c) {
        boolean z;
        int i;
        boolean z2;
        int i2;
        char cCharAt;
        this.matchStat = 0;
        char cCharAt2 = charAt(this.bp);
        if (cCharAt2 == '\"') {
            z = true;
            cCharAt2 = charAt(this.bp + 1);
            i = 2;
        } else {
            z = false;
            i = 1;
        }
        if (cCharAt2 == '-') {
            z2 = true;
            cCharAt2 = charAt(this.bp + i);
            i++;
        } else {
            z2 = false;
        }
        if (cCharAt2 >= '0') {
            if (cCharAt2 <= '9') {
                int i3 = cCharAt2 - '0';
                while (true) {
                    i2 = i + 1;
                    cCharAt = charAt(this.bp + i);
                    if (cCharAt >= '0') {
                        if (cCharAt > '9') {
                            break;
                        }
                        i3 = (i3 * 10) + (cCharAt - '0');
                        i = i2;
                    } else if (cCharAt == '.') {
                        this.matchStat = -1;
                        return 0;
                    }
                }
                if (i3 < 0) {
                    this.matchStat = -1;
                    return 0;
                }
                while (cCharAt != c) {
                    if (isWhitespace(cCharAt)) {
                        cCharAt = charAt(this.bp + i2);
                        i2++;
                    } else {
                        this.matchStat = -1;
                        if (z2) {
                            return -i3;
                        }
                        return i3;
                    }
                }
                int i4 = this.bp + i2;
                this.bp = i4;
                this.ch = charAt(i4);
                this.matchStat = 3;
                this.token = 16;
                if (z2) {
                    return -i3;
                }
                return i3;
            }
            if (cCharAt2 == 'n' && charAt(this.bp + i) == 'u' && charAt(this.bp + i + 1) == 'l' && charAt(this.bp + i + 2) == 'l') {
                this.matchStat = 5;
                int i5 = i + 3;
                int i6 = i5 + 1;
                char cCharAt3 = charAt(this.bp + i5);
                if (z && cCharAt3 == '\"') {
                    int i7 = i6 + 1;
                    cCharAt3 = charAt(this.bp + i6);
                    i6 = i7;
                }
                while (cCharAt3 != ',') {
                    if (cCharAt3 == ']') {
                        int i8 = this.bp + i6;
                        this.bp = i8;
                        this.ch = charAt(i8);
                        this.matchStat = 5;
                        this.token = 15;
                        return 0;
                    }
                    if (isWhitespace(cCharAt3)) {
                        int i9 = i6 + 1;
                        cCharAt3 = charAt(this.bp + i6);
                        i6 = i9;
                    } else {
                        this.matchStat = -1;
                        return 0;
                    }
                }
                int i10 = this.bp + i6;
                this.bp = i10;
                this.ch = charAt(i10);
                this.matchStat = 5;
                this.token = 16;
                return 0;
            }
        }
        this.matchStat = -1;
        return 0;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public long scanLong(char c) {
        boolean z;
        int i;
        boolean z2;
        int i2;
        char cCharAt;
        this.matchStat = 0;
        char cCharAt2 = charAt(this.bp);
        if (cCharAt2 == '\"') {
            z = true;
            cCharAt2 = charAt(this.bp + 1);
            i = 2;
        } else {
            z = false;
            i = 1;
        }
        if (cCharAt2 == '-') {
            z2 = true;
            cCharAt2 = charAt(this.bp + i);
            i++;
        } else {
            z2 = false;
        }
        if (cCharAt2 >= '0') {
            if (cCharAt2 <= '9') {
                long j = cCharAt2 - '0';
                while (true) {
                    i2 = i + 1;
                    cCharAt = charAt(this.bp + i);
                    if (cCharAt >= '0') {
                        if (cCharAt > '9') {
                            break;
                        }
                        j = (j * 10) + (cCharAt - '0');
                        i = i2;
                    } else if (cCharAt == '.') {
                        this.matchStat = -1;
                        return 0L;
                    }
                }
                if (j >= 0 || (j == Long.MIN_VALUE && z2)) {
                    if (z) {
                        if (cCharAt != '\"') {
                            this.matchStat = -1;
                            return 0L;
                        }
                        cCharAt = charAt(this.bp + i2);
                        i2++;
                    }
                    while (cCharAt != c) {
                        if (isWhitespace(cCharAt)) {
                            cCharAt = charAt(this.bp + i2);
                            i2++;
                        } else {
                            this.matchStat = -1;
                            return j;
                        }
                    }
                    int i3 = this.bp + i2;
                    this.bp = i3;
                    this.ch = charAt(i3);
                    this.matchStat = 3;
                    this.token = 16;
                    if (z2) {
                        return -j;
                    }
                    return j;
                }
                throw new NumberFormatException(subString(this.bp, i2 - 1));
            }
            if (cCharAt2 == 'n' && charAt(this.bp + i) == 'u' && charAt(this.bp + i + 1) == 'l' && charAt(this.bp + i + 2) == 'l') {
                this.matchStat = 5;
                int i4 = i + 3;
                int i5 = i4 + 1;
                char cCharAt3 = charAt(this.bp + i4);
                if (z && cCharAt3 == '\"') {
                    int i6 = i5 + 1;
                    cCharAt3 = charAt(this.bp + i5);
                    i5 = i6;
                }
                while (cCharAt3 != ',') {
                    if (cCharAt3 == ']') {
                        int i7 = this.bp + i5;
                        this.bp = i7;
                        this.ch = charAt(i7);
                        this.matchStat = 5;
                        this.token = 15;
                        return 0L;
                    }
                    if (isWhitespace(cCharAt3)) {
                        int i8 = i5 + 1;
                        cCharAt3 = charAt(this.bp + i5);
                        i5 = i8;
                    } else {
                        this.matchStat = -1;
                        return 0L;
                    }
                }
                int i9 = this.bp + i5;
                this.bp = i9;
                this.ch = charAt(i9);
                this.matchStat = 5;
                this.token = 16;
                return 0L;
            }
        }
        this.matchStat = -1;
        return 0L;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0097 A[SYNTHETIC] */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void nextToken(int r12) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.nextToken(int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x00b6, code lost:
    
        r12 = r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final double scanFieldDouble(char[] r21) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanFieldDouble(char[]):double");
    }

    public final float scanFieldFloat(char[] cArr) throws NumberFormatException {
        boolean z;
        boolean z2;
        int i;
        char cCharAt;
        long j;
        boolean z3;
        int length;
        int i2;
        float f;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return 0.0f;
        }
        int length2 = cArr.length;
        int i3 = length2 + 1;
        char cCharAt2 = charAt(this.bp + length2);
        if (cCharAt2 == '\"') {
            z = true;
            cCharAt2 = charAt(this.bp + i3);
            i3++;
        } else {
            z = false;
        }
        if (cCharAt2 == '-') {
            z2 = true;
            cCharAt2 = charAt(this.bp + i3);
            i3++;
        } else {
            z2 = false;
        }
        if (cCharAt2 >= '0') {
            char c = '9';
            if (cCharAt2 <= '9') {
                long j2 = cCharAt2 - '0';
                while (true) {
                    i = i3 + 1;
                    cCharAt = charAt(this.bp + i3);
                    if (cCharAt >= '0') {
                        if (cCharAt > '9') {
                            break;
                        }
                        j2 = (j2 * 10) + (cCharAt - '0');
                        i3 = i;
                    } else if (cCharAt == '.') {
                        int i4 = i + 1;
                        char cCharAt3 = charAt(this.bp + i);
                        if (cCharAt3 >= '0' && cCharAt3 <= '9') {
                            j2 = (j2 * 10) + (cCharAt3 - '0');
                            j = 10;
                            while (true) {
                                i = i4 + 1;
                                cCharAt = charAt(this.bp + i4);
                                if (cCharAt >= '0') {
                                    if (cCharAt > c) {
                                        break;
                                    }
                                    j2 = (j2 * 10) + (cCharAt - '0');
                                    j *= 10;
                                    i4 = i;
                                    c = '9';
                                } else {
                                    break;
                                }
                            }
                        } else {
                            this.matchStat = -1;
                            return 0.0f;
                        }
                    }
                }
                j = 1;
                if (cCharAt == 'e' || cCharAt == 'E') {
                    z3 = true;
                    int i5 = i + 1;
                    cCharAt = charAt(this.bp + i);
                    if (cCharAt != '+' && cCharAt != '-') {
                        i = i5;
                    } else {
                        int i6 = i5 + 1;
                        cCharAt = charAt(this.bp + i5);
                        i = i6;
                    }
                    while (cCharAt >= '0' && cCharAt <= '9') {
                        int i7 = i + 1;
                        cCharAt = charAt(this.bp + i);
                        i = i7;
                    }
                } else {
                    z3 = false;
                }
                if (z) {
                    if (cCharAt != '\"') {
                        this.matchStat = -1;
                        return 0.0f;
                    }
                    int i8 = i + 1;
                    cCharAt = charAt(this.bp + i);
                    int i9 = this.bp;
                    length = cArr.length + i9 + 1;
                    i2 = ((i9 + i8) - length) - 2;
                    i = i8;
                } else {
                    int i10 = this.bp;
                    length = cArr.length + i10;
                    i2 = ((i10 + i) - length) - 1;
                }
                if (!z3 && i2 < 17) {
                    f = (float) (j2 / j);
                    if (z2) {
                        f = -f;
                    }
                } else {
                    f = Float.parseFloat(subString(length, i2));
                }
                if (cCharAt == ',') {
                    int i11 = this.bp + i;
                    this.bp = i11;
                    this.ch = charAt(i11);
                    this.matchStat = 3;
                    this.token = 16;
                    return f;
                }
                if (cCharAt == '}') {
                    int i12 = i + 1;
                    char cCharAt4 = charAt(this.bp + i);
                    if (cCharAt4 == ',') {
                        this.token = 16;
                        int i13 = this.bp + i12;
                        this.bp = i13;
                        this.ch = charAt(i13);
                    } else if (cCharAt4 == ']') {
                        this.token = 15;
                        int i14 = this.bp + i12;
                        this.bp = i14;
                        this.ch = charAt(i14);
                    } else if (cCharAt4 == '}') {
                        this.token = 13;
                        int i15 = this.bp + i12;
                        this.bp = i15;
                        this.ch = charAt(i15);
                    } else if (cCharAt4 == 26) {
                        this.bp += i12 - 1;
                        this.token = 20;
                        this.ch = (char) 26;
                    } else {
                        this.matchStat = -1;
                        return 0.0f;
                    }
                    this.matchStat = 4;
                    return f;
                }
                this.matchStat = -1;
                return 0.0f;
            }
            if (cCharAt2 == 'n' && charAt(this.bp + i3) == 'u' && charAt(this.bp + i3 + 1) == 'l' && charAt(this.bp + i3 + 2) == 'l') {
                this.matchStat = 5;
                int i16 = i3 + 3;
                int i17 = i16 + 1;
                char cCharAt5 = charAt(this.bp + i16);
                if (z && cCharAt5 == '\"') {
                    cCharAt5 = charAt(this.bp + i17);
                    i17++;
                }
                while (cCharAt5 != ',') {
                    if (cCharAt5 == '}') {
                        int i18 = this.bp + i17;
                        this.bp = i18;
                        this.ch = charAt(i18);
                        this.matchStat = 5;
                        this.token = 13;
                        return 0.0f;
                    }
                    if (isWhitespace(cCharAt5)) {
                        cCharAt5 = charAt(this.bp + i17);
                        i17++;
                    } else {
                        this.matchStat = -1;
                        return 0.0f;
                    }
                }
                int i19 = this.bp + i17;
                this.bp = i19;
                this.ch = charAt(i19);
                this.matchStat = 5;
                this.token = 16;
                return 0.0f;
            }
        }
        this.matchStat = -1;
        return 0.0f;
    }

    public UUID scanFieldUUID(char[] cArr) {
        int i;
        char cCharAt;
        UUID uuid;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = cArr.length;
        int i16 = length + 1;
        char cCharAt2 = charAt(this.bp + length);
        char c = 4;
        if (cCharAt2 == '\"') {
            int iIndexOf = indexOf('\"', this.bp + cArr.length + 1);
            if (iIndexOf != -1) {
                int length2 = this.bp + cArr.length + 1;
                int i17 = iIndexOf - length2;
                char c2 = 'F';
                char c3 = 'f';
                char c4 = 'A';
                char c5 = '0';
                if (i17 == 36) {
                    int i18 = 0;
                    long j = 0;
                    do {
                        char cCharAt3 = charAt(length2 + i18);
                        if (cCharAt3 >= '0') {
                            if (cCharAt3 <= '9') {
                                i7 = cCharAt3 - '0';
                            } else if (cCharAt3 >= 'a') {
                                if (cCharAt3 <= 'f') {
                                    i6 = cCharAt3 - 'a';
                                    i7 = i6 + 10;
                                }
                            } else if (cCharAt3 >= 'A' && cCharAt3 <= c2) {
                                i6 = cCharAt3 - 'A';
                                i7 = i6 + 10;
                            }
                            j = (j << 4) | i7;
                            i18++;
                            c2 = 'F';
                        }
                        this.matchStat = -2;
                        return null;
                    } while (i18 < 8);
                    int i19 = 9;
                    do {
                        char cCharAt4 = charAt(length2 + i19);
                        if (cCharAt4 >= '0') {
                            if (cCharAt4 <= '9') {
                                i9 = cCharAt4 - '0';
                            } else if (cCharAt4 >= 'a') {
                                if (cCharAt4 <= 'f') {
                                    i8 = cCharAt4 - 'a';
                                    i9 = i8 + 10;
                                }
                            } else if (cCharAt4 >= c4 && cCharAt4 <= 'F') {
                                i8 = cCharAt4 - 'A';
                                i9 = i8 + 10;
                            }
                            j = (j << c) | i9;
                            i19++;
                            c4 = 'A';
                            c = 4;
                        }
                        this.matchStat = -2;
                        return null;
                    } while (i19 < 13);
                    int i20 = 14;
                    do {
                        char cCharAt5 = charAt(length2 + i20);
                        if (cCharAt5 >= '0') {
                            if (cCharAt5 <= '9') {
                                i11 = cCharAt5 - '0';
                            } else if (cCharAt5 >= 'a') {
                                if (cCharAt5 <= 'f') {
                                    i10 = cCharAt5 - 'a';
                                    i11 = i10 + 10;
                                }
                            } else if (cCharAt5 >= 'A' && cCharAt5 <= 'F') {
                                i10 = cCharAt5 - 'A';
                                i11 = i10 + 10;
                            }
                            j = (j << 4) | i11;
                            i20++;
                        }
                        this.matchStat = -2;
                        return null;
                    } while (i20 < 18);
                    int i21 = 19;
                    long j2 = 0;
                    do {
                        char cCharAt6 = charAt(length2 + i21);
                        if (cCharAt6 >= '0') {
                            if (cCharAt6 <= '9') {
                                i13 = cCharAt6 - '0';
                            } else if (cCharAt6 >= 'a') {
                                if (cCharAt6 <= 'f') {
                                    i12 = cCharAt6 - 'a';
                                    i13 = i12 + 10;
                                }
                            } else if (cCharAt6 >= 'A' && cCharAt6 <= 'F') {
                                i12 = cCharAt6 - 'A';
                                i13 = i12 + 10;
                            }
                            j2 = (j2 << 4) | i13;
                            i21++;
                        }
                        this.matchStat = -2;
                        return null;
                    } while (i21 < 23);
                    int i22 = 24;
                    do {
                        char cCharAt7 = charAt(length2 + i22);
                        if (cCharAt7 >= c5) {
                            if (cCharAt7 <= '9') {
                                i15 = cCharAt7 - '0';
                            } else if (cCharAt7 >= 'a') {
                                if (cCharAt7 <= c3) {
                                    i14 = cCharAt7 - 'a';
                                    i15 = i14 + 10;
                                }
                            } else if (cCharAt7 >= 'A' && cCharAt7 <= 'F') {
                                i14 = cCharAt7 - 'A';
                                i15 = i14 + 10;
                            }
                            j2 = (j2 << 4) | i15;
                            i22++;
                            c5 = '0';
                            c3 = 'f';
                        }
                        this.matchStat = -2;
                        return null;
                    } while (i22 < 36);
                    uuid = new UUID(j, j2);
                    int i23 = this.bp;
                    int length3 = i16 + (iIndexOf - ((cArr.length + i23) + 1)) + 1;
                    i = length3 + 1;
                    cCharAt = charAt(i23 + length3);
                } else if (i17 == 32) {
                    int i24 = 0;
                    long j3 = 0;
                    do {
                        char cCharAt8 = charAt(length2 + i24);
                        if (cCharAt8 >= '0') {
                            if (cCharAt8 <= '9') {
                                i3 = cCharAt8 - '0';
                            } else if (cCharAt8 >= 'a') {
                                if (cCharAt8 <= 'f') {
                                    i2 = cCharAt8 - 'a';
                                    i3 = i2 + 10;
                                }
                            } else if (cCharAt8 >= 'A' && cCharAt8 <= 'F') {
                                i2 = cCharAt8 - 'A';
                                i3 = i2 + 10;
                            }
                            j3 = (j3 << 4) | i3;
                            i24++;
                            i4 = 16;
                        }
                        this.matchStat = -2;
                        return null;
                    } while (i24 < 16);
                    long j4 = 0;
                    do {
                        char cCharAt9 = charAt(length2 + i4);
                        if (cCharAt9 >= '0') {
                            if (cCharAt9 <= '9') {
                                i5 = cCharAt9 - '0';
                            } else if (cCharAt9 >= 'a') {
                                if (cCharAt9 <= 'f') {
                                    i5 = (cCharAt9 - 'a') + 10;
                                }
                            } else if (cCharAt9 >= 'A' && cCharAt9 <= 'F') {
                                i5 = (cCharAt9 - 'A') + 10;
                            }
                            j4 = (j4 << 4) | i5;
                            i4++;
                        }
                        this.matchStat = -2;
                        return null;
                    } while (i4 < 32);
                    uuid = new UUID(j3, j4);
                    int i25 = this.bp;
                    int length4 = i16 + (iIndexOf - ((cArr.length + i25) + 1)) + 1;
                    i = length4 + 1;
                    cCharAt = charAt(i25 + length4);
                } else {
                    this.matchStat = -1;
                    return null;
                }
            } else {
                throw new JSONException("unclosed str");
            }
        } else {
            if (cCharAt2 == 'n') {
                int i26 = i16 + 1;
                if (charAt(this.bp + i16) == 'u') {
                    int i27 = i26 + 1;
                    if (charAt(this.bp + i26) == 'l') {
                        int i28 = i27 + 1;
                        if (charAt(this.bp + i27) == 'l') {
                            i = i28 + 1;
                            cCharAt = charAt(this.bp + i28);
                            uuid = null;
                        }
                    }
                }
            }
            this.matchStat = -1;
            return null;
        }
        if (cCharAt == ',') {
            int i29 = this.bp + i;
            this.bp = i29;
            this.ch = charAt(i29);
            this.matchStat = 3;
            return uuid;
        }
        if (cCharAt == '}') {
            int i30 = i + 1;
            char cCharAt10 = charAt(this.bp + i);
            if (cCharAt10 == ',') {
                this.token = 16;
                int i31 = this.bp + i30;
                this.bp = i31;
                this.ch = charAt(i31);
            } else if (cCharAt10 == ']') {
                this.token = 15;
                int i32 = this.bp + i30;
                this.bp = i32;
                this.ch = charAt(i32);
            } else if (cCharAt10 == '}') {
                this.token = 13;
                int i33 = this.bp + i30;
                this.bp = i33;
                this.ch = charAt(i33);
            } else if (cCharAt10 == 26) {
                this.token = 20;
                this.bp += i30 - 1;
                this.ch = (char) 26;
            } else {
                this.matchStat = -1;
                return null;
            }
            this.matchStat = 4;
            return uuid;
        }
        this.matchStat = -1;
        return null;
    }

    public UUID scanUUID(char c) {
        char cCharAt;
        int i;
        UUID uuid;
        int i2;
        int i3;
        int i4;
        int i5;
        char c2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        this.matchStat = 0;
        char cCharAt2 = charAt(this.bp);
        char c3 = 4;
        if (cCharAt2 == '\"') {
            int iIndexOf = indexOf('\"', this.bp + 1);
            if (iIndexOf != -1) {
                int i16 = this.bp + 1;
                int i17 = iIndexOf - i16;
                char c4 = 'f';
                char c5 = '9';
                char c6 = 'A';
                char c7 = 'a';
                if (i17 == 36) {
                    int i18 = 0;
                    long j = 0;
                    do {
                        char cCharAt3 = charAt(i16 + i18);
                        if (cCharAt3 >= '0') {
                            if (cCharAt3 <= '9') {
                                i7 = cCharAt3 - '0';
                            } else if (cCharAt3 >= 'a') {
                                if (cCharAt3 <= c4) {
                                    i6 = cCharAt3 - 'a';
                                    i7 = i6 + 10;
                                }
                            } else if (cCharAt3 >= 'A' && cCharAt3 <= 'F') {
                                i6 = cCharAt3 - 'A';
                                i7 = i6 + 10;
                            }
                            j = (j << 4) | i7;
                            i18++;
                            c4 = 'f';
                        }
                        this.matchStat = -2;
                        return null;
                    } while (i18 < 8);
                    int i19 = 9;
                    do {
                        char cCharAt4 = charAt(i16 + i19);
                        if (cCharAt4 >= '0') {
                            if (cCharAt4 <= '9') {
                                i9 = cCharAt4 - '0';
                            } else if (cCharAt4 >= 'a') {
                                if (cCharAt4 <= 'f') {
                                    i8 = cCharAt4 - 'a';
                                    i9 = i8 + 10;
                                }
                            } else if (cCharAt4 >= c6 && cCharAt4 <= 'F') {
                                i8 = cCharAt4 - 'A';
                                i9 = i8 + 10;
                            }
                            j = (j << 4) | i9;
                            i19++;
                            c6 = 'A';
                        }
                        this.matchStat = -2;
                        return null;
                    } while (i19 < 13);
                    int i20 = 14;
                    do {
                        char cCharAt5 = charAt(i16 + i20);
                        if (cCharAt5 >= '0') {
                            if (cCharAt5 <= '9') {
                                i11 = cCharAt5 - '0';
                            } else if (cCharAt5 >= c7) {
                                if (cCharAt5 <= 'f') {
                                    i10 = cCharAt5 - 'a';
                                    i11 = i10 + 10;
                                }
                            } else if (cCharAt5 >= 'A' && cCharAt5 <= 'F') {
                                i10 = cCharAt5 - 'A';
                                i11 = i10 + 10;
                            }
                            j = (j << c3) | i11;
                            i20++;
                            c7 = 'a';
                            c3 = 4;
                        }
                        this.matchStat = -2;
                        return null;
                    } while (i20 < 18);
                    int i21 = 19;
                    long j2 = 0;
                    do {
                        char cCharAt6 = charAt(i16 + i21);
                        if (cCharAt6 >= '0') {
                            if (cCharAt6 <= '9') {
                                i13 = cCharAt6 - '0';
                            } else if (cCharAt6 >= 'a') {
                                if (cCharAt6 <= 'f') {
                                    i12 = cCharAt6 - 'a';
                                    i13 = i12 + 10;
                                }
                            } else if (cCharAt6 >= 'A' && cCharAt6 <= 'F') {
                                i12 = cCharAt6 - 'A';
                                i13 = i12 + 10;
                            }
                            j2 = (j2 << 4) | i13;
                            i21++;
                        }
                        this.matchStat = -2;
                        return null;
                    } while (i21 < 23);
                    int i22 = 24;
                    do {
                        char cCharAt7 = charAt(i16 + i22);
                        if (cCharAt7 >= '0') {
                            if (cCharAt7 <= c5) {
                                i15 = cCharAt7 - '0';
                            } else if (cCharAt7 >= 'a') {
                                if (cCharAt7 <= 'f') {
                                    i14 = cCharAt7 - 'a';
                                    i15 = i14 + 10;
                                }
                            } else if (cCharAt7 >= 'A' && cCharAt7 <= 'F') {
                                i14 = cCharAt7 - 'A';
                                i15 = i14 + 10;
                            }
                            j2 = (j2 << 4) | i15;
                            i22++;
                            c5 = '9';
                        }
                        this.matchStat = -2;
                        return null;
                    } while (i22 < 36);
                    uuid = new UUID(j, j2);
                    int i23 = this.bp;
                    int i24 = (iIndexOf - (i23 + 1)) + 1 + 1;
                    i = i24 + 1;
                    cCharAt = charAt(i23 + i24);
                } else if (i17 == 32) {
                    int i25 = 0;
                    long j3 = 0;
                    do {
                        char cCharAt8 = charAt(i16 + i25);
                        if (cCharAt8 >= '0') {
                            if (cCharAt8 <= '9') {
                                i3 = cCharAt8 - '0';
                            } else if (cCharAt8 >= 'a') {
                                if (cCharAt8 <= 'f') {
                                    i2 = cCharAt8 - 'a';
                                    i3 = i2 + 10;
                                }
                            } else if (cCharAt8 >= 'A' && cCharAt8 <= 'F') {
                                i2 = cCharAt8 - 'A';
                                i3 = i2 + 10;
                            }
                            j3 = (j3 << 4) | i3;
                            i25++;
                            i4 = 16;
                        }
                        this.matchStat = -2;
                        return null;
                    } while (i25 < 16);
                    long j4 = 0;
                    do {
                        char cCharAt9 = charAt(i16 + i4);
                        if (cCharAt9 >= '0') {
                            if (cCharAt9 <= '9') {
                                i5 = cCharAt9 - '0';
                                c2 = 4;
                            } else if (cCharAt9 >= 'a') {
                                if (cCharAt9 <= 'f') {
                                    i5 = (cCharAt9 - 'a') + 10;
                                    c2 = 4;
                                }
                            } else if (cCharAt9 >= 'A' && cCharAt9 <= 'F') {
                                i5 = (cCharAt9 - 'A') + 10;
                                c2 = 4;
                            }
                            j4 = (j4 << c2) | i5;
                            i4++;
                        }
                        this.matchStat = -2;
                        return null;
                    } while (i4 < 32);
                    uuid = new UUID(j3, j4);
                    int i26 = this.bp;
                    int i27 = (iIndexOf - (i26 + 1)) + 1 + 1;
                    i = i27 + 1;
                    cCharAt = charAt(i26 + i27);
                } else {
                    this.matchStat = -1;
                    return null;
                }
            } else {
                throw new JSONException("unclosed str");
            }
        } else if (cCharAt2 == 'n' && charAt(this.bp + 1) == 'u' && charAt(this.bp + 2) == 'l' && charAt(this.bp + 3) == 'l') {
            cCharAt = charAt(this.bp + 4);
            i = 5;
            uuid = null;
        } else {
            this.matchStat = -1;
            return null;
        }
        if (cCharAt == ',') {
            int i28 = this.bp + i;
            this.bp = i28;
            this.ch = charAt(i28);
            this.matchStat = 3;
            return uuid;
        }
        if (cCharAt == ']') {
            int i29 = i + 1;
            char cCharAt10 = charAt(this.bp + i);
            if (cCharAt10 == ',') {
                this.token = 16;
                int i30 = this.bp + i29;
                this.bp = i30;
                this.ch = charAt(i30);
            } else if (cCharAt10 == ']') {
                this.token = 15;
                int i31 = this.bp + i29;
                this.bp = i31;
                this.ch = charAt(i31);
            } else if (cCharAt10 == '}') {
                this.token = 13;
                int i32 = this.bp + i29;
                this.bp = i32;
                this.ch = charAt(i32);
            } else if (cCharAt10 == 26) {
                this.token = 20;
                this.bp += i29 - 1;
                this.ch = (char) 26;
            } else {
                this.matchStat = -1;
                return null;
            }
            this.matchStat = 4;
            return uuid;
        }
        this.matchStat = -1;
        return null;
    }

    public void lexError(String str, Object... objArr) {
        this.token = 1;
    }

    public int seekObjectToField(long j, boolean z) {
        throw new UnsupportedOperationException();
    }

    public final boolean isEnabled(int i, int i2) {
        if ((this.features & i2) == 0 && (i & i2) == 0) {
            return false;
        }
        return true;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public void config(Feature feature, boolean z) {
        int iConfig = Feature.config(this.features, feature, z);
        this.features = iConfig;
        if ((iConfig & Feature.InitStringFieldAsEmpty.mask) != 0) {
            this.stringDefaultValue = "";
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public String scanSymbolWithSeperator(SymbolTable symbolTable, char c) {
        int i = 0;
        this.matchStat = 0;
        char cCharAt = charAt(this.bp);
        if (cCharAt == 'n') {
            if (charAt(this.bp + 1) == 'u' && charAt(this.bp + 1 + 1) == 'l' && charAt(this.bp + 1 + 2) == 'l') {
                if (charAt(this.bp + 4) == c) {
                    int i2 = this.bp + 5;
                    this.bp = i2;
                    this.ch = charAt(i2);
                    this.matchStat = 3;
                    return null;
                }
                this.matchStat = -1;
                return null;
            }
            this.matchStat = -1;
            return null;
        }
        if (cCharAt != '\"') {
            this.matchStat = -1;
            return null;
        }
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = charAt(this.bp + i3);
            if (cCharAt2 == '\"') {
                int i5 = this.bp;
                int i6 = i5 + 1;
                String strAddSymbol = addSymbol(i6, ((i5 + i4) - i6) - 1, i, symbolTable);
                int i7 = i4 + 1;
                char cCharAt3 = charAt(this.bp + i4);
                while (cCharAt3 != c) {
                    if (isWhitespace(cCharAt3)) {
                        cCharAt3 = charAt(this.bp + i7);
                        i7++;
                    } else {
                        this.matchStat = -1;
                        return strAddSymbol;
                    }
                }
                int i8 = this.bp + i7;
                this.bp = i8;
                this.ch = charAt(i8);
                this.matchStat = 3;
                return strAddSymbol;
            }
            i = (i * 31) + cCharAt2;
            if (cCharAt2 == '\\') {
                this.matchStat = -1;
                return null;
            }
            i3 = i4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String readString(char[] r13, int r14) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.readString(char[], int):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x016c, code lost:
    
        throw new com.alibaba.fastjson.JSONException("illega str");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Collection<java.lang.String> scanFieldStringArray(char[] r13, java.lang.Class<?> r14) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanFieldStringArray(char[], java.lang.Class):java.util.Collection");
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c2, code lost:
    
        if (r0 != r14) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c4, code lost:
    
        r0 = r12.bp + r1;
        r12.bp = r0;
        r12.ch = charAt(r0);
        r12.matchStat = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d1, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x012f, code lost:
    
        r12.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0131, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x013a, code lost:
    
        r12.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x013c, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0097 A[LOOP:0: B:19:0x0061->B:30:0x0097, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00a5 A[SYNTHETIC] */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void scanStringArray(java.util.Collection<java.lang.String> r13, char r14) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexerBase.scanStringArray(java.util.Collection, char):void");
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final String scanSymbol(SymbolTable symbolTable, char c) throws NumberFormatException {
        String strAddSymbol;
        int i;
        this.np = this.bp;
        this.sp = 0;
        boolean z = false;
        int i2 = 0;
        while (true) {
            char next = next();
            if (next == c) {
                this.token = 4;
                if (!z) {
                    int i3 = this.np;
                    if (i3 == -1) {
                        i = 0;
                    } else {
                        i = i3 + 1;
                    }
                    strAddSymbol = addSymbol(i, this.sp, i2, symbolTable);
                } else {
                    strAddSymbol = symbolTable.addSymbol(this.sbuf, 0, this.sp, i2);
                }
                this.sp = 0;
                next();
                return strAddSymbol;
            }
            if (next != 26) {
                if (next == '\\') {
                    if (!z) {
                        int i4 = this.sp;
                        char[] cArr = this.sbuf;
                        if (i4 >= cArr.length) {
                            int length = cArr.length * 2;
                            if (i4 <= length) {
                                i4 = length;
                            }
                            char[] cArr2 = new char[i4];
                            System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                            this.sbuf = cArr2;
                        }
                        arrayCopy(this.np + 1, this.sbuf, 0, this.sp);
                        z = true;
                    }
                    char next2 = next();
                    if (next2 != '\"') {
                        if (next2 != '\'') {
                            if (next2 != 'F') {
                                if (next2 != '\\') {
                                    if (next2 != 'b') {
                                        if (next2 != 'f') {
                                            if (next2 != 'n') {
                                                if (next2 != 'r') {
                                                    if (next2 != 'x') {
                                                        switch (next2) {
                                                            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                                                                i2 = (i2 * 31) + 47;
                                                                putChar('/');
                                                                break;
                                                            case '0':
                                                                i2 = (i2 * 31) + 48;
                                                                putChar((char) 0);
                                                                break;
                                                            case '1':
                                                                i2 = (i2 * 31) + 49;
                                                                putChar((char) 1);
                                                                break;
                                                            case '2':
                                                                i2 = (i2 * 31) + 50;
                                                                putChar((char) 2);
                                                                break;
                                                            case '3':
                                                                i2 = (i2 * 31) + 51;
                                                                putChar((char) 3);
                                                                break;
                                                            case '4':
                                                                i2 = (i2 * 31) + 52;
                                                                putChar((char) 4);
                                                                break;
                                                            case '5':
                                                                i2 = (i2 * 31) + 53;
                                                                putChar((char) 5);
                                                                break;
                                                            case '6':
                                                                i2 = (i2 * 31) + 54;
                                                                putChar((char) 6);
                                                                break;
                                                            case '7':
                                                                i2 = (i2 * 31) + 55;
                                                                putChar((char) 7);
                                                                break;
                                                            default:
                                                                switch (next2) {
                                                                    case 't':
                                                                        i2 = (i2 * 31) + 9;
                                                                        putChar('\t');
                                                                        break;
                                                                    case 'u':
                                                                        int i5 = Integer.parseInt(new String(new char[]{next(), next(), next(), next()}), 16);
                                                                        i2 = (i2 * 31) + i5;
                                                                        putChar((char) i5);
                                                                        break;
                                                                    case 'v':
                                                                        i2 = (i2 * 31) + 11;
                                                                        putChar((char) 11);
                                                                        break;
                                                                    default:
                                                                        this.ch = next2;
                                                                        throw new JSONException("unclosed.str.lit");
                                                                }
                                                        }
                                                    } else {
                                                        char next3 = next();
                                                        this.ch = next3;
                                                        char next4 = next();
                                                        this.ch = next4;
                                                        int[] iArr = digits;
                                                        char c2 = (char) ((iArr[next3] * 16) + iArr[next4]);
                                                        i2 = (i2 * 31) + c2;
                                                        putChar(c2);
                                                    }
                                                } else {
                                                    i2 = (i2 * 31) + 13;
                                                    putChar('\r');
                                                }
                                            } else {
                                                i2 = (i2 * 31) + 10;
                                                putChar('\n');
                                            }
                                        }
                                    } else {
                                        i2 = (i2 * 31) + 8;
                                        putChar('\b');
                                    }
                                } else {
                                    i2 = (i2 * 31) + 92;
                                    putChar('\\');
                                }
                            }
                            i2 = (i2 * 31) + 12;
                            putChar('\f');
                        } else {
                            i2 = (i2 * 31) + 39;
                            putChar('\'');
                        }
                    } else {
                        i2 = (i2 * 31) + 34;
                        putChar('\"');
                    }
                } else {
                    i2 = (i2 * 31) + next;
                    if (!z) {
                        this.sp++;
                    } else {
                        int i6 = this.sp;
                        char[] cArr3 = this.sbuf;
                        if (i6 == cArr3.length) {
                            putChar(next);
                        } else {
                            this.sp = i6 + 1;
                            cArr3[i6] = next;
                        }
                    }
                }
            } else {
                throw new JSONException("unclosed.str");
            }
        }
    }

    public String[] scanFieldStringArray(char[] cArr, int i, SymbolTable symbolTable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public Enum<?> scanEnum(Class<?> cls, SymbolTable symbolTable, char c) {
        String strScanSymbolWithSeperator = scanSymbolWithSeperator(symbolTable, c);
        if (strScanSymbolWithSeperator == null) {
            return null;
        }
        return Enum.valueOf(cls, strScanSymbolWithSeperator);
    }
}
