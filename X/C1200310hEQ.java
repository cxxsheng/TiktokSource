package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network.AiRequestState;

/* renamed from: X.0hEQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1200310hEQ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AiRequestState.values().length];
        try {
            iArr[AiRequestState.START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.mod.fee36.SearchAiStatusViewModule$observeAiNetModule$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AiRequestState.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ai.specificbiz.con.mod.fee36.SearchAiStatusViewModule$observeAiNetModule$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AiRequestState.FINISH.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.ai.specificbiz.con.mod.fee36.SearchAiStatusViewModule$observeAiNetModule$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
