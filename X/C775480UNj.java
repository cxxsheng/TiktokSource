package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.activity.AiChatActivityStateModelValue;

/* renamed from: X.0UNj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C775480UNj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AiChatActivityStateModelValue.values().length];
        try {
            iArr[AiChatActivityStateModelValue.PAUSE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.mod.sta3.AiChatDynamicStateProcessor$stateConflictMap$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AiChatActivityStateModelValue.RESUME.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ai.specificbiz.con.mod.sta3.AiChatDynamicStateProcessor$stateConflictMap$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
