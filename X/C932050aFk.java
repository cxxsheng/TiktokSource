package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.xtab.newtab.view.LiveMultiTabScene;

/* renamed from: X.0aFk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C932050aFk {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveMultiTabScene.values().length];
        try {
            iArr[LiveMultiTabScene.REVISIT_MULTI_TAB.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.revisitarea.mul.ui.MainLiveMultiTabCommonVH$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveMultiTabScene.TOP_BAR_MULTI_TAB.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xt.new10.revisitarea.mul.ui.MainLiveMultiTabCommonVH$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
