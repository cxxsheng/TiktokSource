package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.pendant.normalize.NormalizedConstants$PendantClickArea;

/* renamed from: X.0fKL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1127100fKL {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NormalizedConstants$PendantClickArea.values().length];
        try {
            iArr[NormalizedConstants$PendantClickArea.CLICK_AREA_CAPSULE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.nor3.com3.ClickJumpHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NormalizedConstants$PendantClickArea.CLICK_AREA_EXTEND.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.pen.nor3.com3.ClickJumpHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
