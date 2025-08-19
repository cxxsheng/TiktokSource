package X;

import Y.AContinuationS683S0100000_38;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.survey.SurveyApi;
import com.ss.android.ugc.aweme.profile.widgets.popview.SurveyDeterminedPopViewTask;
import com.ss.android.ugc.quota.BDNetworkTagManager;

/* renamed from: X.0G8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414900G8n {
    public static volatile C414900G8n LIZIZ;
    public C11F2 LIZ;

    public C414900G8n() {
        if (LIZIZ == null) {
        } else {
            throw new RuntimeException("Illegal access.");
        }
    }

    public static C414900G8n LIZ() {
        if (LIZIZ == null) {
            synchronized (C414900G8n.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C414900G8n();
                }
            }
        }
        return LIZIZ;
    }

    public final void LIZIZ(SurveyDeterminedPopViewTask.AnonymousClass1 anonymousClass1) {
        SurveyApi.SurveyRetrofit surveyRetrofit = SurveyApi.LIZ;
        try {
            Task<C11F5> surveyData = SurveyApi.LIZ.getSurveyData((String) BDNetworkTagManager.getInstance().buildBDNetworkTag(anonymousClass1).second);
            if (surveyData != null) {
                surveyData.continueWith(new AContinuationS683S0100000_38(this, 9));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.sur5.sur6", "fetsur3d", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
