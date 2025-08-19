package com.alibaba.fastjson.support.spring;

import com.GlobalProxyLancet;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.serializer.SerializeFilter;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.support.config.FastJsonConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.nio.charset.Charset;
import org.springframework.core.ResolvableType;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.MediaType;
import org.springframework.http.converter.AbstractHttpMessageConverter;
import org.springframework.http.converter.GenericHttpMessageConverter;
import org.springframework.http.converter.HttpMessageNotReadableException;

/* loaded from: classes49.dex */
public class FastJsonHttpMessageConverter extends AbstractHttpMessageConverter implements GenericHttpMessageConverter {
    public static final MediaType APPLICATION_JAVASCRIPT = new MediaType("application", "javascript");
    public String dateFormat;
    public FastJsonConfig fastJsonConfig;
    public SerializerFeature[] features;
    public SerializeFilter[] filters;

    public boolean supports(Class<?> cls) {
        return true;
    }

    /* loaded from: classes46.dex */
    public static class Spring4TypeResolvableHelper {
        public static boolean hasClazzResolvableType;

        public static boolean isSupport() {
            return hasClazzResolvableType;
        }

        static {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("org.springframework.core.ResolvableType");
                hasClazzResolvableType = true;
            } catch (ClassNotFoundException unused) {
                hasClazzResolvableType = false;
            }
        }

        public static ResolvableType resolveVariable(TypeVariable typeVariable, ResolvableType resolvableType) {
            if (resolvableType.hasGenerics()) {
                ResolvableType resolvableTypeForType = ResolvableType.forType(typeVariable, resolvableType);
                if (resolvableTypeForType.resolve() != null) {
                    return resolvableTypeForType;
                }
            }
            ResolvableType superType = resolvableType.getSuperType();
            if (superType != ResolvableType.NONE) {
                ResolvableType resolvableTypeResolveVariable = resolveVariable(typeVariable, superType);
                if (resolvableTypeResolveVariable.resolve() != null) {
                    return resolvableTypeResolveVariable;
                }
            }
            for (ResolvableType resolvableType2 : resolvableType.getInterfaces()) {
                ResolvableType resolvableTypeResolveVariable2 = resolveVariable(typeVariable, resolvableType2);
                if (resolvableTypeResolveVariable2.resolve() != null) {
                    return resolvableTypeResolveVariable2;
                }
            }
            return ResolvableType.NONE;
        }

        public static Type getType(Type type, Class<?> cls) {
            if (cls != null) {
                ResolvableType resolvableTypeForType = ResolvableType.forType(type);
                if (type instanceof TypeVariable) {
                    ResolvableType resolvableTypeResolveVariable = resolveVariable((TypeVariable) type, ResolvableType.forClass(cls));
                    if (resolvableTypeResolveVariable != ResolvableType.NONE) {
                        return resolvableTypeResolveVariable.resolve();
                    }
                    return type;
                }
                if ((type instanceof ParameterizedType) && resolvableTypeForType.hasUnresolvableGenerics()) {
                    ParameterizedType parameterizedType = (ParameterizedType) type;
                    Class[] clsArr = new Class[parameterizedType.getActualTypeArguments().length];
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    for (int i = 0; i < actualTypeArguments.length; i++) {
                        Type type2 = actualTypeArguments[i];
                        if (type2 instanceof TypeVariable) {
                            ResolvableType resolvableTypeResolveVariable2 = resolveVariable((TypeVariable) type2, ResolvableType.forClass(cls));
                            if (resolvableTypeResolveVariable2 != ResolvableType.NONE) {
                                clsArr[i] = resolvableTypeResolveVariable2.resolve();
                            } else {
                                clsArr[i] = ResolvableType.forType(type2).resolve();
                            }
                        } else {
                            clsArr[i] = ResolvableType.forType(type2).resolve();
                        }
                    }
                    return ResolvableType.forClassWithGenerics(resolvableTypeForType.getRawClass(), clsArr).getType();
                }
                return type;
            }
            return type;
        }
    }

    public FastJsonConfig getFastJsonConfig() {
        return this.fastJsonConfig;
    }

    public Charset getCharset() {
        return this.fastJsonConfig.getCharset();
    }

    public String getDateFormat() {
        return this.fastJsonConfig.getDateFormat();
    }

    public SerializerFeature[] getFeatures() {
        return this.fastJsonConfig.getSerializerFeatures();
    }

    public SerializeFilter[] getFilters() {
        return this.fastJsonConfig.getSerializeFilters();
    }

    public FastJsonHttpMessageConverter() {
        super(MediaType.ALL);
        this.features = new SerializerFeature[0];
        this.filters = new SerializeFilter[0];
        this.fastJsonConfig = new FastJsonConfig();
    }

    public void setFastJsonConfig(FastJsonConfig fastJsonConfig) {
        this.fastJsonConfig = fastJsonConfig;
    }

    public void setCharset(Charset charset) {
        this.fastJsonConfig.setCharset(charset);
    }

    public void setDateFormat(String str) {
        this.fastJsonConfig.setDateFormat(str);
    }

    public void setFeatures(SerializerFeature... serializerFeatureArr) {
        this.fastJsonConfig.setSerializerFeatures(serializerFeatureArr);
    }

    public void setFilters(SerializeFilter... serializeFilterArr) {
        this.fastJsonConfig.setSerializeFilters(serializeFilterArr);
    }

    private Object strangeCodeForJackson(Object obj) {
        if (obj != null && "com.fasterxml.jackson.databind.node.ObjectNode".equals(obj.getClass().getName())) {
            return obj.toString();
        }
        return obj;
    }

    public void addSerializeFilter(SerializeFilter serializeFilter) {
        if (serializeFilter == null) {
            return;
        }
        int length = this.fastJsonConfig.getSerializeFilters().length;
        int i = length + 1;
        SerializeFilter[] serializeFilterArr = new SerializeFilter[i];
        System.arraycopy(this.fastJsonConfig.getSerializeFilters(), 0, serializeFilterArr, 0, length);
        serializeFilterArr[i - 1] = serializeFilter;
        this.fastJsonConfig.setSerializeFilters(serializeFilterArr);
    }

    public Type getType(Type type, Class<?> cls) {
        if (Spring4TypeResolvableHelper.isSupport()) {
            return Spring4TypeResolvableHelper.getType(type, cls);
        }
        return type;
    }

    public Object readInternal(Class cls, HttpInputMessage httpInputMessage) {
        return readType(getType(cls, null), httpInputMessage);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.http.converter.HttpMessageNotReadableException */
    private Object readType(Type type, HttpInputMessage httpInputMessage) throws HttpMessageNotReadableException {
        try {
            return JSON.parseObject(httpInputMessage.getBody(), this.fastJsonConfig.getCharset(), type, this.fastJsonConfig.getParserConfig(), this.fastJsonConfig.getParseProcess(), JSON.DEFAULT_PARSER_FEATURE, this.fastJsonConfig.getFeatures());
        } catch (JSONException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("JSON parse error: ");
            sb.append(e.getMessage());
            throw new HttpMessageNotReadableException(StringBuilderCache.release(sb), e);
        } catch (IOException e2) {
            throw new HttpMessageNotReadableException("I/O error while reading input message", e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void writeInternal(java.lang.Object r13, org.springframework.http.HttpOutputMessage r14) throws java.io.IOException {
        /*
            r12 = this;
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream
            r4.<init>()
            org.springframework.http.HttpHeaders r2 = r14.getHeaders()     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            com.alibaba.fastjson.support.config.FastJsonConfig r0 = r12.fastJsonConfig     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            com.alibaba.fastjson.serializer.SerializeFilter[] r0 = r0.getSerializeFilters()     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            java.util.List r0 = java.util.Arrays.asList(r0)     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            r1.<init>(r0)     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            java.lang.Object r6 = r12.strangeCodeForJackson(r13)     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            boolean r0 = r6 instanceof com.alibaba.fastjson.support.spring.FastJsonContainer     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            if (r0 == 0) goto L31
            com.alibaba.fastjson.support.spring.FastJsonContainer r6 = (com.alibaba.fastjson.support.spring.FastJsonContainer) r6     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            com.alibaba.fastjson.support.spring.PropertyPreFilters r0 = r6.getFilters()     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            java.util.List r0 = r0.getFilters()     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            r1.addAll(r0)     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            java.lang.Object r6 = r6.getValue()     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
        L31:
            boolean r0 = r6 instanceof com.alibaba.fastjson.support.spring.MappingFastJsonValue     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            r3 = 1
            if (r0 == 0) goto L88
            r0 = r6
            com.alibaba.fastjson.support.spring.MappingFastJsonValue r0 = (com.alibaba.fastjson.support.spring.MappingFastJsonValue) r0     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            java.lang.String r0 = r0.getJsonpFunction()     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            boolean r0 = org.springframework.util.StringUtils.isEmpty(r0)     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            if (r0 != 0) goto L8d
        L43:
            com.alibaba.fastjson.support.config.FastJsonConfig r0 = r12.fastJsonConfig     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            java.nio.charset.Charset r5 = r0.getCharset()     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            com.alibaba.fastjson.support.config.FastJsonConfig r0 = r12.fastJsonConfig     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            com.alibaba.fastjson.serializer.SerializeConfig r7 = r0.getSerializeConfig()     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            int r0 = r1.size()     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            com.alibaba.fastjson.serializer.SerializeFilter[] r0 = new com.alibaba.fastjson.serializer.SerializeFilter[r0]     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            java.lang.Object[] r8 = r1.toArray(r0)     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            com.alibaba.fastjson.serializer.SerializeFilter[] r8 = (com.alibaba.fastjson.serializer.SerializeFilter[]) r8     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            com.alibaba.fastjson.support.config.FastJsonConfig r0 = r12.fastJsonConfig     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            java.lang.String r9 = r0.getDateFormat()     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            int r10 = com.alibaba.fastjson.JSON.DEFAULT_GENERATE_FEATURE     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            com.alibaba.fastjson.support.config.FastJsonConfig r0 = r12.fastJsonConfig     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            com.alibaba.fastjson.serializer.SerializerFeature[] r11 = r0.getSerializerFeatures()     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            int r1 = com.alibaba.fastjson.JSON.writeJSONString(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            if (r3 == 0) goto L74
            org.springframework.http.MediaType r0 = com.alibaba.fastjson.support.spring.FastJsonHttpMessageConverter.APPLICATION_JAVASCRIPT     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            r2.setContentType(r0)     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
        L74:
            com.alibaba.fastjson.support.config.FastJsonConfig r0 = r12.fastJsonConfig     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            boolean r0 = r0.isWriteContentLength()     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            if (r0 == 0) goto L80
            long r0 = (long) r1     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            r2.setContentLength(r0)     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
        L80:
            java.io.OutputStream r0 = r14.getBody()     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            r4.writeTo(r0)     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            goto L8f
        L88:
            boolean r0 = r6 instanceof com.alibaba.fastjson.JSONPObject     // Catch: com.alibaba.fastjson.JSONException -> L93 java.lang.Throwable -> Lae
            if (r0 == 0) goto L8d
            goto L43
        L8d:
            r3 = 0
            goto L43
        L8f:
            r4.close()
            return
        L93:
            r3 = move-exception
            org.springframework.http.converter.HttpMessageNotWritableException r2 = new org.springframework.http.converter.HttpMessageNotWritableException     // Catch: java.lang.Throwable -> Lae
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = "Could not write JSON: "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = r3.getMessage()     // Catch: java.lang.Throwable -> Lae
            r1.append(r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lae
            r2.<init>(r0, r3)     // Catch: java.lang.Throwable -> Lae
            throw r2     // Catch: java.lang.Throwable -> Lae
        Lae:
            r0 = move-exception
            r4.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.support.spring.FastJsonHttpMessageConverter.writeInternal(java.lang.Object, org.springframework.http.HttpOutputMessage):void");
    }

    public boolean canRead(Type type, Class cls, MediaType mediaType) {
        return super.canRead(cls, mediaType);
    }

    public boolean canWrite(Type type, Class cls, MediaType mediaType) {
        return super.canWrite(cls, mediaType);
    }

    public Object read(Type type, Class cls, HttpInputMessage httpInputMessage) {
        return readType(getType(type, cls), httpInputMessage);
    }

    public void write(Object obj, Type type, MediaType mediaType, HttpOutputMessage httpOutputMessage) {
        super.write(obj, mediaType, httpOutputMessage);
    }
}
