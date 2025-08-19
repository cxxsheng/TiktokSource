package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.livehostimpl.Status;

/* renamed from: X.14Uo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public /* synthetic */ class C20315914Uo {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Status.values().length];
        try {
            iArr[Status.CONNECTED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.LiveWsClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Status.CONNECTING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.LiveWsClient$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
