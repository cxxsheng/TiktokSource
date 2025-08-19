package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;

/* renamed from: X.0c6i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C1003330c6i {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IEnterTabPredict.SCENE.values().length];
        try {
            iArr[IEnterTabPredict.SCENE.SCENE_BEFORE_FORMER_PAGE_STOP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.bot34.GroupBuyHomeTab$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IEnterTabPredict.SCENE.SCENE_ON_PAGE_SCROLL_START_LOADING_OFFSET.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.not1.bot34.GroupBuyHomeTab$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
