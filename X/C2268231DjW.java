package X;

import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1DjW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public /* synthetic */ class C2268231DjW {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveTaskType.values().length];
        try {
            iArr[LiveTaskType.BOOT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.r.tas15.exe5.LiveTaskSort$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveTaskType.MAIN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.r.tas15.exe5.LiveTaskSort$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveTaskType.ASYNC.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.r.tas15.exe5.LiveTaskSort$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveTaskType.POST.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.r.tas15.exe5.LiveTaskSort$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
