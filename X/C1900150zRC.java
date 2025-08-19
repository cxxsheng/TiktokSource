package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lottie.network.FileExtension;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0zRC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1900150zRC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FileExtension.values().length];
        LIZ = iArr;
        try {
            iArr[FileExtension.Zip.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lot.n.NetworkFetcher$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[FileExtension.Json.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lot.n.NetworkFetcher$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
