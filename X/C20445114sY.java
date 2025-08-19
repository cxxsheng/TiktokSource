package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tencent.wcdb.base.WCDBException;

/* renamed from: X.14sY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public /* synthetic */ class C20445114sY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[WCDBException.Level.values().length];
        try {
            iArr[WCDBException.Level.Fatal.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.db.wc.LocalWcdb2OpenHelper$exceptionTracer$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WCDBException.Level.Error.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.sto1.db.wc.LocalWcdb2OpenHelper$exceptionTracer$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
