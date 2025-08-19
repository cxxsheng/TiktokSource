package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel;

/* renamed from: X.19QR, reason: invalid class name */
/* loaded from: classes40.dex */
public /* synthetic */ class C19QR {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SearchBarModel.SubClassType.values().length];
        try {
            iArr[SearchBarModel.SubClassType.COMMON.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.FeedSearchBarDataUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchBarModel.SubClassType.NORMAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ut.FeedSearchBarDataUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
