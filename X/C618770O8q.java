package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.dataplatform.config.SettingPanel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O8q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C618770O8q {
    public static final /* synthetic */ int LIZ = 0;

    @SettingPanel("白天模式下发布视频带单挂车锚点图标")
    public static final String LIZ() {
        Object obj = "";
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("ec_commerce_anchor_icon_publish_single_product", String.class, "", Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.pu.SettingKey", "getEC_COMMERCE_ANCHOR_ICON_PUBLISH_SINGLE_PRODUCT", "java/lang/Exception", ProfileManager.VERSION);
        }
        return (String) obj;
    }

    @SettingPanel("黑夜模式下发布视频带单挂车锚点图标")
    public static final String LIZIZ() {
        Object obj = "";
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("ec_commerce_anchor_icon_publish_single_product_dark", String.class, "", Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.pu.SettingKey", "getEC_COMMERCE_ANCHOR_ICON_PUBLISH_SINGLE_PRODUCT_DARK", "java/lang/Exception", ProfileManager.VERSION);
        }
        return (String) obj;
    }
}
