package X;

import com.bytedance.android.live.profit.fansclub.widget.entrance.mvistate.EntranceAnimState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.17Yf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public /* synthetic */ class C21089817Yf {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EntranceAnimState.values().length];
        try {
            iArr[EntranceAnimState.FOLLOWED_SHOWING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.fan1.w.ent.mvi.SingleEcomFansClubMVIView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
