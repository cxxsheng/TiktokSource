package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_friend_say_hello_to_chat_open_say_hello")
/* renamed from: X.0UTA, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTA {

    @Group(isDefault = true, value = "默认开启")
    public static final C0UTB LIZ;
    public static final boolean LIZIZ;
    public static final String LIZJ;

    static {
        C0UTB c0utb = new C0UTB(true, "打个招呼");
        LIZ = c0utb;
        try {
            C0UTB c0utb2 = (C0UTB) SettingsManager.getInstance().getValueSafely("im_friend_say_hello_to_chat_open_say_hello", C0UTB.class, c0utb);
            if (c0utb2 != null) {
                c0utb = c0utb2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMFriendSayHelloToChatOpenSayHello", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c0utb = LIZ;
        }
        LIZIZ = c0utb.LIZ();
        String strLIZIZ = c0utb.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "打个招呼";
        }
        LIZJ = strLIZIZ;
    }
}
