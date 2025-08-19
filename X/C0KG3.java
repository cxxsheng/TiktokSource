package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.SearchAiEntityViewModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KG3, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KG3 {
    public static SearchAiEntityViewModel LIZ(FragmentActivity activity) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Object obj = null;
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        try {
            objCreateFailure = (SearchAiEntityViewModel) new ViewModelProvider(activity).get(SearchAiEntityViewModel.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.bi.ent1.SearchAiEntityViewModel$Companion", "gvmod", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (SearchAiEntityViewModel) obj;
    }
}
