package X;

import com.bytedance.locallife.dito.common.request.ChunkHandler;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.mime.TypedInput;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293620jev extends Converter.Factory {
    @Override // com.bytedance.retrofit2.Converter.Factory
    public final Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotations, Retrofit retrofit) {
        Class cls;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        if (!(type instanceof Class) || (cls = (Class) type) == null || !InterfaceC1293660jez.class.isAssignableFrom(cls)) {
            return null;
        }
        return new Converter<TypedInput, InterfaceC1293660jez>() { // from class: X.0jes
            @Override // com.bytedance.retrofit2.Converter
            public final InterfaceC1293660jez convert(TypedInput typedInput) {
                ChunkHandler.LIZ.getClass();
                return ChunkHandler.Companion.LIZIZ.getValue().LIZ(typedInput);
            }
        };
    }
}
