package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntFeedItemType;

/* renamed from: X.09FU, reason: invalid class name */
/* loaded from: classes45.dex */
public /* synthetic */ class C09FU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EntFeedItemType.values().length];
        try {
            iArr[EntFeedItemType.LONG_VIDEO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.fac.blo.rec2.sub4.bot.BottomEntertainmentCollectPresenter$onBindInner$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EntFeedItemType.SERIES.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lv.th.new5.fac.blo.rec2.sub4.bot.BottomEntertainmentCollectPresenter$onBindInner$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EntFeedItemType.APPOINT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.lv.th.new5.fac.blo.rec2.sub4.bot.BottomEntertainmentCollectPresenter$onBindInner$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
