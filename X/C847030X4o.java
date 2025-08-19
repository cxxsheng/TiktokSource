package X;

import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0X4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C847030X4o {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GameOrientation.values().length];
        try {
            iArr[GameOrientation.PORTRAIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.act.CloudGameHostMiddleActivity$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
