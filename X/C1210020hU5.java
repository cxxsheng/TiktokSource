package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.SearchAiEntityViewModel;

/* renamed from: X.0hU5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1210020hU5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SearchAiEntityViewModel.EvaluationTab.values().length];
        try {
            iArr[SearchAiEntityViewModel.EvaluationTab.RECOMMEND.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.ent1.mod.SearchAiEntityDataHandlerModule$RespHandler$onRefresh$viewModel$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchAiEntityViewModel.EvaluationTab.COMPLAINT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ai.specificbiz.bi.ent1.mod.SearchAiEntityDataHandlerModule$RespHandler$onRefresh$viewModel$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
