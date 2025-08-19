package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.dataplatform.config.SettingPanel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15l5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20653615l5 {
    public static final /* synthetic */ int LIZ = 0;

    @SettingPanel("电商分享成功广播")
    public static final boolean LIZ() {
        Object obj = Boolean.TRUE;
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("broadcast_share_success", Boolean.class, obj, Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.set.CommerceSettings", "getBROADCAST_SHARE_SUCCESS", "java/lang/Exception", ProfileManager.VERSION);
        }
        return ((Boolean) obj).booleanValue();
    }

    @SettingPanel("分享二维码底部扫一扫文字")
    public static final String LIZIZ() {
        Object obj = "打开抖音搜索页扫一扫";
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("ecom_share_save_image_slogan", String.class, "打开抖音搜索页扫一扫", Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.set.CommerceSettings", "getECOM_SHARE_SAVE_IMAGE_SLOGAN", "java/lang/Exception", ProfileManager.VERSION);
        }
        return (String) obj;
    }

    @SettingPanel("电商分享item_id修复")
    public static final boolean LIZJ() {
        Object obj = 0;
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("ec_community_share_fix_item_id", Integer.class, obj, Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.set.CommerceSettings", "getSHARE_ENABLE_ITEM_ID_FIX", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (((Number) obj).intValue() != 0) {
            return false;
        }
        return true;
    }

    @SettingPanel("电商商详分享裂变是否展示助力/扫码")
    public static final boolean LIZLLL() {
        Object obj = Boolean.TRUE;
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("ecom_share_is_benefit_panel_show_qr", Boolean.class, obj, Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.set.CommerceSettings", "getSHARE_IS_BENEFIT_PANEL_SHOW_QR", "java/lang/Exception", ProfileManager.VERSION);
        }
        return ((Boolean) obj).booleanValue();
    }

    @SettingPanel("电商商详分享新增联系人信息")
    public static final boolean LJ() {
        Object obj = Boolean.TRUE;
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("ec_community_share_with_contact_list", Boolean.class, obj, Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.set.CommerceSettings", "getSHARE_WITH_CONTACT_LIST", "java/lang/Exception", ProfileManager.VERSION);
        }
        return ((Boolean) obj).booleanValue();
    }
}
