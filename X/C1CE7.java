package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.videoshop.controller.AsyncVideoMsg;

/* renamed from: X.1CE7, reason: invalid class name */
/* loaded from: classes43.dex */
public /* synthetic */ class C1CE7 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AsyncVideoMsg.values().length];
        LIZ = iArr;
        try {
            iArr[AsyncVideoMsg.UPDATE_PROGRESS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.videoshop.con2.RefactorVideoController$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
