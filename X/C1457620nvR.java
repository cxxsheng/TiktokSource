package X;

import com.bytedance.android.live.broadcast.floatview.BroadcastVideoFloatWindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0nvR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1457620nvR {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BroadcastVideoFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.values().length];
        try {
            iArr[BroadcastVideoFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.TAG_BROADCAST_VIDEO_FLOAT_VIEW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.flo2.BroadcastVideoFloatWindowManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
