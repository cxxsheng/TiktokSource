package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;

/* renamed from: X.0sZ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1635910sZ0 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j, int i, int i2, long j2, boolean z, long j3, int i3, boolean z2, boolean z3, boolean z4, long j4, int i4) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("effect_id", String.valueOf(j));
        linkedHashMap.put("effect_type", String.valueOf(i));
        linkedHashMap.put("error_code", String.valueOf(i2));
        linkedHashMap.put("download_time", String.valueOf(j2));
        linkedHashMap.put("msg_id", String.valueOf(j3));
        linkedHashMap.put("is_gift_effect_play", String.valueOf(z));
        linkedHashMap.put("asset_pre_download", String.valueOf(i3));
        if (z) {
            linkedHashMap.put("is_gift_sender", String.valueOf(z3));
            linkedHashMap.put("is_gift_receiver", String.valueOf(z2));
            linkedHashMap.put("is_series_send", String.valueOf(z4));
            linkedHashMap.put("gift_id", String.valueOf(j4));
            linkedHashMap.put("gift_type", String.valueOf(i4));
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && interfaceC1642330sjM.isAnchor()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_anchor", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_effect_show_failed", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
