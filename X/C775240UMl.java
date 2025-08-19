package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.cocreate.util.CoCreatorRuleInfoPanelHelper;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;

/* renamed from: X.0UMl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C775240UMl {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[FeedFontMode.values().length];
        try {
            iArr[FeedFontMode.SCALE_100.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.coc.uti.CoCreatorRuleInfoPanelHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedFontMode.SCALE_115.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.coc.uti.CoCreatorRuleInfoPanelHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[CoCreatorRuleInfoPanelHelper.BottomActionViewStyle.values().length];
        try {
            iArr2[CoCreatorRuleInfoPanelHelper.BottomActionViewStyle.FEED_WITH_PERMISSION.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.coc.uti.CoCreatorRuleInfoPanelHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
