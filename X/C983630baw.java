package X;

import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0baw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983630baw {
    public static C984040bbb LIZ(InterfaceC973680bKt pageContext, ElementGuideBubbleStruct bubble, View targetView, InterfaceC983990bbW interfaceC983990bbW, int i) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        if (C978920bTL.LIZJ(pageContext.getFragment())) {
            try {
                objCreateFailure = new C984040bbb(pageContext).LJFF(bubble, targetView, interfaceC983990bbW, i);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.com.bub.ele3", "s", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl == null) {
                return (C984040bbb) objCreateFailure;
            }
            interfaceC983990bbW.LIZJ(bubble, "show_exception");
            CrashlyticsWrapper.log(6, "TopToolEntranceManager", thM1869exceptionOrNullimpl.toString());
            return null;
        }
        interfaceC983990bbW.LIZJ(bubble, "fragment_invalid");
        return null;
    }
}
