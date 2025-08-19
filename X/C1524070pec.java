package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.bean.AspectContext;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0pec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1524070pec {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AspectContext.Companion.TraceType.values().length];
        try {
            iArr[AspectContext.Companion.TraceType.INNER_ASPECT_VERIFY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.be.AspectContext$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AspectContext.Companion.TraceType.ASPECT_VERIFY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.ar.be.AspectContext$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
