package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;

/* renamed from: X.0aIq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C933970aIq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IEnterTabPredict.SCENE.values().length];
        try {
            iArr[IEnterTabPredict.SCENE.SCENE_BEFORE_FORMER_PAGE_STOP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.sin20.LiveHomeTab$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IEnterTabPredict.SCENE.SCENE_ON_PAGE_SCROLL_START.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xt.sin20.LiveHomeTab$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
