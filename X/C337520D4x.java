package X;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.dataplatform.config.SettingPanel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337520D4x {
    public static final /* synthetic */ int LIZ = 0;

    @SettingPanel("新内流页-深色主题")
    public static final int LIZ() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("video_inner_new_dark_background", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("video_inner_new_dark_background", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("video_inner_new_dark_background", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ab.inf13", "get14newuifra2dar1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("新内流页")
    public static final int LIZIZ() {
        Object shopSetting = 1;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("video_inner_new", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("video_inner_new", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("video_inner_new", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ab.inf13", "get14newuiglo2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("新内流页-服务和卖点信息")
    public static final int LIZJ() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("video_inner_new_service_and_selling", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("video_inner_new_service_and_selling", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("video_inner_new_service_and_selling", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ab.inf13", "get14newuiser8and1sel5", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("新内流页-服务信息")
    public static final int LIZLLL() {
        Object shopSetting = 1;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("video_inner_new_service_only", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("video_inner_new_service_only", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("video_inner_new_service_only", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ab.inf13", "get14newuiser8onl3", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    public static boolean LJ(int i) {
        if (LIZIZ() != 0 && i != 0) {
            return true;
        }
        return false;
    }
}
