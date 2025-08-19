package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.preparation.PrepareInfoNG;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.19py, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public /* synthetic */ class C21703119py {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PrepareInfoNG.PreparePhase.values().length];
        LIZ = iArr;
        try {
            iArr[PrepareInfoNG.PreparePhase.NOT_STARTED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.preparation.LibraryPreparerNG$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[PrepareInfoNG.PreparePhase.DOWNLOADED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ly.we.preparation.LibraryPreparerNG$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[PrepareInfoNG.PreparePhase.DECOMPRESSED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ly.we.preparation.LibraryPreparerNG$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
