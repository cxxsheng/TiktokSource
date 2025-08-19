package X;

import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.RecommendMissionCardBody;

/* renamed from: X.0cri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032470cri {
    public static final void LIZ(RecommendMissionCardBody recommendMissionCardBody, String str) {
        String string;
        Integer missionSource;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (recommendMissionCardBody != null && (missionSource = recommendMissionCardBody.getMissionSource()) != null) {
            string = missionSource.toString();
        } else {
            string = null;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("task_source", string);
        c1849320y7D.LJJIFFI("log_extra", str);
        C1866710yZG.LJFF("recommend_task_click", c1849320y7D.builder());
    }
}
