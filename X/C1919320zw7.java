package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("notification_tab_not_delay_show_red_count")
/* renamed from: X.0zw7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919320zw7 {

    @Group(isDefault = true, value = "默认关闭")
    public static final C1919310zw6 LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;

    static {
        boolean z;
        C1919310zw6 c1919310zw6 = new C1919310zw6(false, false, false);
        LIZ = c1919310zw6;
        try {
            C1919310zw6 c1919310zw62 = (C1919310zw6) ABManager.getInstance().getValueSafely(true, "notification_tab_not_delay_show_red_count", 31744, C1919310zw6.class, c1919310zw6);
            if (c1919310zw62 != null) {
                c1919310zw6 = c1919310zw62;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.ex.IMNotificationTabNotDelay", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c1919310zw6 = LIZ;
        }
        LIZIZ = c1919310zw6.LIZ();
        boolean z2 = true;
        if (c1919310zw6.LIZ() && c1919310zw6.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        LIZJ = z;
        if (!c1919310zw6.LIZ() || !c1919310zw6.LIZJ()) {
            z2 = false;
        }
        LIZLLL = z2;
    }
}
