package X;

import com.bytedance.android.live.broadcast.api.interacttools.InteractToolStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UHq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C773990UHq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InteractToolStatus.values().length];
        try {
            iArr[InteractToolStatus.START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.InteractToolInfoUploadServiceWidget$registerInteractToolStatusChangeEvent$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InteractToolStatus.END.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.w.InteractToolInfoUploadServiceWidget$registerInteractToolStatusChangeEvent$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
