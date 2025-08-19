package X;

import com.bytedance.android.live.profile.model.CompareOperation;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0aoD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C953420aoD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CompareOperation.values().length];
        try {
            iArr[CompareOperation.Create.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.sta7.hon1.ProfileStandardHonourWallComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CompareOperation.Update.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.pr.sta7.hon1.ProfileStandardHonourWallComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
