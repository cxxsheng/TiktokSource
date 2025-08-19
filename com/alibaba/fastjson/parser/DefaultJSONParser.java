package com.alibaba.fastjson.parser;

import androidx.core.view.MotionEventCompat;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSONPath;
import com.alibaba.fastjson.JSONPathException;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessor;
import com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.FieldTypeResolver;
import com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.parser.deserializer.PropertyProcessable;
import com.alibaba.fastjson.parser.deserializer.ResolveFieldDeserializer;
import com.alibaba.fastjson.serializer.BeanContext;
import com.alibaba.fastjson.serializer.IntegerCodec;
import com.alibaba.fastjson.serializer.LongCodec;
import com.alibaba.fastjson.serializer.StringCodec;
import com.alibaba.fastjson.util.FieldInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Closeable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* loaded from: classes49.dex */
public class DefaultJSONParser implements Closeable {
    public static final Set<Class<?>> primitiveClasses = new HashSet();
    public String[] autoTypeAccept;
    public boolean autoTypeEnable;
    public ParserConfig config;
    public ParseContext context;
    public ParseContext[] contextArray;
    public int contextArrayIndex;
    public DateFormat dateFormat;
    public String dateFormatPattern;
    public List<ExtraProcessor> extraProcessors;
    public List<ExtraTypeProvider> extraTypeProviders;
    public FieldTypeResolver fieldTypeResolver;
    public final Object input;
    public transient BeanContext lastBeanContext;
    public final JSONLexer lexer;
    public int resolveStatus;
    public List<ResolveTask> resolveTaskList;
    public final SymbolTable symbolTable;

    public ParserConfig getConfig() {
        return this.config;
    }

    public ParseContext getContext() {
        return this.context;
    }

    public String getDateFomartPattern() {
        return this.dateFormatPattern;
    }

    public FieldTypeResolver getFieldTypeResolver() {
        return this.fieldTypeResolver;
    }

    public JSONLexer getLexer() {
        return this.lexer;
    }

    public int getResolveStatus() {
        return this.resolveStatus;
    }

    public SymbolTable getSymbolTable() {
        return this.symbolTable;
    }

    public Object parse() {
        return parse(null);
    }

    public List<ExtraProcessor> getExtraProcessors() {
        if (this.extraProcessors == null) {
            this.extraProcessors = new ArrayList(2);
        }
        return this.extraProcessors;
    }

    public List<ExtraTypeProvider> getExtraTypeProviders() {
        if (this.extraTypeProviders == null) {
            this.extraTypeProviders = new ArrayList(2);
        }
        return this.extraTypeProviders;
    }

    public ResolveTask getLastResolveTask() {
        return this.resolveTaskList.get(r1.size() - 1);
    }

    public List<ResolveTask> getResolveTaskList() {
        if (this.resolveTaskList == null) {
            this.resolveTaskList = new ArrayList(2);
        }
        return this.resolveTaskList;
    }

    public DateFormat getDateFormat() {
        if (this.dateFormat == null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.dateFormatPattern, this.lexer.getLocale());
            this.dateFormat = simpleDateFormat;
            simpleDateFormat.setTimeZone(this.lexer.getTimeZone());
        }
        return this.dateFormat;
    }

    public String getInput() {
        Object obj = this.input;
        if (obj instanceof char[]) {
            return new String((char[]) obj);
        }
        return obj.toString();
    }

    public Object parseKey() {
        if (this.lexer.token() == 18) {
            String strStringVal = this.lexer.stringVal();
            this.lexer.nextToken(16);
            return strStringVal;
        }
        return parse(null);
    }

    public void popContext() {
        if (this.lexer.isEnabled(Feature.DisableCircularReferenceDetect)) {
            return;
        }
        this.context = this.context.parent;
        int i = this.contextArrayIndex;
        if (i <= 0) {
            return;
        }
        int i2 = i - 1;
        this.contextArrayIndex = i2;
        this.contextArray[i2] = null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        JSONLexer jSONLexer = this.lexer;
        try {
            if (jSONLexer.isEnabled(Feature.AutoCloseSource) && jSONLexer.token() != 20) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("not close json text, token : ");
                sb.append(JSONToken.name(jSONLexer.token()));
                throw new JSONException(StringBuilderCache.release(sb));
            }
        } finally {
            jSONLexer.close();
        }
    }

    public JSONObject parseObject() {
        Object object = parseObject((Map) new JSONObject(this.lexer.isEnabled(Feature.OrderedField)));
        if (object instanceof JSONObject) {
            return (JSONObject) object;
        }
        if (object == null) {
            return null;
        }
        return new JSONObject((Map<String, Object>) object);
    }

    static {
        int i = 0;
        Class<?>[] clsArr = {Boolean.TYPE, Byte.TYPE, Short.TYPE, Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE, Boolean.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class, BigInteger.class, BigDecimal.class, String.class};
        do {
            primitiveClasses.add(clsArr[i]);
            i++;
        } while (i < 17);
    }

    public void setConfig(ParserConfig parserConfig) {
        this.config = parserConfig;
    }

    public void setDateFomrat(DateFormat dateFormat) {
        this.dateFormat = dateFormat;
    }

    public void setFieldTypeResolver(FieldTypeResolver fieldTypeResolver) {
        this.fieldTypeResolver = fieldTypeResolver;
    }

    public void setResolveStatus(int i) {
        this.resolveStatus = i;
    }

    public boolean isEnabled(Feature feature) {
        return this.lexer.isEnabled(feature);
    }

    public Object parseObject(Map map) {
        return parseObject(map, (Object) null);
    }

    public void setDateFormat(String str) {
        this.dateFormatPattern = str;
        this.dateFormat = null;
    }

    public final void parseArray(Collection collection) {
        parseArray(collection, (Object) null);
    }

    public <T> T parseObject(Type type) {
        return (T) parseObject(type, (Object) null);
    }

    public void setContext(ParseContext parseContext) {
        if (this.lexer.isEnabled(Feature.DisableCircularReferenceDetect)) {
            return;
        }
        this.context = parseContext;
    }

    public DefaultJSONParser(String str) {
        this(str, ParserConfig.getGlobalInstance(), JSON.DEFAULT_PARSER_FEATURE);
    }

    public void addResolveTask(ResolveTask resolveTask) {
        if (this.resolveTaskList == null) {
            this.resolveTaskList = new ArrayList(2);
        }
        this.resolveTaskList.add(resolveTask);
    }

    public Object getObject(String str) {
        for (int i = 0; i < this.contextArrayIndex; i++) {
            if (str.equals(this.contextArray[i].toString())) {
                return this.contextArray[i].object;
            }
        }
        return null;
    }

    public <T> List<T> parseArray(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        parseArray((Class<?>) cls, (Collection) arrayList);
        return arrayList;
    }

    public <T> T parseObject(Class<T> cls) {
        return (T) parseObject(cls, (Object) null);
    }

    private void addContext(ParseContext parseContext) {
        int i = this.contextArrayIndex;
        this.contextArrayIndex = i + 1;
        ParseContext[] parseContextArr = this.contextArray;
        if (parseContextArr == null) {
            this.contextArray = new ParseContext[8];
        } else if (i >= parseContextArr.length) {
            ParseContext[] parseContextArr2 = new ParseContext[(parseContextArr.length * 3) / 2];
            System.arraycopy(parseContextArr, 0, parseContextArr2, 0, parseContextArr.length);
            this.contextArray = parseContextArr2;
        }
        this.contextArray[i] = parseContext;
    }

    public final void accept(int i) {
        JSONLexer jSONLexer = this.lexer;
        if (jSONLexer.token() == i) {
            jSONLexer.nextToken();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syntax error, expect ");
        sb.append(JSONToken.name(i));
        sb.append(", actual ");
        sb.append(JSONToken.name(jSONLexer.token()));
        throw new JSONException(StringBuilderCache.release(sb));
    }

    public void acceptType(String str) {
        JSONLexer jSONLexer = this.lexer;
        jSONLexer.nextTokenWithColon();
        if (jSONLexer.token() == 4) {
            if (str.equals(jSONLexer.stringVal())) {
                jSONLexer.nextToken();
                if (jSONLexer.token() == 16) {
                    jSONLexer.nextToken();
                    return;
                }
                return;
            }
            throw new JSONException("type not match error");
        }
        throw new JSONException("type not match error");
    }

    public void checkListResolve(Collection collection) {
        if (this.resolveStatus == 1) {
            if (collection instanceof List) {
                int size = collection.size() - 1;
                ResolveTask lastResolveTask = getLastResolveTask();
                lastResolveTask.fieldDeserializer = new ResolveFieldDeserializer(this, (List) collection, size);
                lastResolveTask.ownerContext = this.context;
                setResolveStatus(0);
                return;
            }
            ResolveTask lastResolveTask2 = getLastResolveTask();
            lastResolveTask2.fieldDeserializer = new ResolveFieldDeserializer(collection);
            lastResolveTask2.ownerContext = this.context;
            setResolveStatus(0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0022, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object resolveReference(java.lang.String r5) {
        /*
            r4 = this;
            com.alibaba.fastjson.parser.ParseContext[] r0 = r4.contextArray
            r3 = 0
            if (r0 != 0) goto L6
            return r3
        L6:
            r2 = 0
        L7:
            com.alibaba.fastjson.parser.ParseContext[] r1 = r4.contextArray
            int r0 = r1.length
            if (r2 >= r0) goto L22
            int r0 = r4.contextArrayIndex
            if (r2 >= r0) goto L22
            r1 = r1[r2]
            java.lang.String r0 = r1.toString()
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r1.object
            return r0
        L1f:
            int r2 = r2 + 1
            goto L7
        L22:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.DefaultJSONParser.resolveReference(java.lang.String):java.lang.Object");
    }

    public void throwException(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syntax error, expect ");
        sb.append(JSONToken.name(i));
        sb.append(", actual ");
        sb.append(JSONToken.name(this.lexer.token()));
        throw new JSONException(StringBuilderCache.release(sb));
    }

    public void handleResovleTask(Object obj) {
        Object obj2;
        Object objEval;
        FieldInfo fieldInfo;
        List<ResolveTask> list = this.resolveTaskList;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ResolveTask resolveTask = this.resolveTaskList.get(i);
            String str = resolveTask.referenceValue;
            ParseContext parseContext = resolveTask.ownerContext;
            if (parseContext != null) {
                obj2 = parseContext.object;
            } else {
                obj2 = null;
            }
            if (str.startsWith("$")) {
                objEval = getObject(str);
                if (objEval == null) {
                    try {
                        objEval = JSONPath.eval(obj, str);
                    } catch (JSONPathException unused) {
                    }
                }
            } else {
                objEval = resolveTask.context.object;
            }
            FieldDeserializer fieldDeserializer = resolveTask.fieldDeserializer;
            if (fieldDeserializer != null) {
                if (objEval != null && objEval.getClass() == JSONObject.class && (fieldInfo = fieldDeserializer.fieldInfo) != null && !Map.class.isAssignableFrom(fieldInfo.fieldClass)) {
                    objEval = JSONPath.eval(this.contextArray[0].object, str);
                }
                fieldDeserializer.setValue(obj2, objEval);
            }
        }
    }

    public DefaultJSONParser(JSONLexer jSONLexer) {
        this(jSONLexer, ParserConfig.getGlobalInstance());
    }

    public Object parseArrayWithType(Type type) {
        if (this.lexer.token() == 8) {
            this.lexer.nextToken();
            return null;
        }
        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
        if (actualTypeArguments.length == 1) {
            Type type2 = actualTypeArguments[0];
            if (type2 instanceof Class) {
                ArrayList arrayList = new ArrayList();
                parseArray((Class<?>) type2, (Collection) arrayList);
                return arrayList;
            }
            if (type2 instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) type2;
                Type type3 = wildcardType.getUpperBounds()[0];
                if (Object.class.equals(type3)) {
                    if (wildcardType.getLowerBounds().length == 0) {
                        return parse();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("not support type : ");
                    sb.append(type);
                    throw new JSONException(StringBuilderCache.release(sb));
                }
                ArrayList arrayList2 = new ArrayList();
                parseArray((Class<?>) type3, (Collection) arrayList2);
                return arrayList2;
            }
            if (type2 instanceof TypeVariable) {
                TypeVariable typeVariable = (TypeVariable) type2;
                Type[] bounds = typeVariable.getBounds();
                if (bounds.length == 1) {
                    Type type4 = bounds[0];
                    if (type4 instanceof Class) {
                        ArrayList arrayList3 = new ArrayList();
                        parseArray((Class<?>) type4, (Collection) arrayList3);
                        return arrayList3;
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("not support : ");
                    sb2.append(typeVariable);
                    throw new JSONException(StringBuilderCache.release(sb2));
                }
            }
            if (type2 instanceof ParameterizedType) {
                ArrayList arrayList4 = new ArrayList();
                parseArray(type2, arrayList4);
                return arrayList4;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("TODO : ");
            sb3.append(type);
            throw new JSONException(StringBuilderCache.release(sb3));
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("not support type ");
        sb4.append(type);
        throw new JSONException(StringBuilderCache.release(sb4));
    }

    public Object parse(Object obj) {
        JSONLexer jSONLexer = this.lexer;
        int i = jSONLexer.token();
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 12) {
                        if (i != 14) {
                            if (i != 18) {
                                if (i != 26) {
                                    switch (i) {
                                        case 6:
                                            jSONLexer.nextToken();
                                            return Boolean.TRUE;
                                        case 7:
                                            jSONLexer.nextToken();
                                            return Boolean.FALSE;
                                        case 8:
                                            jSONLexer.nextToken();
                                            return null;
                                        case 9:
                                            jSONLexer.nextToken(18);
                                            if (jSONLexer.token() == 18) {
                                                jSONLexer.nextToken(10);
                                                accept(10);
                                                long jLongValue = jSONLexer.integerValue().longValue();
                                                accept(2);
                                                accept(11);
                                                return new Date(jLongValue);
                                            }
                                            throw new JSONException("syntax error");
                                        default:
                                            switch (i) {
                                                case 20:
                                                    if (jSONLexer.isBlankInput()) {
                                                        return null;
                                                    }
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("unterminated json string, ");
                                                    sb.append(jSONLexer.info());
                                                    throw new JSONException(StringBuilderCache.release(sb));
                                                case 21:
                                                    jSONLexer.nextToken();
                                                    HashSet hashSet = new HashSet();
                                                    parseArray(hashSet, obj);
                                                    return hashSet;
                                                case MotionEventCompat.AXIS_GAS /* 22 */:
                                                    jSONLexer.nextToken();
                                                    TreeSet treeSet = new TreeSet();
                                                    parseArray(treeSet, obj);
                                                    return treeSet;
                                                case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                                    jSONLexer.nextToken();
                                                    return null;
                                                default:
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("syntax error, ");
                                                    sb2.append(jSONLexer.info());
                                                    throw new JSONException(StringBuilderCache.release(sb2));
                                            }
                                    }
                                }
                                byte[] bArrBytesValue = jSONLexer.bytesValue();
                                jSONLexer.nextToken();
                                return bArrBytesValue;
                            }
                            if ("NaN".equals(jSONLexer.stringVal())) {
                                jSONLexer.nextToken();
                                return null;
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("syntax error, ");
                            sb3.append(jSONLexer.info());
                            throw new JSONException(StringBuilderCache.release(sb3));
                        }
                        JSONArray jSONArray = new JSONArray();
                        parseArray(jSONArray, obj);
                        if (jSONLexer.isEnabled(Feature.UseObjectArray)) {
                            return jSONArray.toArray();
                        }
                        return jSONArray;
                    }
                    return parseObject(new JSONObject(jSONLexer.isEnabled(Feature.OrderedField)), obj);
                }
                String strStringVal = jSONLexer.stringVal();
                jSONLexer.nextToken(16);
                if (jSONLexer.isEnabled(Feature.AllowISO8601DateFormat)) {
                    JSONScanner jSONScanner = new JSONScanner(strStringVal);
                    try {
                        if (jSONScanner.scanISO8601DateIfMatch()) {
                            return jSONScanner.getCalendar().getTime();
                        }
                    } finally {
                        jSONScanner.close();
                    }
                }
                return strStringVal;
            }
            Number numberDecimalValue = jSONLexer.decimalValue(jSONLexer.isEnabled(Feature.UseBigDecimal));
            jSONLexer.nextToken();
            return numberDecimalValue;
        }
        Number numberIntegerValue = jSONLexer.integerValue();
        jSONLexer.nextToken();
        return numberIntegerValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object[] parseArray(java.lang.reflect.Type[] r14) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.DefaultJSONParser.parseArray(java.lang.reflect.Type[]):java.lang.Object[]");
    }

    public void parseObject(Object obj) {
        JavaBeanDeserializer javaBeanDeserializer;
        FieldDeserializer fieldDeserializer;
        Object objDeserialze;
        Class<?> cls = obj.getClass();
        ObjectDeserializer deserializer = this.config.getDeserializer(cls);
        if (deserializer instanceof JavaBeanDeserializer) {
            javaBeanDeserializer = (JavaBeanDeserializer) deserializer;
        } else {
            javaBeanDeserializer = null;
        }
        if (this.lexer.token() != 12 && this.lexer.token() != 16) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("syntax error, expect {, actual ");
            sb.append(this.lexer.tokenName());
            throw new JSONException(StringBuilderCache.release(sb));
        }
        while (true) {
            String strScanSymbol = this.lexer.scanSymbol(this.symbolTable);
            if (strScanSymbol == null) {
                if (this.lexer.token() == 13) {
                    this.lexer.nextToken(16);
                    return;
                } else if (this.lexer.token() != 16 || !this.lexer.isEnabled(Feature.AllowArbitraryCommas)) {
                }
            }
            if (javaBeanDeserializer != null && (fieldDeserializer = javaBeanDeserializer.getFieldDeserializer(strScanSymbol)) != null) {
                FieldInfo fieldInfo = fieldDeserializer.fieldInfo;
                Class<?> cls2 = fieldInfo.fieldClass;
                Type type = fieldInfo.fieldType;
                if (cls2 == Integer.TYPE) {
                    this.lexer.nextTokenWithColon(2);
                    objDeserialze = IntegerCodec.instance.deserialze(this, type, null);
                } else if (cls2 == String.class) {
                    this.lexer.nextTokenWithColon(4);
                    objDeserialze = StringCodec.deserialze(this);
                } else if (cls2 == Long.TYPE) {
                    this.lexer.nextTokenWithColon(2);
                    objDeserialze = LongCodec.instance.deserialze(this, type, null);
                } else {
                    ObjectDeserializer deserializer2 = this.config.getDeserializer(cls2, type);
                    this.lexer.nextTokenWithColon(deserializer2.getFastMatchToken());
                    objDeserialze = deserializer2.deserialze(this, type, null);
                }
                fieldDeserializer.setValue(obj, objDeserialze);
                if (this.lexer.token() != 16 && this.lexer.token() == 13) {
                    this.lexer.nextToken(16);
                    return;
                }
            } else if (this.lexer.isEnabled(Feature.IgnoreNotMatch)) {
                this.lexer.nextTokenWithColon();
                parse();
                if (this.lexer.token() == 13) {
                    this.lexer.nextToken();
                    return;
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setter not found, class ");
                sb2.append(cls.getName());
                sb2.append(", property ");
                sb2.append(strScanSymbol);
                throw new JSONException(StringBuilderCache.release(sb2));
            }
        }
    }

    public void parseArray(Class<?> cls, Collection collection) {
        parseArray((Type) cls, collection);
    }

    public static class ResolveTask {
        public final ParseContext context;
        public FieldDeserializer fieldDeserializer;
        public ParseContext ownerContext;
        public final String referenceValue;

        public ResolveTask(ParseContext parseContext, String str) {
            this.context = parseContext;
            this.referenceValue = str;
        }
    }

    public DefaultJSONParser(JSONLexer jSONLexer, ParserConfig parserConfig) {
        this((Object) null, jSONLexer, parserConfig);
    }

    public void config(Feature feature, boolean z) {
        this.lexer.config(feature, z);
    }

    public void parseArray(Type type, Collection collection) {
        parseArray(type, collection, null);
    }

    public DefaultJSONParser(String str, ParserConfig parserConfig) {
        this(str, new JSONScanner(str, JSON.DEFAULT_PARSER_FEATURE), parserConfig);
    }

    public final void accept(int i, int i2) {
        JSONLexer jSONLexer = this.lexer;
        if (jSONLexer.token() == i) {
            jSONLexer.nextToken(i2);
        } else {
            throwException(i);
        }
    }

    public void checkMapResolve(Map map, Object obj) {
        if (this.resolveStatus == 1) {
            ResolveFieldDeserializer resolveFieldDeserializer = new ResolveFieldDeserializer(map, obj);
            ResolveTask lastResolveTask = getLastResolveTask();
            lastResolveTask.fieldDeserializer = resolveFieldDeserializer;
            lastResolveTask.ownerContext = this.context;
            setResolveStatus(0);
        }
    }

    public ParseContext setContext(Object obj, Object obj2) {
        if (this.lexer.isEnabled(Feature.DisableCircularReferenceDetect)) {
            return null;
        }
        return setContext(this.context, obj, obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void parseExtra(java.lang.Object r4, java.lang.String r5) {
        /*
            r3 = this;
            com.alibaba.fastjson.parser.JSONLexer r0 = r3.lexer
            r0.nextTokenWithColon()
            java.util.List<com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider> r0 = r3.extraTypeProviders
            r2 = 0
            if (r0 == 0) goto L26
            java.util.Iterator r1 = r0.iterator()
        Le:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r1.next()
            com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider r0 = (com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider) r0
            java.lang.reflect.Type r2 = r0.getExtraType(r4, r5)
            goto Le
        L1f:
            if (r2 == 0) goto L26
            java.lang.Object r2 = r3.parseObject(r2)
            goto L2a
        L26:
            java.lang.Object r2 = r3.parse()
        L2a:
            boolean r0 = r4 instanceof com.alibaba.fastjson.parser.deserializer.ExtraProcessable
            if (r0 == 0) goto L34
            com.alibaba.fastjson.parser.deserializer.ExtraProcessable r4 = (com.alibaba.fastjson.parser.deserializer.ExtraProcessable) r4
            r4.processExtra(r5, r2)
            return
        L34:
            java.util.List<com.alibaba.fastjson.parser.deserializer.ExtraProcessor> r0 = r3.extraProcessors
            if (r0 == 0) goto L4c
            java.util.Iterator r1 = r0.iterator()
        L3c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r1.next()
            com.alibaba.fastjson.parser.deserializer.ExtraProcessor r0 = (com.alibaba.fastjson.parser.deserializer.ExtraProcessor) r0
            r0.processExtra(r4, r5, r2)
            goto L3c
        L4c:
            int r1 = r3.resolveStatus
            r0 = 1
            if (r1 != r0) goto L54
            r0 = 0
            r3.resolveStatus = r0
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.DefaultJSONParser.parseExtra(java.lang.Object, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T parseObject(Type type, Object obj) {
        int i = this.lexer.token();
        if (i == 8) {
            this.lexer.nextToken();
            return null;
        }
        if (i == 4) {
            if (type == byte[].class) {
                T t2 = (T) this.lexer.bytesValue();
                this.lexer.nextToken();
                return t2;
            }
            if (type == char[].class) {
                String strStringVal = this.lexer.stringVal();
                this.lexer.nextToken();
                return (T) strStringVal.toCharArray();
            }
        }
        ObjectDeserializer deserializer = this.config.getDeserializer(type);
        try {
            if (deserializer.getClass() == JavaBeanDeserializer.class) {
                if (this.lexer.token() != 12 && this.lexer.token() != 14) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("syntax error,except start with { or [,but actually start with ");
                    sb.append(this.lexer.tokenName());
                    throw new JSONException(StringBuilderCache.release(sb));
                }
                return (T) ((JavaBeanDeserializer) deserializer).deserialze(this, type, obj, 0);
            }
            return (T) deserializer.deserialze(this, type, obj);
        } catch (JSONException e) {
            throw e;
        } catch (Throwable th) {
            throw new JSONException(th.getMessage(), th);
        }
    }

    public Object parse(PropertyProcessable propertyProcessable, Object obj) {
        String strScanSymbolUnQuoted;
        int i = 0;
        if (this.lexer.token() != 12) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("syntax error, expect {, actual ");
            sb.append(this.lexer.tokenName());
            String strRelease = StringBuilderCache.release(sb);
            if (obj instanceof String) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(", fieldName ");
                String strRelease2 = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease2);
                sb3.append(obj);
                strRelease = StringBuilderCache.release(sb3);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append(", ");
            String strRelease3 = StringBuilderCache.release(sb4);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease3);
            sb5.append(this.lexer.info());
            String strRelease4 = StringBuilderCache.release(sb5);
            JSONArray jSONArray = new JSONArray();
            parseArray(jSONArray, obj);
            if (jSONArray.size() == 1) {
                Object obj2 = jSONArray.get(0);
                if (obj2 instanceof JSONObject) {
                    return obj2;
                }
            }
            throw new JSONException(strRelease4);
        }
        ParseContext parseContext = this.context;
        while (true) {
            try {
                this.lexer.skipWhitespace();
                char current = this.lexer.getCurrent();
                if (this.lexer.isEnabled(Feature.AllowArbitraryCommas)) {
                    while (current == ',') {
                        this.lexer.next();
                        this.lexer.skipWhitespace();
                        current = this.lexer.getCurrent();
                    }
                }
                if (current == '\"') {
                    strScanSymbolUnQuoted = this.lexer.scanSymbol(this.symbolTable, '\"');
                    this.lexer.skipWhitespace();
                    if (this.lexer.getCurrent() != ':') {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("expect ':' at ");
                        sb6.append(this.lexer.pos());
                        throw new JSONException(StringBuilderCache.release(sb6));
                    }
                } else if (current != '}') {
                    if (current == '\'') {
                        if (this.lexer.isEnabled(Feature.AllowSingleQuotes)) {
                            strScanSymbolUnQuoted = this.lexer.scanSymbol(this.symbolTable, '\'');
                            this.lexer.skipWhitespace();
                            if (this.lexer.getCurrent() != ':') {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("expect ':' at ");
                                sb7.append(this.lexer.pos());
                                throw new JSONException(StringBuilderCache.release(sb7));
                            }
                        } else {
                            throw new JSONException("syntax error");
                        }
                    } else if (this.lexer.isEnabled(Feature.AllowUnQuotedFieldNames)) {
                        strScanSymbolUnQuoted = this.lexer.scanSymbolUnQuoted(this.symbolTable);
                        this.lexer.skipWhitespace();
                        char current2 = this.lexer.getCurrent();
                        if (current2 != ':') {
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("expect ':' at ");
                            sb8.append(this.lexer.pos());
                            sb8.append(", actual ");
                            sb8.append(current2);
                            throw new JSONException(StringBuilderCache.release(sb8));
                        }
                    } else {
                        throw new JSONException("syntax error");
                    }
                } else {
                    this.lexer.next();
                    this.lexer.resetStringPosition();
                    this.lexer.nextToken(16);
                    return propertyProcessable;
                }
                this.lexer.next();
                this.lexer.skipWhitespace();
                this.lexer.getCurrent();
                this.lexer.resetStringPosition();
                Object object = null;
                if (strScanSymbolUnQuoted == JSON.DEFAULT_TYPE_KEY && !this.lexer.isEnabled(Feature.DisableSpecialKeyDetect)) {
                    Class<?> clsCheckAutoType = this.config.checkAutoType(this.lexer.scanSymbol(this.symbolTable, '\"'), null, this.lexer.getFeatures());
                    if (Map.class.isAssignableFrom(clsCheckAutoType)) {
                        this.lexer.nextToken(16);
                        if (this.lexer.token() == 13) {
                            this.lexer.nextToken(16);
                            return propertyProcessable;
                        }
                    } else {
                        ObjectDeserializer deserializer = this.config.getDeserializer(clsCheckAutoType);
                        this.lexer.nextToken(16);
                        setResolveStatus(2);
                        if (parseContext != null && !(obj instanceof Integer)) {
                            popContext();
                        }
                        return (Map) deserializer.deserialze(this, clsCheckAutoType, obj);
                    }
                } else {
                    this.lexer.nextToken();
                    if (i != 0) {
                        setContext(parseContext);
                    }
                    Type type = propertyProcessable.getType(strScanSymbolUnQuoted);
                    if (this.lexer.token() == 8) {
                        this.lexer.nextToken();
                    } else {
                        object = parseObject(type, strScanSymbolUnQuoted);
                    }
                    propertyProcessable.apply(strScanSymbolUnQuoted, object);
                    setContext(parseContext, object, strScanSymbolUnQuoted);
                    setContext(parseContext);
                    int i2 = this.lexer.token();
                    if (i2 == 20 || i2 == 15) {
                        break;
                    }
                    if (i2 == 13) {
                        this.lexer.nextToken();
                        return propertyProcessable;
                    }
                }
                i++;
            } finally {
                setContext(parseContext);
            }
        }
        return propertyProcessable;
    }

    public final void parseArray(Collection collection, Object obj) {
        Object object;
        Number numberDecimalValue;
        JSONLexer jSONLexer = this.lexer;
        if (jSONLexer.token() == 21 || jSONLexer.token() == 22) {
            jSONLexer.nextToken();
        }
        if (jSONLexer.token() == 14) {
            jSONLexer.nextToken(4);
            ParseContext parseContext = this.context;
            setContext(collection, obj);
            int i = 0;
            while (true) {
                try {
                    if (jSONLexer.isEnabled(Feature.AllowArbitraryCommas)) {
                        while (jSONLexer.token() == 16) {
                            jSONLexer.nextToken();
                        }
                    }
                    int i2 = jSONLexer.token();
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                if (i2 != 6) {
                                    if (i2 != 7) {
                                        object = null;
                                        object = null;
                                        if (i2 != 8) {
                                            if (i2 != 12) {
                                                if (i2 != 20) {
                                                    if (i2 != 23) {
                                                        if (i2 != 14) {
                                                            if (i2 != 15) {
                                                                object = parse();
                                                            } else {
                                                                jSONLexer.nextToken(16);
                                                                return;
                                                            }
                                                        } else {
                                                            JSONArray jSONArray = new JSONArray();
                                                            parseArray(jSONArray, Integer.valueOf(i));
                                                            object = jSONArray;
                                                            if (jSONLexer.isEnabled(Feature.UseObjectArray)) {
                                                                object = jSONArray.toArray();
                                                            }
                                                        }
                                                    } else {
                                                        jSONLexer.nextToken(4);
                                                    }
                                                } else {
                                                    throw new JSONException("unclosed jsonArray");
                                                }
                                            } else {
                                                object = parseObject(new JSONObject(jSONLexer.isEnabled(Feature.OrderedField)), Integer.valueOf(i));
                                            }
                                        } else {
                                            jSONLexer.nextToken(4);
                                        }
                                    } else {
                                        Boolean bool = Boolean.FALSE;
                                        jSONLexer.nextToken(16);
                                        object = bool;
                                    }
                                } else {
                                    Boolean bool2 = Boolean.TRUE;
                                    jSONLexer.nextToken(16);
                                    object = bool2;
                                }
                            } else {
                                String strStringVal = jSONLexer.stringVal();
                                jSONLexer.nextToken(16);
                                object = strStringVal;
                                if (jSONLexer.isEnabled(Feature.AllowISO8601DateFormat)) {
                                    JSONScanner jSONScanner = new JSONScanner(strStringVal);
                                    Object time = strStringVal;
                                    if (jSONScanner.scanISO8601DateIfMatch()) {
                                        time = jSONScanner.getCalendar().getTime();
                                    }
                                    jSONScanner.close();
                                    object = time;
                                }
                            }
                        } else {
                            if (jSONLexer.isEnabled(Feature.UseBigDecimal)) {
                                numberDecimalValue = jSONLexer.decimalValue(true);
                            } else {
                                numberDecimalValue = jSONLexer.decimalValue(false);
                            }
                            jSONLexer.nextToken(16);
                            object = numberDecimalValue;
                        }
                    } else {
                        Number numberIntegerValue = jSONLexer.integerValue();
                        jSONLexer.nextToken(16);
                        object = numberIntegerValue;
                    }
                    collection.add(object);
                    checkListResolve(collection);
                    if (jSONLexer.token() == 16) {
                        jSONLexer.nextToken(4);
                    }
                    i++;
                } finally {
                    setContext(parseContext);
                }
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("syntax error, expect [, actual ");
            sb.append(JSONToken.name(jSONLexer.token()));
            sb.append(", pos ");
            sb.append(jSONLexer.pos());
            sb.append(", fieldName ");
            sb.append(obj);
            throw new JSONException(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:249:0x0447, code lost:
    
        r5.nextToken(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0452, code lost:
    
        if (r5.token() != 13) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x0454, code lost:
    
        r5.nextToken(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x045f, code lost:
    
        if ((r17.config.getDeserializer(r6) instanceof com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer) == false) goto L255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x0461, code lost:
    
        r10 = com.alibaba.fastjson.util.TypeUtils.cast((java.lang.Object) r18, (java.lang.Class<java.lang.Object>) r6, r17.config);
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x0467, code lost:
    
        if (r10 != null) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x046b, code lost:
    
        if (r6 != java.lang.Cloneable.class) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x046d, code lost:
    
        r10 = new java.util.HashMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0479, code lost:
    
        if ("java.util.Collections$EmptyMap".equals(r1) == false) goto L262;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x047b, code lost:
    
        r10 = java.util.Collections.emptyMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0486, code lost:
    
        if ("java.util.Collections$UnmodifiableMap".equals(r1) == false) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0488, code lost:
    
        r10 = java.util.Collections.unmodifiableMap(new java.util.HashMap());
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0492, code lost:
    
        r10 = r6.newInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x0499, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x049a, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x04a2, code lost:
    
        throw new com.alibaba.fastjson.JSONException("create instance error", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x04a3, code lost:
    
        setResolveStatus(2);
        r1 = r17.context;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x04a9, code lost:
    
        if (r1 == null) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x04ab, code lost:
    
        if (r19 == null) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x04af, code lost:
    
        if ((r19 instanceof java.lang.Integer) != false) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x04b5, code lost:
    
        if ((r1.fieldName instanceof java.lang.Integer) != false) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x04b7, code lost:
    
        popContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x04be, code lost:
    
        if (r18.size() <= 0) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x04c0, code lost:
    
        r1 = com.alibaba.fastjson.util.TypeUtils.cast((java.lang.Object) r18, (java.lang.Class<java.lang.Object>) r6, r17.config);
        setResolveStatus(0);
        parseObject(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x04d0, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x04d1, code lost:
    
        r2 = r17.config.getDeserializer(r6);
        r1 = r2.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x04e1, code lost:
    
        if (com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer.class.isAssignableFrom(r1) == false) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x04e5, code lost:
    
        if (r1 == com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer.class) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x04e9, code lost:
    
        if (r1 == com.alibaba.fastjson.parser.deserializer.ThrowableDeserializer.class) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x04eb, code lost:
    
        setResolveStatus(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x04f6, code lost:
    
        if ((r2 instanceof com.alibaba.fastjson.parser.deserializer.MapDeserializer) == false) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x04f8, code lost:
    
        setResolveStatus(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0500, code lost:
    
        return r2.deserialze(r17, r6, r19);
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0251 A[Catch: all -> 0x0625, TryCatch #1 {all -> 0x0625, blocks: (B:23:0x006e, B:25:0x0072, B:28:0x007d, B:31:0x0090, B:34:0x00aa, B:36:0x00b9, B:37:0x00d6, B:86:0x01b2, B:87:0x01b8, B:89:0x01c3, B:91:0x01cb, B:94:0x01dd, B:96:0x01eb, B:110:0x021a, B:249:0x0447, B:251:0x0454, B:252:0x0457, B:254:0x0461, B:258:0x046d, B:259:0x0473, B:261:0x047b, B:262:0x0480, B:264:0x0488, B:265:0x0492, B:269:0x049b, B:270:0x04a2, B:271:0x04a3, B:274:0x04ad, B:276:0x04b1, B:278:0x04b7, B:279:0x04ba, B:281:0x04c0, B:284:0x04d1, B:290:0x04eb, B:291:0x04ef, B:292:0x04f4, B:294:0x04f8, B:98:0x01f2, B:100:0x01f8, B:104:0x0204, B:107:0x020a, B:114:0x0227, B:116:0x022f, B:118:0x0239, B:120:0x024a, B:297:0x0501, B:299:0x0509, B:301:0x050d, B:303:0x0513, B:305:0x0517, B:307:0x051b, B:308:0x051d, B:310:0x0525, B:329:0x0571, B:330:0x058a, B:311:0x0529, B:313:0x0531, B:315:0x0535, B:316:0x0541, B:319:0x054a, B:322:0x0550, B:324:0x0554, B:325:0x0560, B:331:0x058b, B:332:0x05a8, B:122:0x0251, B:124:0x0255, B:126:0x0259, B:129:0x025f, B:133:0x0268, B:139:0x027a, B:141:0x0289, B:143:0x0294, B:144:0x029c, B:145:0x029f, B:227:0x03fc, B:229:0x0407, B:343:0x05d3, B:346:0x05e3, B:347:0x0600, B:223:0x03eb, B:225:0x03f5, B:226:0x03f9, B:230:0x040c, B:154:0x02b4, B:156:0x02be, B:158:0x02c3, B:159:0x02c6, B:161:0x02d1, B:162:0x02d5, B:164:0x02e0, B:165:0x02e5, B:167:0x02ed, B:168:0x02f2, B:171:0x02f7, B:173:0x02fc, B:177:0x0307, B:179:0x030f, B:181:0x0324, B:187:0x0346, B:188:0x034a, B:193:0x0353, B:194:0x0357, B:196:0x035f, B:199:0x036f, B:202:0x0377, B:204:0x037b, B:205:0x0382, B:207:0x0387, B:208:0x038a, B:210:0x0392, B:211:0x039a, B:214:0x03a4, B:215:0x03a9, B:337:0x05b1, B:338:0x05ca, B:182:0x032f, B:183:0x0336, B:216:0x03ae, B:218:0x03c0, B:219:0x03c5, B:221:0x03cd, B:222:0x03ea, B:231:0x0417, B:233:0x0422, B:235:0x0426, B:237:0x042a, B:240:0x0430, B:43:0x00e1, B:45:0x00e9, B:47:0x00f8, B:48:0x010f, B:245:0x043b, B:246:0x0440, B:70:0x016c, B:71:0x0172, B:73:0x0179, B:74:0x017d, B:80:0x0191, B:82:0x0197, B:83:0x01ae, B:79:0x018d, B:77:0x0186, B:348:0x0601, B:349:0x0618, B:63:0x012c, B:65:0x0134, B:67:0x0143, B:68:0x0162, B:247:0x0441, B:248:0x0446, B:69:0x0163, B:350:0x0619, B:351:0x061e, B:352:0x061f, B:353:0x0624), top: B:359:0x006e, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x036f A[Catch: all -> 0x0625, TryCatch #1 {all -> 0x0625, blocks: (B:23:0x006e, B:25:0x0072, B:28:0x007d, B:31:0x0090, B:34:0x00aa, B:36:0x00b9, B:37:0x00d6, B:86:0x01b2, B:87:0x01b8, B:89:0x01c3, B:91:0x01cb, B:94:0x01dd, B:96:0x01eb, B:110:0x021a, B:249:0x0447, B:251:0x0454, B:252:0x0457, B:254:0x0461, B:258:0x046d, B:259:0x0473, B:261:0x047b, B:262:0x0480, B:264:0x0488, B:265:0x0492, B:269:0x049b, B:270:0x04a2, B:271:0x04a3, B:274:0x04ad, B:276:0x04b1, B:278:0x04b7, B:279:0x04ba, B:281:0x04c0, B:284:0x04d1, B:290:0x04eb, B:291:0x04ef, B:292:0x04f4, B:294:0x04f8, B:98:0x01f2, B:100:0x01f8, B:104:0x0204, B:107:0x020a, B:114:0x0227, B:116:0x022f, B:118:0x0239, B:120:0x024a, B:297:0x0501, B:299:0x0509, B:301:0x050d, B:303:0x0513, B:305:0x0517, B:307:0x051b, B:308:0x051d, B:310:0x0525, B:329:0x0571, B:330:0x058a, B:311:0x0529, B:313:0x0531, B:315:0x0535, B:316:0x0541, B:319:0x054a, B:322:0x0550, B:324:0x0554, B:325:0x0560, B:331:0x058b, B:332:0x05a8, B:122:0x0251, B:124:0x0255, B:126:0x0259, B:129:0x025f, B:133:0x0268, B:139:0x027a, B:141:0x0289, B:143:0x0294, B:144:0x029c, B:145:0x029f, B:227:0x03fc, B:229:0x0407, B:343:0x05d3, B:346:0x05e3, B:347:0x0600, B:223:0x03eb, B:225:0x03f5, B:226:0x03f9, B:230:0x040c, B:154:0x02b4, B:156:0x02be, B:158:0x02c3, B:159:0x02c6, B:161:0x02d1, B:162:0x02d5, B:164:0x02e0, B:165:0x02e5, B:167:0x02ed, B:168:0x02f2, B:171:0x02f7, B:173:0x02fc, B:177:0x0307, B:179:0x030f, B:181:0x0324, B:187:0x0346, B:188:0x034a, B:193:0x0353, B:194:0x0357, B:196:0x035f, B:199:0x036f, B:202:0x0377, B:204:0x037b, B:205:0x0382, B:207:0x0387, B:208:0x038a, B:210:0x0392, B:211:0x039a, B:214:0x03a4, B:215:0x03a9, B:337:0x05b1, B:338:0x05ca, B:182:0x032f, B:183:0x0336, B:216:0x03ae, B:218:0x03c0, B:219:0x03c5, B:221:0x03cd, B:222:0x03ea, B:231:0x0417, B:233:0x0422, B:235:0x0426, B:237:0x042a, B:240:0x0430, B:43:0x00e1, B:45:0x00e9, B:47:0x00f8, B:48:0x010f, B:245:0x043b, B:246:0x0440, B:70:0x016c, B:71:0x0172, B:73:0x0179, B:74:0x017d, B:80:0x0191, B:82:0x0197, B:83:0x01ae, B:79:0x018d, B:77:0x0186, B:348:0x0601, B:349:0x0618, B:63:0x012c, B:65:0x0134, B:67:0x0143, B:68:0x0162, B:247:0x0441, B:248:0x0446, B:69:0x0163, B:350:0x0619, B:351:0x061e, B:352:0x061f, B:353:0x0624), top: B:359:0x006e, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x037b A[Catch: all -> 0x0625, TryCatch #1 {all -> 0x0625, blocks: (B:23:0x006e, B:25:0x0072, B:28:0x007d, B:31:0x0090, B:34:0x00aa, B:36:0x00b9, B:37:0x00d6, B:86:0x01b2, B:87:0x01b8, B:89:0x01c3, B:91:0x01cb, B:94:0x01dd, B:96:0x01eb, B:110:0x021a, B:249:0x0447, B:251:0x0454, B:252:0x0457, B:254:0x0461, B:258:0x046d, B:259:0x0473, B:261:0x047b, B:262:0x0480, B:264:0x0488, B:265:0x0492, B:269:0x049b, B:270:0x04a2, B:271:0x04a3, B:274:0x04ad, B:276:0x04b1, B:278:0x04b7, B:279:0x04ba, B:281:0x04c0, B:284:0x04d1, B:290:0x04eb, B:291:0x04ef, B:292:0x04f4, B:294:0x04f8, B:98:0x01f2, B:100:0x01f8, B:104:0x0204, B:107:0x020a, B:114:0x0227, B:116:0x022f, B:118:0x0239, B:120:0x024a, B:297:0x0501, B:299:0x0509, B:301:0x050d, B:303:0x0513, B:305:0x0517, B:307:0x051b, B:308:0x051d, B:310:0x0525, B:329:0x0571, B:330:0x058a, B:311:0x0529, B:313:0x0531, B:315:0x0535, B:316:0x0541, B:319:0x054a, B:322:0x0550, B:324:0x0554, B:325:0x0560, B:331:0x058b, B:332:0x05a8, B:122:0x0251, B:124:0x0255, B:126:0x0259, B:129:0x025f, B:133:0x0268, B:139:0x027a, B:141:0x0289, B:143:0x0294, B:144:0x029c, B:145:0x029f, B:227:0x03fc, B:229:0x0407, B:343:0x05d3, B:346:0x05e3, B:347:0x0600, B:223:0x03eb, B:225:0x03f5, B:226:0x03f9, B:230:0x040c, B:154:0x02b4, B:156:0x02be, B:158:0x02c3, B:159:0x02c6, B:161:0x02d1, B:162:0x02d5, B:164:0x02e0, B:165:0x02e5, B:167:0x02ed, B:168:0x02f2, B:171:0x02f7, B:173:0x02fc, B:177:0x0307, B:179:0x030f, B:181:0x0324, B:187:0x0346, B:188:0x034a, B:193:0x0353, B:194:0x0357, B:196:0x035f, B:199:0x036f, B:202:0x0377, B:204:0x037b, B:205:0x0382, B:207:0x0387, B:208:0x038a, B:210:0x0392, B:211:0x039a, B:214:0x03a4, B:215:0x03a9, B:337:0x05b1, B:338:0x05ca, B:182:0x032f, B:183:0x0336, B:216:0x03ae, B:218:0x03c0, B:219:0x03c5, B:221:0x03cd, B:222:0x03ea, B:231:0x0417, B:233:0x0422, B:235:0x0426, B:237:0x042a, B:240:0x0430, B:43:0x00e1, B:45:0x00e9, B:47:0x00f8, B:48:0x010f, B:245:0x043b, B:246:0x0440, B:70:0x016c, B:71:0x0172, B:73:0x0179, B:74:0x017d, B:80:0x0191, B:82:0x0197, B:83:0x01ae, B:79:0x018d, B:77:0x0186, B:348:0x0601, B:349:0x0618, B:63:0x012c, B:65:0x0134, B:67:0x0143, B:68:0x0162, B:247:0x0441, B:248:0x0446, B:69:0x0163, B:350:0x0619, B:351:0x061e, B:352:0x061f, B:353:0x0624), top: B:359:0x006e, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0387 A[Catch: all -> 0x0625, TryCatch #1 {all -> 0x0625, blocks: (B:23:0x006e, B:25:0x0072, B:28:0x007d, B:31:0x0090, B:34:0x00aa, B:36:0x00b9, B:37:0x00d6, B:86:0x01b2, B:87:0x01b8, B:89:0x01c3, B:91:0x01cb, B:94:0x01dd, B:96:0x01eb, B:110:0x021a, B:249:0x0447, B:251:0x0454, B:252:0x0457, B:254:0x0461, B:258:0x046d, B:259:0x0473, B:261:0x047b, B:262:0x0480, B:264:0x0488, B:265:0x0492, B:269:0x049b, B:270:0x04a2, B:271:0x04a3, B:274:0x04ad, B:276:0x04b1, B:278:0x04b7, B:279:0x04ba, B:281:0x04c0, B:284:0x04d1, B:290:0x04eb, B:291:0x04ef, B:292:0x04f4, B:294:0x04f8, B:98:0x01f2, B:100:0x01f8, B:104:0x0204, B:107:0x020a, B:114:0x0227, B:116:0x022f, B:118:0x0239, B:120:0x024a, B:297:0x0501, B:299:0x0509, B:301:0x050d, B:303:0x0513, B:305:0x0517, B:307:0x051b, B:308:0x051d, B:310:0x0525, B:329:0x0571, B:330:0x058a, B:311:0x0529, B:313:0x0531, B:315:0x0535, B:316:0x0541, B:319:0x054a, B:322:0x0550, B:324:0x0554, B:325:0x0560, B:331:0x058b, B:332:0x05a8, B:122:0x0251, B:124:0x0255, B:126:0x0259, B:129:0x025f, B:133:0x0268, B:139:0x027a, B:141:0x0289, B:143:0x0294, B:144:0x029c, B:145:0x029f, B:227:0x03fc, B:229:0x0407, B:343:0x05d3, B:346:0x05e3, B:347:0x0600, B:223:0x03eb, B:225:0x03f5, B:226:0x03f9, B:230:0x040c, B:154:0x02b4, B:156:0x02be, B:158:0x02c3, B:159:0x02c6, B:161:0x02d1, B:162:0x02d5, B:164:0x02e0, B:165:0x02e5, B:167:0x02ed, B:168:0x02f2, B:171:0x02f7, B:173:0x02fc, B:177:0x0307, B:179:0x030f, B:181:0x0324, B:187:0x0346, B:188:0x034a, B:193:0x0353, B:194:0x0357, B:196:0x035f, B:199:0x036f, B:202:0x0377, B:204:0x037b, B:205:0x0382, B:207:0x0387, B:208:0x038a, B:210:0x0392, B:211:0x039a, B:214:0x03a4, B:215:0x03a9, B:337:0x05b1, B:338:0x05ca, B:182:0x032f, B:183:0x0336, B:216:0x03ae, B:218:0x03c0, B:219:0x03c5, B:221:0x03cd, B:222:0x03ea, B:231:0x0417, B:233:0x0422, B:235:0x0426, B:237:0x042a, B:240:0x0430, B:43:0x00e1, B:45:0x00e9, B:47:0x00f8, B:48:0x010f, B:245:0x043b, B:246:0x0440, B:70:0x016c, B:71:0x0172, B:73:0x0179, B:74:0x017d, B:80:0x0191, B:82:0x0197, B:83:0x01ae, B:79:0x018d, B:77:0x0186, B:348:0x0601, B:349:0x0618, B:63:0x012c, B:65:0x0134, B:67:0x0143, B:68:0x0162, B:247:0x0441, B:248:0x0446, B:69:0x0163, B:350:0x0619, B:351:0x061e, B:352:0x061f, B:353:0x0624), top: B:359:0x006e, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x039a A[Catch: all -> 0x0625, TryCatch #1 {all -> 0x0625, blocks: (B:23:0x006e, B:25:0x0072, B:28:0x007d, B:31:0x0090, B:34:0x00aa, B:36:0x00b9, B:37:0x00d6, B:86:0x01b2, B:87:0x01b8, B:89:0x01c3, B:91:0x01cb, B:94:0x01dd, B:96:0x01eb, B:110:0x021a, B:249:0x0447, B:251:0x0454, B:252:0x0457, B:254:0x0461, B:258:0x046d, B:259:0x0473, B:261:0x047b, B:262:0x0480, B:264:0x0488, B:265:0x0492, B:269:0x049b, B:270:0x04a2, B:271:0x04a3, B:274:0x04ad, B:276:0x04b1, B:278:0x04b7, B:279:0x04ba, B:281:0x04c0, B:284:0x04d1, B:290:0x04eb, B:291:0x04ef, B:292:0x04f4, B:294:0x04f8, B:98:0x01f2, B:100:0x01f8, B:104:0x0204, B:107:0x020a, B:114:0x0227, B:116:0x022f, B:118:0x0239, B:120:0x024a, B:297:0x0501, B:299:0x0509, B:301:0x050d, B:303:0x0513, B:305:0x0517, B:307:0x051b, B:308:0x051d, B:310:0x0525, B:329:0x0571, B:330:0x058a, B:311:0x0529, B:313:0x0531, B:315:0x0535, B:316:0x0541, B:319:0x054a, B:322:0x0550, B:324:0x0554, B:325:0x0560, B:331:0x058b, B:332:0x05a8, B:122:0x0251, B:124:0x0255, B:126:0x0259, B:129:0x025f, B:133:0x0268, B:139:0x027a, B:141:0x0289, B:143:0x0294, B:144:0x029c, B:145:0x029f, B:227:0x03fc, B:229:0x0407, B:343:0x05d3, B:346:0x05e3, B:347:0x0600, B:223:0x03eb, B:225:0x03f5, B:226:0x03f9, B:230:0x040c, B:154:0x02b4, B:156:0x02be, B:158:0x02c3, B:159:0x02c6, B:161:0x02d1, B:162:0x02d5, B:164:0x02e0, B:165:0x02e5, B:167:0x02ed, B:168:0x02f2, B:171:0x02f7, B:173:0x02fc, B:177:0x0307, B:179:0x030f, B:181:0x0324, B:187:0x0346, B:188:0x034a, B:193:0x0353, B:194:0x0357, B:196:0x035f, B:199:0x036f, B:202:0x0377, B:204:0x037b, B:205:0x0382, B:207:0x0387, B:208:0x038a, B:210:0x0392, B:211:0x039a, B:214:0x03a4, B:215:0x03a9, B:337:0x05b1, B:338:0x05ca, B:182:0x032f, B:183:0x0336, B:216:0x03ae, B:218:0x03c0, B:219:0x03c5, B:221:0x03cd, B:222:0x03ea, B:231:0x0417, B:233:0x0422, B:235:0x0426, B:237:0x042a, B:240:0x0430, B:43:0x00e1, B:45:0x00e9, B:47:0x00f8, B:48:0x010f, B:245:0x043b, B:246:0x0440, B:70:0x016c, B:71:0x0172, B:73:0x0179, B:74:0x017d, B:80:0x0191, B:82:0x0197, B:83:0x01ae, B:79:0x018d, B:77:0x0186, B:348:0x0601, B:349:0x0618, B:63:0x012c, B:65:0x0134, B:67:0x0143, B:68:0x0162, B:247:0x0441, B:248:0x0446, B:69:0x0163, B:350:0x0619, B:351:0x061e, B:352:0x061f, B:353:0x0624), top: B:359:0x006e, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0407 A[Catch: all -> 0x0625, TryCatch #1 {all -> 0x0625, blocks: (B:23:0x006e, B:25:0x0072, B:28:0x007d, B:31:0x0090, B:34:0x00aa, B:36:0x00b9, B:37:0x00d6, B:86:0x01b2, B:87:0x01b8, B:89:0x01c3, B:91:0x01cb, B:94:0x01dd, B:96:0x01eb, B:110:0x021a, B:249:0x0447, B:251:0x0454, B:252:0x0457, B:254:0x0461, B:258:0x046d, B:259:0x0473, B:261:0x047b, B:262:0x0480, B:264:0x0488, B:265:0x0492, B:269:0x049b, B:270:0x04a2, B:271:0x04a3, B:274:0x04ad, B:276:0x04b1, B:278:0x04b7, B:279:0x04ba, B:281:0x04c0, B:284:0x04d1, B:290:0x04eb, B:291:0x04ef, B:292:0x04f4, B:294:0x04f8, B:98:0x01f2, B:100:0x01f8, B:104:0x0204, B:107:0x020a, B:114:0x0227, B:116:0x022f, B:118:0x0239, B:120:0x024a, B:297:0x0501, B:299:0x0509, B:301:0x050d, B:303:0x0513, B:305:0x0517, B:307:0x051b, B:308:0x051d, B:310:0x0525, B:329:0x0571, B:330:0x058a, B:311:0x0529, B:313:0x0531, B:315:0x0535, B:316:0x0541, B:319:0x054a, B:322:0x0550, B:324:0x0554, B:325:0x0560, B:331:0x058b, B:332:0x05a8, B:122:0x0251, B:124:0x0255, B:126:0x0259, B:129:0x025f, B:133:0x0268, B:139:0x027a, B:141:0x0289, B:143:0x0294, B:144:0x029c, B:145:0x029f, B:227:0x03fc, B:229:0x0407, B:343:0x05d3, B:346:0x05e3, B:347:0x0600, B:223:0x03eb, B:225:0x03f5, B:226:0x03f9, B:230:0x040c, B:154:0x02b4, B:156:0x02be, B:158:0x02c3, B:159:0x02c6, B:161:0x02d1, B:162:0x02d5, B:164:0x02e0, B:165:0x02e5, B:167:0x02ed, B:168:0x02f2, B:171:0x02f7, B:173:0x02fc, B:177:0x0307, B:179:0x030f, B:181:0x0324, B:187:0x0346, B:188:0x034a, B:193:0x0353, B:194:0x0357, B:196:0x035f, B:199:0x036f, B:202:0x0377, B:204:0x037b, B:205:0x0382, B:207:0x0387, B:208:0x038a, B:210:0x0392, B:211:0x039a, B:214:0x03a4, B:215:0x03a9, B:337:0x05b1, B:338:0x05ca, B:182:0x032f, B:183:0x0336, B:216:0x03ae, B:218:0x03c0, B:219:0x03c5, B:221:0x03cd, B:222:0x03ea, B:231:0x0417, B:233:0x0422, B:235:0x0426, B:237:0x042a, B:240:0x0430, B:43:0x00e1, B:45:0x00e9, B:47:0x00f8, B:48:0x010f, B:245:0x043b, B:246:0x0440, B:70:0x016c, B:71:0x0172, B:73:0x0179, B:74:0x017d, B:80:0x0191, B:82:0x0197, B:83:0x01ae, B:79:0x018d, B:77:0x0186, B:348:0x0601, B:349:0x0618, B:63:0x012c, B:65:0x0134, B:67:0x0143, B:68:0x0162, B:247:0x0441, B:248:0x0446, B:69:0x0163, B:350:0x0619, B:351:0x061e, B:352:0x061f, B:353:0x0624), top: B:359:0x006e, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x05cf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:383:0x027a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0392 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b2 A[Catch: all -> 0x0625, TryCatch #1 {all -> 0x0625, blocks: (B:23:0x006e, B:25:0x0072, B:28:0x007d, B:31:0x0090, B:34:0x00aa, B:36:0x00b9, B:37:0x00d6, B:86:0x01b2, B:87:0x01b8, B:89:0x01c3, B:91:0x01cb, B:94:0x01dd, B:96:0x01eb, B:110:0x021a, B:249:0x0447, B:251:0x0454, B:252:0x0457, B:254:0x0461, B:258:0x046d, B:259:0x0473, B:261:0x047b, B:262:0x0480, B:264:0x0488, B:265:0x0492, B:269:0x049b, B:270:0x04a2, B:271:0x04a3, B:274:0x04ad, B:276:0x04b1, B:278:0x04b7, B:279:0x04ba, B:281:0x04c0, B:284:0x04d1, B:290:0x04eb, B:291:0x04ef, B:292:0x04f4, B:294:0x04f8, B:98:0x01f2, B:100:0x01f8, B:104:0x0204, B:107:0x020a, B:114:0x0227, B:116:0x022f, B:118:0x0239, B:120:0x024a, B:297:0x0501, B:299:0x0509, B:301:0x050d, B:303:0x0513, B:305:0x0517, B:307:0x051b, B:308:0x051d, B:310:0x0525, B:329:0x0571, B:330:0x058a, B:311:0x0529, B:313:0x0531, B:315:0x0535, B:316:0x0541, B:319:0x054a, B:322:0x0550, B:324:0x0554, B:325:0x0560, B:331:0x058b, B:332:0x05a8, B:122:0x0251, B:124:0x0255, B:126:0x0259, B:129:0x025f, B:133:0x0268, B:139:0x027a, B:141:0x0289, B:143:0x0294, B:144:0x029c, B:145:0x029f, B:227:0x03fc, B:229:0x0407, B:343:0x05d3, B:346:0x05e3, B:347:0x0600, B:223:0x03eb, B:225:0x03f5, B:226:0x03f9, B:230:0x040c, B:154:0x02b4, B:156:0x02be, B:158:0x02c3, B:159:0x02c6, B:161:0x02d1, B:162:0x02d5, B:164:0x02e0, B:165:0x02e5, B:167:0x02ed, B:168:0x02f2, B:171:0x02f7, B:173:0x02fc, B:177:0x0307, B:179:0x030f, B:181:0x0324, B:187:0x0346, B:188:0x034a, B:193:0x0353, B:194:0x0357, B:196:0x035f, B:199:0x036f, B:202:0x0377, B:204:0x037b, B:205:0x0382, B:207:0x0387, B:208:0x038a, B:210:0x0392, B:211:0x039a, B:214:0x03a4, B:215:0x03a9, B:337:0x05b1, B:338:0x05ca, B:182:0x032f, B:183:0x0336, B:216:0x03ae, B:218:0x03c0, B:219:0x03c5, B:221:0x03cd, B:222:0x03ea, B:231:0x0417, B:233:0x0422, B:235:0x0426, B:237:0x042a, B:240:0x0430, B:43:0x00e1, B:45:0x00e9, B:47:0x00f8, B:48:0x010f, B:245:0x043b, B:246:0x0440, B:70:0x016c, B:71:0x0172, B:73:0x0179, B:74:0x017d, B:80:0x0191, B:82:0x0197, B:83:0x01ae, B:79:0x018d, B:77:0x0186, B:348:0x0601, B:349:0x0618, B:63:0x012c, B:65:0x0134, B:67:0x0143, B:68:0x0162, B:247:0x0441, B:248:0x0446, B:69:0x0163, B:350:0x0619, B:351:0x061e, B:352:0x061f, B:353:0x0624), top: B:359:0x006e, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object parseObject(java.util.Map r18, java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 1578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.DefaultJSONParser.parseObject(java.util.Map, java.lang.Object):java.lang.Object");
    }

    public DefaultJSONParser(String str, ParserConfig parserConfig, int i) {
        this(str, new JSONScanner(str, i), parserConfig);
    }

    public ParseContext setContext(ParseContext parseContext, Object obj, Object obj2) {
        if (this.lexer.isEnabled(Feature.DisableCircularReferenceDetect)) {
            return null;
        }
        ParseContext parseContext2 = new ParseContext(parseContext, obj, obj2);
        this.context = parseContext2;
        addContext(parseContext2);
        return this.context;
    }

    public DefaultJSONParser(Object obj, JSONLexer jSONLexer, ParserConfig parserConfig) {
        this.dateFormatPattern = JSON.DEFFAULT_DATE_FORMAT;
        this.lexer = jSONLexer;
        this.input = obj;
        this.config = parserConfig;
        this.symbolTable = parserConfig.symbolTable;
        char current = jSONLexer.getCurrent();
        if (current == '{') {
            jSONLexer.next();
            ((JSONLexerBase) jSONLexer).token = 12;
        } else if (current == '[') {
            jSONLexer.next();
            ((JSONLexerBase) jSONLexer).token = 14;
        } else {
            jSONLexer.nextToken();
        }
    }

    public void parseArray(Type type, Collection collection, Object obj) {
        ObjectDeserializer deserializer;
        int i = this.lexer.token();
        if (i == 21 || i == 22) {
            this.lexer.nextToken();
            i = this.lexer.token();
        }
        if (i == 14) {
            if (Integer.TYPE == type) {
                deserializer = IntegerCodec.instance;
                this.lexer.nextToken(2);
            } else if (String.class == type) {
                deserializer = StringCodec.instance;
                this.lexer.nextToken(4);
            } else {
                deserializer = this.config.getDeserializer(type);
                this.lexer.nextToken(deserializer.getFastMatchToken());
            }
            ParseContext parseContext = this.context;
            setContext(collection, obj);
            int i2 = 0;
            while (true) {
                try {
                    if (this.lexer.isEnabled(Feature.AllowArbitraryCommas)) {
                        while (this.lexer.token() == 16) {
                            this.lexer.nextToken();
                        }
                    }
                    if (this.lexer.token() != 15) {
                        Object objDeserialze = null;
                        if (Integer.TYPE == type) {
                            collection.add(IntegerCodec.instance.deserialze(this, null, null));
                        } else if (String.class == type) {
                            if (this.lexer.token() == 4) {
                                objDeserialze = this.lexer.stringVal();
                                this.lexer.nextToken(16);
                            } else {
                                Object obj2 = parse();
                                if (obj2 != null) {
                                    objDeserialze = obj2.toString();
                                }
                            }
                            collection.add(objDeserialze);
                        } else {
                            if (this.lexer.token() == 8) {
                                this.lexer.nextToken();
                            } else {
                                objDeserialze = deserializer.deserialze(this, type, Integer.valueOf(i2));
                            }
                            collection.add(objDeserialze);
                            checkListResolve(collection);
                        }
                        if (this.lexer.token() == 16) {
                            this.lexer.nextToken(deserializer.getFastMatchToken());
                        }
                        i2++;
                    } else {
                        setContext(parseContext);
                        this.lexer.nextToken(16);
                        return;
                    }
                } catch (Throwable th) {
                    setContext(parseContext);
                    throw th;
                }
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("expect '[', but ");
            sb.append(JSONToken.name(i));
            sb.append(", ");
            sb.append(this.lexer.info());
            throw new JSONException(StringBuilderCache.release(sb));
        }
    }

    public DefaultJSONParser(char[] cArr, int i, ParserConfig parserConfig, int i2) {
        this(cArr, new JSONScanner(cArr, i, i2), parserConfig);
    }
}
