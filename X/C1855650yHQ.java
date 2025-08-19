package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0yHQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855650yHQ {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(C504940JkP c504940JkP) {
        Object objCreateFailure;
        Object obj = null;
        if (c504940JkP == null) {
            return null;
        }
        try {
            objCreateFailure = new Gson().toJson(c504940JkP);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.im.db.ind4", "ind1stacon55str", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static C504940JkP LIZIZ(String str) {
        Object objCreateFailure;
        Object obj = null;
        if (str == null) {
            return null;
        }
        try {
            objCreateFailure = (C504940JkP) new Gson().fromJson(str, C504940JkP.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.im.db.ind4", "str7ind1stacon", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C504940JkP) obj;
    }

    public static C504950JkQ LIZJ(String str) {
        Object objCreateFailure;
        Object obj = null;
        if (str == null) {
            return null;
        }
        try {
            objCreateFailure = (C504950JkQ) new Gson().fromJson(str, C504950JkQ.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.im.db.ind4", "str7sup6stacon", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C504950JkQ) obj;
    }
}
