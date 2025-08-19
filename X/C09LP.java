package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lvideo.filter.viewbinder.CardEventType;

/* renamed from: X.09LP, reason: invalid class name */
/* loaded from: classes45.dex */
public /* synthetic */ class C09LP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CardEventType.values().length];
        try {
            iArr[CardEventType.CLICK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.fi.TheaterFilterFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CardEventType.SHOW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lv.fi.TheaterFilterFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
