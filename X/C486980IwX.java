package X;

import com.bytedance.bdp.app.miniapp.se.contextservice.platform.entity.CheckSessionError;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0IwX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public /* synthetic */ class C486980IwX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CheckSessionError.values().length];
        try {
            iArr[CheckSessionError.SESSION_IS_EMPTY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.cp.ha.ac.CheckSessionApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CheckSessionError.SESSION_IS_EXPIRED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.cp.ha.ac.CheckSessionApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
