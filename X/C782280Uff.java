package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ilasdk.jni.SearchTypeEx;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0Uff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782280Uff {
    public static final SearchTypeEx LIZ(Integer num) {
        Object objCreateFailure;
        if (num != null) {
            num.intValue();
            try {
                objCreateFailure = SearchTypeEx.swigToEnum(num.intValue());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.als.sea.rep.im.DefaultILASearchRepositoryKt", "toSearchType", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            SearchTypeEx searchTypeEx = (SearchTypeEx) objCreateFailure;
            if (searchTypeEx == null) {
                return SearchTypeEx.SearchTypeExAll;
            }
            return searchTypeEx;
        }
        return SearchTypeEx.SearchTypeExAll;
    }
}
