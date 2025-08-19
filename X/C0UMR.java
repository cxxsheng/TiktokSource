package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_friend_say_hello_to_chat_open_say_hello_num")
/* renamed from: X.0UMR, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UMR {
    public static final int LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        int intValue = 4;
        try {
            intValue = SettingsManager.getInstance().getIntValue("im_friend_say_hello_to_chat_open_say_hello_num", 4);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMFriendSayHelloToChatOpenSayHelloPreloadNum", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = intValue;
        if (intValue > 0 && C0UTA.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
    }
}
