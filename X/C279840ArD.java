package X;

import com.bytedance.android.livesdk.landscapeslide.MatchMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ArD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public /* synthetic */ class C279840ArD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MatchMode.values().length];
        try {
            iArr[MatchMode.EQUALS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.landscapeslide.SupportSource$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MatchMode.REGEX.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.landscapeslide.SupportSource$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
