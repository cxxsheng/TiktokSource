package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0KZu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public /* synthetic */ class C523910KZu {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[XReadableType.values().length];
        try {
            iArr[XReadableType.Int.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xb.mo.par2.XBaseParamModel$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XReadableType.Number.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.xb.mo.par2.XBaseParamModel$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
