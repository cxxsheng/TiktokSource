package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;

@ABKey("smart_predict_button_location_exp")
/* renamed from: X.0O43, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O43 {
    public static boolean LIZ() {
        InterfaceC595170NFw recentlyUsedHand;
        C962250b2S c962250b2SLIZ;
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "smart_predict_button_location_exp", 31744, 0);
        if (intValue != 1 ? intValue != 2 || (recentlyUsedHand = C1212510hY6.LIZ.getRecentlyUsedHand()) == null || recentlyUsedHand.LIZ() != 1 : (c962250b2SLIZ = C1212510hY6.LIZ.LIZ()) == null || c962250b2SLIZ.LIZ() != 1) {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needChangeButtonLocation: ");
        sb.append(z);
        ALog.i("DialogSmartPredictExperiment", StringBuilderCache.release(sb));
        return z;
    }
}
