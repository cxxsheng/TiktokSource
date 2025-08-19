package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.main.IMainActivity;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03VJ, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03VJ {
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean LIZ(IMainActivity currentActivity) {
        Intrinsics.checkNotNullParameter(currentActivity, "currentActivity");
        try {
            AbstractC21647719h2.w.getClass();
            String currentPagerName = C565630M0g.LIZ((FragmentActivity) currentActivity).getCurrentPagerName();
            C856410Xbw.LIZJ("isInFeed pageName: " + currentPagerName);
            return Intrinsics.areEqual(currentPagerName, "page_feed");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.di.loc18.han1.hom63", "isinfe", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C856410Xbw.LIZJ("isInFeed error. message: " + thM1869exceptionOrNullimpl.getMessage() + ". cause: " + thM1869exceptionOrNullimpl.getCause());
                return false;
            }
            return false;
        }
    }

    public static final String LIZIZ(String originLoc, String prefix) {
        Intrinsics.checkNotNullParameter(originLoc, "originLoc");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (originLoc.length() <= prefix.length()) {
            C856410Xbw.LIZJ("sub loc failed originLoc:" + originLoc + ". prefix:" + prefix);
            return null;
        }
        try {
            String strSubstring = originLoc.substring(prefix.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            C856410Xbw.LIZJ("sub loc success originLoc:" + originLoc + ". prefix:" + prefix + " result:" + strSubstring);
            return strSubstring;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.di.loc18.han1.hom63", "subloc7strsaf1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C856410Xbw.LIZJ("sub loc failed originLoc:" + originLoc + ". prefix:" + prefix + " throw:" + thM1869exceptionOrNullimpl);
            }
            return null;
        }
    }
}
