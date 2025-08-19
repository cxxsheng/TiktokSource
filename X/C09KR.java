package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lvideo.theater.model.PageEntityType;

/* renamed from: X.09KR, reason: invalid class name */
/* loaded from: classes45.dex */
public /* synthetic */ class C09KR {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PageEntityType.values().length];
        try {
            iArr[PageEntityType.Channel.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.LVTheaterPageFragmentV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PageEntityType.Page.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lv.th.LVTheaterPageFragmentV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
