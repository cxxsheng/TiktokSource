package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;

/* renamed from: X.03f4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public /* synthetic */ class C939503f4 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AiContainerScene.values().length];
        try {
            iArr[AiContainerScene.MAIN_BOT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.hub1.dis22.SearchDisplayExtKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
