package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("familiar_unread_dot_notice_config")
/* renamed from: X.0e4S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078810e4S {

    @Group(isDefault = true, value = "空配置")
    public static final C1078800e4R LIZ;
    public static final C1078800e4R LIZIZ;

    static {
        C1078800e4R c1078800e4R = new C1078800e4R("未读数字和圆点", 4000L, 7L, 3);
        LIZ = c1078800e4R;
        try {
            C1078800e4R c1078800e4R2 = (C1078800e4R) SettingsManager.getInstance().getValueSafely("familiar_unread_dot_notice_config", C1078800e4R.class, c1078800e4R);
            if (c1078800e4R2 != null) {
                c1078800e4R = c1078800e4R2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.FamiliarUnreadDotNoticeConfig", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            c1078800e4R = LIZ;
        }
        LIZIZ = c1078800e4R;
    }
}
