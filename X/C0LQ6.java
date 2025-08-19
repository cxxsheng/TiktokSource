package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0LQ6, reason: invalid class name */
/* loaded from: classes6.dex */
public /* synthetic */ class C0LQ6 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MaterialSelectedState.values().length];
        try {
            iArr[MaterialSelectedState.SELECTED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.med4.v.in.MaterialSelectedState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MaterialSelectedState.NON_SELECTED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cre.med4.v.in.MaterialSelectedState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
