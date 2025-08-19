package X;

import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.ss.android.constants.CommonConstants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G0N, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G0N implements IRetrofit {
    public static final C0G0N LIZIZ = new C0G0N();
    public final /* synthetic */ IRetrofit LIZ;

    @Override // com.bytedance.ies.ugc.aweme.network.IRetrofit
    public final <T> T create(Class<T> cls) {
        return (T) this.LIZ.create(cls);
    }

    public C0G0N() {
        String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        this.LIZ = RetrofitFactoryExtKt.createRetrofitBuilder(API_URL_PREFIX_SI).build();
    }
}
