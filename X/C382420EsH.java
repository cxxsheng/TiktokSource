package X;

import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.ss.android.constants.CommonConstants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EsH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382420EsH implements IRetrofit {
    public static final C382420EsH LIZIZ = new C382420EsH();
    public final /* synthetic */ IRetrofit LIZ;

    @Override // com.bytedance.ies.ugc.aweme.network.IRetrofit
    public final <T> T create(Class<T> cls) {
        return (T) this.LIZ.create(cls);
    }

    public C382420EsH() {
        String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        this.LIZ = RetrofitFactoryExtKt.createRetrofitBuilder(API_URL_PREFIX_SI).build();
    }
}
