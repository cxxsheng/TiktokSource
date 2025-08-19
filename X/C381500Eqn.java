package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eqn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381500Eqn {
    public static final C381500Eqn LIZ = new C381500Eqn();

    public static String LIZIZ(Object obj) {
        Object objCreateFailure;
        if (obj == null) {
            return "";
        }
        try {
            objCreateFailure = GsonProvider.CC.get().getGson().toJson(obj);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use.in.ut.rel8", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static Object LIZ(String str, Class objectClass) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(objectClass, "objectClass");
        try {
            objCreateFailure = GsonProvider.CC.get().getGson().fromJson(str, objectClass);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use.in.ut.rel8", "fj", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            return null;
        }
        return objCreateFailure;
    }
}
