package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ftF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1148740ftF {
    public static final void LIZIZ(long j, String scheme, String error, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(error, "error");
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZ("gift_id", String.valueOf(j));
        c1148680ft9.LIZ("scheme", scheme);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c1148680ft9.LIZ("success", str);
        if (!z) {
            c1148680ft9.LIZ("error", error);
        }
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pet_open_trace_container_tech", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final void LIZ(long j, long j2, String scheme, String error, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(error, "error");
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZ("pet_type", String.valueOf(j));
        c1148680ft9.LIZ("scheme", scheme);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c1148680ft9.LIZ("success", str);
        c1148680ft9.LIZ("duration", String.valueOf(j2));
        if (!z) {
            c1148680ft9.LIZ("error", error);
        }
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pet_open_container_result_tech", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
