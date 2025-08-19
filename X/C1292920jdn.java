package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.RetrofitMetrics;

/* renamed from: X.0jdn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public /* synthetic */ class C1292920jdn {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RetrofitMetrics.EncryptType.values().length];
        LIZ = iArr;
        try {
            iArr[RetrofitMetrics.EncryptType.ENCRYPT_BOTH_QUERY_AND_BODY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.queryfilter.QueryFilterEngine$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[RetrofitMetrics.EncryptType.ENCRYPT_BODY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.queryfilter.QueryFilterEngine$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[RetrofitMetrics.EncryptType.ENCRYPT_QUERY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.fr.bas.n.queryfilter.QueryFilterEngine$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
