package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.newhubble.ability.EventType;

/* renamed from: X.0gyl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1190600gyl {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EventType.values().length];
        try {
            iArr[EventType.APPEND_SEARCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.hub1.abi.ResultPageAiAdapterAbility$onAllAbilitiesAttached$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EventType.START_NEW_SEARCH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ai.specificbiz.bi.hub1.abi.ResultPageAiAdapterAbility$onAllAbilitiesAttached$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EventType.REFRESH_CURRENT_PAGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.ai.specificbiz.bi.hub1.abi.ResultPageAiAdapterAbility$onAllAbilitiesAttached$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
