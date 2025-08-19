package X;

import com.bytedance.android.format.live.FormatLiveEvent$FormatCommonEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1Djd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public /* synthetic */ class C2268301Djd {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FormatLiveEvent$FormatCommonEvent.CODE.values().length];
        try {
            iArr[FormatLiveEvent$FormatCommonEvent.CODE.SWITCH_STREAM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.str7.FormatRtcStreamAudioLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
