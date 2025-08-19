package X;

import com.bytedance.android.ec.common.impl.debugtool.DebugMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0B4m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public /* synthetic */ class C286450B4m {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DebugMode.values().length];
        try {
            iArr[DebugMode.EDIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.deb1.VisitListItemView$bindVO$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DebugMode.COPY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.com.im.deb1.VisitListItemView$bindVO$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
