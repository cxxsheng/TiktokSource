package X;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dvw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359210Dvw {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (C359080Dvj.LIZJ() == 1 || C359080Dvj.LIZJ() == 2) {
            return true;
        }
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_saas_comment_new", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_saas_comment_new", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_saas_comment_new", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc.com4.ab.com56", "getcom18lis1tosaa1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (((Number) shopSetting).intValue() == 1) {
            return true;
        }
        return false;
    }
}
