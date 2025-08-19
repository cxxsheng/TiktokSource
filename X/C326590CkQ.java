package X;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.dataplatform.config.SettingPanel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CkQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326590CkQ {
    @SettingPanel("ECLynxDragListView")
    public static boolean LIZ() {
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_draglist_async_handler_fix", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_draglist_async_handler_fix", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_draglist_async_handler_fix", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.xe.ab.ECXelementSetting", "getEC_DRAGLIST_ASYNC_HANDLER_FIX", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }
}
