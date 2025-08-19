package X;

import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.frameworks.baselib.netx.chunk.NetXChunkConverterFactory;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.format.base.network.EmptyResponseInstanceCreator;
import com.ss.android.ugc.aweme.im.format.base.network.ExtraResponse;
import com.ss.android.ugc.aweme.im.format.base.network.ExtraResponseInstanceCreator;
import com.ss.android.ugc.aweme.im.format.base.network.FormatResponseInterceptor;
import com.ss.android.ugc.aweme.im.format.base.network.SimpleResponseInstanceCreator;
import com.ss.android.ugc.aweme.im.format.utils.FormatRoomApi;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vZs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1751770vZs {
    public static final FormatRoomApi LIZ;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        Gson gsonCreate = gsonBuilder.create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        C15AS network = PlatformAbility.LIZIZ.getNetwork();
        gsonBuilder.registerTypeAdapter(C12MO.class, new SimpleResponseInstanceCreator(gsonCreate));
        gsonBuilder.registerTypeAdapter(ExtraResponse.class, new ExtraResponseInstanceCreator(gsonCreate));
        gsonBuilder.registerTypeAdapter(C12MR.class, new EmptyResponseInstanceCreator(gsonCreate));
        final GsonConverterFactory gsonConverterFactoryCreate = GsonConverterFactory.create(gsonBuilder.create());
        Intrinsics.checkNotNullExpressionValue(gsonConverterFactoryCreate, "create(...)");
        LIZ = (FormatRoomApi) network.LIZLLL(FormatRoomApi.class, "https://webcast.amemv.com/", new C2248401Csd(CollectionsKt__CollectionsJVMKt.listOf(new FormatResponseInterceptor()), CollectionsKt__CollectionsJVMKt.listOf(new NetXChunkConverterFactory(gsonConverterFactoryCreate) { // from class: X.0jbk
            public final Converter.Factory LIZ;

            {
                Intrinsics.checkNotNullParameter(gsonConverterFactoryCreate, "originalConverterFactory");
                this.LIZ = gsonConverterFactoryCreate;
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
                        if (C1291330jbE.class.isAssignableFrom((Class) rawType)) {
                            final Converter<TypedInput, ?> converterResponseBodyConverter = this.LIZ.responseBodyConverter(parameterizedType.getActualTypeArguments()[0], annotations, retrofit);
                            if (converterResponseBodyConverter != null) {
                                return new Converter() { // from class: X.0jbF
                                    @Override // com.bytedance.retrofit2.Converter
                                    public final Object convert(Object obj) {
                                        TypedInput typedInput = (TypedInput) obj;
                                        Intrinsics.checkNotNull(typedInput);
                                        return new C1291330jbE(typedInput, converterResponseBodyConverter);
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
        }), 7));
    }
}
