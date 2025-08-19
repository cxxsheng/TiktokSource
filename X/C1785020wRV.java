package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.ui.DragEndStatus;

/* renamed from: X.0wRV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1785020wRV {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DragEndStatus.values().length];
        try {
            iArr[DragEndStatus.REAL_LEFT_SLIDE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.FeedC2EntryLongPressPopupWindow$setViewStatus$7$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DragEndStatus.REAL_RIGHT_SLIDE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ui.FeedC2EntryLongPressPopupWindow$setViewStatus$7$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
