package X;

import com.bytedance.android.live.profit.format.voicechat.view.VoiceChatActionView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Lby, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public /* synthetic */ class C550670Lby {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VoiceChatActionView.VoiceChatAction.values().length];
        try {
            iArr[VoiceChatActionView.VoiceChatAction.ACTION_MUTE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.for.voi1.fra.FormatVoiceChatFragment$onViewCreated$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VoiceChatActionView.VoiceChatAction.ACTION_CLOSE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.pro9.for.voi1.fra.FormatVoiceChatFragment$onViewCreated$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VoiceChatActionView.VoiceChatAction.ACTION_INTERCEPT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.pro9.for.voi1.fra.FormatVoiceChatFragment$onViewCreated$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
