package X;

import com.bytedance.android.accessibilityLib_Core.base.AccessiblityScope;
import com.bytedance.android.accessibilityLib_Core.base.largertoucharea.LargeTouchAreaScope;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0LwO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public /* synthetic */ class C563330LwO {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[LargeTouchAreaScope.values().length];
        try {
            iArr[LargeTouchAreaScope.ALL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc.eng.AccessibilityConfigEngine$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[AccessiblityScope.values().length];
        try {
            iArr2[AccessiblityScope.View.ordinal()] = 1;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.acc.eng.AccessibilityConfigEngine$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
