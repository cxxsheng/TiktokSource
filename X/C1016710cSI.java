package X;

import Y.AConsumerS110S0100000_23;
import com.bytedance.ies.ugc.aweme.dito.request.ChunkHandler;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.ugc.aweme.prefetch.sdk.PrefetchRetrofit;
import io.reactivex.plugins.RxJavaPlugins;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cSI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016710cSI {
    public final IBuilder LIZ;
    public final boolean LIZIZ;

    public final PrefetchRetrofit LIZIZ() {
        IRetrofit iRetrofitBuild = this.LIZ.build();
        Intrinsics.checkNotNullExpressionValue(iRetrofitBuild, "build(...)");
        return new PrefetchRetrofit(iRetrofitBuild, this.LIZIZ);
    }

    public final void LIZ() {
        if (RxJavaPlugins.LIZIZ() == null) {
            RxJavaPlugins.LIZLLL(new AConsumerS110S0100000_23((Function1) AFLambdaS378S0000000_20.get$arr$(177), 72));
        }
        this.LIZ.addConverterFactory(new Converter.Factory() { // from class: X.0jZu
            @Override // com.bytedance.retrofit2.Converter.Factory
            public final Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotations, Retrofit retrofit) {
                Class cls;
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(annotations, "annotations");
                Intrinsics.checkNotNullParameter(retrofit, "retrofit");
                if (!(type instanceof Class) || (cls = (Class) type) == null || !C0JY6.class.isAssignableFrom(cls)) {
                    return null;
                }
                return new Converter<TypedInput, C0JY6>() { // from class: X.0znH
                    @Override // com.bytedance.retrofit2.Converter
                    public final C0JY6 convert(TypedInput typedInput) {
                        ChunkHandler.LIZ.getClass();
                        return ChunkHandler.Companion.LIZIZ.getValue().LIZ(typedInput);
                    }
                };
            }
        });
    }

    public C1016710cSI(IBuilder iBuilder, boolean z) {
        Intrinsics.checkNotNullParameter(iBuilder, "iBuilder");
        this.LIZ = iBuilder;
        this.LIZIZ = z;
    }
}
