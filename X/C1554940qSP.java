package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.logger.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import kotlin.TypeCastException;

/* renamed from: X.0qSP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554940qSP implements Logger {
    @Override // com.bytedance.geckox.logger.Logger
    public final void w(String str, String str2, Throwable th) {
    }

    @Override // com.bytedance.geckox.logger.Logger
    public final void w(String str, String str2) {
        try {
            ALog.w(str, str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gec5.log3.DefaultLogger", "w", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.geckox.logger.Logger
    public final void d(String str, Object... objArr) {
        try {
            if (objArr.length == 1) {
                Object obj = objArr[0];
                if (obj instanceof String) {
                    if (obj != null) {
                        ALog.i(str, (String) obj);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                }
            }
            C345870DaQ c345870DaQ = C345870DaQ.LIZIZ;
            ALog.i(str, C345870DaQ.LIZIZ.LIZ.toJson(objArr));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gec5.log3.DefaultLogger", "d", "java/lang/Throwable", ProfileManager.VERSION);
            if (objArr.length == 1) {
                Object obj2 = objArr[0];
                if ((obj2 instanceof String) && obj2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                }
            }
        }
    }

    @Override // com.bytedance.geckox.logger.Logger
    public final void e(String str, String str2, Throwable th) {
        try {
            ALog.e(str, str2, th);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.gec5.log3.DefaultLogger", "e", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
