package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;

/* renamed from: X.03ex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public /* synthetic */ class C938803ex {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AiContainerScene.values().length];
        try {
            iArr[AiContainerScene.HUBBLE_NEW_FEED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.car.q.str14.AiVideoStructRootModule$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AiContainerScene.HUBBLE_FULL_PAGE_GENERAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ai.specificbiz.con.car.q.str14.AiVideoStructRootModule$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
