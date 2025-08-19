package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import okhttp3.Protocol;

/* renamed from: X.1A6C, reason: invalid class name */
/* loaded from: classes41.dex */
public /* synthetic */ class C1A6C {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Protocol.values().length];
        LIZ = iArr;
        try {
            iArr[Protocol.HTTP_1_0.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.OkHttp3RequestLog$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[Protocol.HTTP_1_1.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.ht.ok3.im.OkHttp3RequestLog$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[Protocol.HTTP_2.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.fr.bas.n.ht.ok3.im.OkHttp3RequestLog$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[Protocol.SPDY_3.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.fr.bas.n.ht.ok3.im.OkHttp3RequestLog$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[Protocol.QUIC.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.fr.bas.n.ht.ok3.im.OkHttp3RequestLog$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
