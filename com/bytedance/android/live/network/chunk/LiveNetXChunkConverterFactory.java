package com.bytedance.android.live.network.chunk;

import com.bytedance.android.live.network.chunk.LiveNetXChunkSource;
import com.bytedance.frameworks.baselib.netx.chunk.NetXChunkConverterFactory;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class LiveNetXChunkConverterFactory extends NetXChunkConverterFactory {
    public final Converter.Factory LIZ;

    public LiveNetXChunkConverterFactory(Converter.Factory originalConverterFactory) {
        Intrinsics.checkNotNullParameter(originalConverterFactory, "originalConverterFactory");
        this.LIZ = originalConverterFactory;
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public final Converter<?, Header> headerConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return this.LIZ.headerConverter(type, annotationArr, retrofit);
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public final Converter<?, Object> objectConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return this.LIZ.objectConverter(type, annotationArr, retrofit);
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public final Converter<?, String> stringConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return this.LIZ.stringConverter(type, annotationArr, retrofit);
    }

    @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunkConverterFactory, com.bytedance.retrofit2.Converter.Factory
    public final Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotations, Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            if (parameterizedType.getRawType() instanceof Class) {
                Type rawType = parameterizedType.getRawType();
                Intrinsics.checkNotNull(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
                if (LiveNetXChunkSource.class.isAssignableFrom((Class) rawType)) {
                    final Converter<TypedInput, ?> converterResponseBodyConverter = this.LIZ.responseBodyConverter(parameterizedType.getActualTypeArguments()[0], annotations, retrofit);
                    if (converterResponseBodyConverter != null) {
                        return new Converter() { // from class: X.0jbD
                            @Override // com.bytedance.retrofit2.Converter
                            public final Object convert(Object obj) {
                                TypedInput typedInput = (TypedInput) obj;
                                Intrinsics.checkNotNull(typedInput);
                                return new LiveNetXChunkSource(typedInput, converterResponseBodyConverter);
                            }
                        };
                    }
                    return null;
                }
            }
        }
        return this.LIZ.responseBodyConverter(type, annotations, retrofit);
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public final Converter<?, TypedOutput> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        return this.LIZ.requestBodyConverter(type, annotationArr, annotationArr2, retrofit);
    }
}
