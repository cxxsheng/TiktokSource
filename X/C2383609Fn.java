package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntFeedItemType;

/* renamed from: X.09Fn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public /* synthetic */ class C2383609Fn {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EntFeedItemType.values().length];
        try {
            iArr[EntFeedItemType.SERIES.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.mo.RecommendFeedAwemeModel$getPlayModel$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
