package X;

import com.bytedance.android.annie.api.container.FragmentCustomMonitorKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0q2u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1539130q2u {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FragmentCustomMonitorKey.values().length];
        try {
            iArr[FragmentCustomMonitorKey.RealOpenTime.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.bu.con.AnnieXLivePopAndPageComm$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FragmentCustomMonitorKey.IsContainerPreload.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.ann.bu.con.AnnieXLivePopAndPageComm$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FragmentCustomMonitorKey.IsUserOpen.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.ann.bu.con.AnnieXLivePopAndPageComm$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FragmentCustomMonitorKey.IsPrerender.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.ann.bu.con.AnnieXLivePopAndPageComm$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FragmentCustomMonitorKey.HasReload.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.ann.bu.con.AnnieXLivePopAndPageComm$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
