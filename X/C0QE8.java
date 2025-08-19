package X;

import com.bytedance.android.live.profit.format.voicechat.model.VoiceChatState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0QE8, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0QE8 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VoiceChatState.values().length];
        try {
            iArr[VoiceChatState.THINKING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.for.voi1.v.OperationTipView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
