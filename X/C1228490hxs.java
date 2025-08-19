package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;

/* renamed from: X.0hxs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1228490hxs {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SearchTouchDelegate.MoveType.values().length];
        try {
            iArr[SearchTouchDelegate.MoveType.X_MOVE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ut.SearchTouchDelegate$TouchDelegateImplSupportMove$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchTouchDelegate.MoveType.Y_MOVE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ut.SearchTouchDelegate$TouchDelegateImplSupportMove$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchTouchDelegate.MoveType.ALL_MOVE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.ut.SearchTouchDelegate$TouchDelegateImplSupportMove$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
