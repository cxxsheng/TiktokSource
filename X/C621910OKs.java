package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.promotion.ECUIPromotionV2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;

/* renamed from: X.0OKs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C621910OKs {
    public static final /* synthetic */ int LIZ = 0;

    public static C0OP6 LIZ(C0OP6 c0op6) {
        Object objFromJson = null;
        if (c0op6 instanceof ECUIPromotion) {
            try {
                Gson gson = new Gson();
                objFromJson = gson.fromJson(gson.toJson(c0op6), ECUIPromotion.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ut.ecd1", "deeclo1ecuipro11", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
            return (C0OP6) objFromJson;
        }
        if (!(c0op6 instanceof ECUIPromotionV2)) {
            return null;
        }
        try {
            Gson gson2 = new Gson();
            objFromJson = gson2.fromJson(gson2.toJson(c0op6), ECUIPromotionV2.class);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.ut.ecd1", "deeclo1ecuipro11", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e2);
        }
        return (C0OP6) objFromJson;
    }
}
