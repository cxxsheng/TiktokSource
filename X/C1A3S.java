package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.DnsResult;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1A3S, reason: invalid class name */
/* loaded from: classes41.dex */
public /* synthetic */ class C1A3S {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DnsResult.Source.values().length];
        LIZ = iArr;
        try {
            iArr[DnsResult.Source.HTTPDNS_CACHE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.OkHttp3DnsParserInterceptor$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[DnsResult.Source.LOCALDNS_CACHE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.ht.ok3.im.OkHttp3DnsParserInterceptor$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[DnsResult.Source.HTTPDNS_REQUEST.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.fr.bas.n.ht.ok3.im.OkHttp3DnsParserInterceptor$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[DnsResult.Source.LOCALDNS_REQUEST.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.fr.bas.n.ht.ok3.im.OkHttp3DnsParserInterceptor$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[DnsResult.Source.HTTPDNS_STALE_CACHE.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.fr.bas.n.ht.ok3.im.OkHttp3DnsParserInterceptor$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[DnsResult.Source.HARDCODE_IPS.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.fr.bas.n.ht.ok3.im.OkHttp3DnsParserInterceptor$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[DnsResult.Source.UNKNOWN.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.fr.bas.n.ht.ok3.im.OkHttp3DnsParserInterceptor$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
