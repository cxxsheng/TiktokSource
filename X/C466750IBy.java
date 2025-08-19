package X;

import com.bytedance.bdinstall.Level;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0IBy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public /* synthetic */ class C466750IBy {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Level.values().length];
        LIZ = iArr;
        try {
            iArr[Level.L0.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.NetUtilWrapper$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[Level.L1.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.com.app1.NetUtilWrapper$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
