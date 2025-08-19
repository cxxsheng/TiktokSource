package X;

import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0PQd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648800PQd {
    public static void LIZ(JSONObject extra) {
        String str;
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1;
        InterfaceC649360PSh value;
        C0PVZ curState;
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (C309360Bxj.LJIIJ() != null) {
            KtvContext.L1.getClass();
            KtvContext ktvContextLJI = C0PWP.LJI();
            String str2 = null;
            if (ktvContextLJI != null && (interfaceC1162704ZyOl1 = ktvContextLJI.ol1()) != null && (value = interfaceC1162704ZyOl1.getValue()) != null && (curState = value.getCurState()) != null) {
                str2 = curState.LIZ;
            }
            BaseMonitor.LJIILJJIL(extra, "state", str2);
            if (C0PWP.LJI().Fl1()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            BaseMonitor.LJIILJJIL(extra, "is_singer", str);
        }
    }
}
