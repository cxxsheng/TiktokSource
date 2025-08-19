package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("praise_dialog_config")
/* renamed from: X.014T, reason: invalid class name */
/* loaded from: classes.dex */
public final class C014T {

    @Group
    public static final C01L2 LIZ = new C01L2(new String[]{""}, 1, "", "com.huawei.appmarket|com.bbk.appstore|com.heytap.market|com.oppo.market|com.xiaomi.market|com.meizu.mstore|com.tencent.android.qqdownloader|com.qihoo.appstore|com.wandoujia.phoenix2|com.baidu.appsearch|com.sogou.androidtool|com.sec.android.app.samsungapps|com.yingyonghui.market|com.hiapk.marketpho");

    public static C01L2 LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C01L2 c01l2 = LIZ;
            C01L2 c01l22 = (C01L2) settingsManager.getValueSafely("praise_dialog_config", C01L2.class, c01l2);
            if (c01l22 != null) {
                return c01l22;
            }
            return c01l2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.pra7", "gcon", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
