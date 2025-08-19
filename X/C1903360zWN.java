package X;

import com.bytedance.locallife.service.LocalLifePoiMonitorService;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.intercept.Interceptor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zWN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903360zWN implements Interceptor {
    public final String a;

    public C1903360zWN(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.a = uuid;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        String uuid = this.a;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (C1489230okQ.LIZ()) {
            LocalLifePoiMonitorService.LJIIIIZZ().setUUID(uuid);
        } else {
            C1903350zWM.LIZLLL.set(uuid);
        }
        if (chain != null) {
            return chain.proceed(chain.request());
        }
        return null;
    }
}
