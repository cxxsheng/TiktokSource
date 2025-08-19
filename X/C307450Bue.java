package X;

import com.bytedance.android.live.liveinteract.playmode.IncompatibleTag;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Bue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public /* synthetic */ class C307450Bue {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IncompatibleTag.values().length];
        try {
            iArr[IncompatibleTag.PLAY_MODE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ch.ch.playmode.IncompatibleChecker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
