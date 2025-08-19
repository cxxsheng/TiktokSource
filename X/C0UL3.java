package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.visualsearch.ui.SlideType;

/* renamed from: X.0UL3, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UL3 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SlideType.values().length];
        try {
            iArr[SlideType.LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.fra.VisualSearchResultMainFragment$resultPanelSlideListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SlideType.RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.vis1.fra.VisualSearchResultMainFragment$resultPanelSlideListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
