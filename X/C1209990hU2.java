package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.SearchAiEntityViewModel;

/* renamed from: X.0hU2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1209990hU2 {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[RequestType.values().length];
        try {
            iArr[RequestType.LOAD_MORE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.ent1.mod.SearchAiEntityDataHandlerModule$ReqParamInterceptor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RequestType.REFRESH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ai.specificbiz.bi.ent1.mod.SearchAiEntityDataHandlerModule$ReqParamInterceptor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RequestType.RAW_REQUEST.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.ai.specificbiz.bi.ent1.mod.SearchAiEntityDataHandlerModule$ReqParamInterceptor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[SearchAiEntityViewModel.EvaluationTab.values().length];
        try {
            iArr2[SearchAiEntityViewModel.EvaluationTab.RECOMMEND.ordinal()] = 1;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sea.ai.specificbiz.bi.ent1.mod.SearchAiEntityDataHandlerModule$ReqParamInterceptor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[SearchAiEntityViewModel.EvaluationTab.COMPLAINT.ordinal()] = 2;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.sea.ai.specificbiz.bi.ent1.mod.SearchAiEntityDataHandlerModule$ReqParamInterceptor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
