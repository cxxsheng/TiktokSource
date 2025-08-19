package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.navigator.AiNavigatorScene;

/* renamed from: X.0UJD, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UJD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AiNavigatorScene.values().length];
        try {
            iArr[AiNavigatorScene.CHAT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.pag.v2.navigator.AiNavigatorRootModule$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
