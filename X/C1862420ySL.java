package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_text_length_expand_emoji_opt_android")
/* renamed from: X.0ySL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1862420ySL {

    @Group(isDefault = true, value = "线上")
    public static final C1862430ySM LIZ;
    public static final boolean LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;
    public static final boolean LJI;

    static {
        C1862430ySM c1862430ySM = new C1862430ySM(false, -1, 20, false, false, true);
        LIZ = c1862430ySM;
        try {
            C1862430ySM c1862430ySM2 = (C1862430ySM) ABManager.getInstance().getValueSafely(true, "im_text_length_expand_emoji_opt_android", 31744, C1862430ySM.class, c1862430ySM);
            if (c1862430ySM2 != null) {
                c1862430ySM = c1862430ySM2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ex.ABImTextLengthExpandEmojiOpt", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c1862430ySM = LIZ;
        }
        LIZIZ = c1862430ySM.LIZ();
        LIZJ = c1862430ySM.LIZIZ();
        LIZLLL = c1862430ySM.LIZJ();
        LJ = c1862430ySM.LJ();
        LJFF = c1862430ySM.LJI();
        LJI = c1862430ySM.LIZLLL();
    }
}
