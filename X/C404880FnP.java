package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_system_emoji_draw")
/* renamed from: X.0FnP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404880FnP {

    @Group(isDefault = true, value = "线上")
    public static final C404870FnO LIZ;
    public static final boolean LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;

    static {
        C404870FnO c404870FnO = new C404870FnO(false, 100, 50);
        LIZ = c404870FnO;
        try {
            C404870FnO c404870FnO2 = (C404870FnO) ABManager.getInstance().getValueSafely(true, "im_system_emoji_draw", 31744, C404870FnO.class, c404870FnO);
            if (c404870FnO2 != null) {
                c404870FnO = c404870FnO2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ex.ABImSystemEmojiDraw", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c404870FnO = LIZ;
        }
        LIZIZ = c404870FnO.LIZ();
        LIZJ = c404870FnO.LIZJ();
        LIZLLL = c404870FnO.LIZIZ();
    }
}
