package X;

import com.bytedance.android.live.profit.fansclub.widget.entrance.mvistate.EntranceAnimState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.17Ya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public /* synthetic */ class C21089317Ya {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EntranceAnimState.values().length];
        try {
            iArr[EntranceAnimState.FOLLOWED_TICKING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.fan1.w.ent.mvi.FollowMVIView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EntranceAnimState.FOLLOWED_HIDING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.pro9.fan1.w.ent.mvi.FollowMVIView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
