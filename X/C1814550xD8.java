package X;

import com.bytedance.android.xferrari.livecore.log.ILiveCoreLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xD8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1814550xD8 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ILiveCoreLogger.Level.values().length];
        try {
            iArr[ILiveCoreLogger.Level.ERROR.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.livecore.con1.XRLiveCoreConfigHelper$buildLiveCoreConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
