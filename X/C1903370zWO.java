package X;

import com.bytedance.locallife.poi.dito.container.api.DitoPoiApi;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.intercept.Interceptor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zWO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903370zWO implements Interceptor {
    public final String a;

    public C1903370zWO(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.a = uuid;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        C1903320zWJ.LIZLLL(this.a);
        DitoPoiApi.LJFF = this.a;
        if (chain != null) {
            return chain.proceed(chain.request());
        }
        return null;
    }
}
