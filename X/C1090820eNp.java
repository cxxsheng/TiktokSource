package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelExpandableCommonItemView;

/* renamed from: X.0eNp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public /* synthetic */ class C1090820eNp {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LongPressPanelExpandableCommonItemView.State.values().length];
        try {
            iArr[LongPressPanelExpandableCommonItemView.State.COLLAPSED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.ui.fra1.LongPressPanelExpandableCommonItemView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressPanelExpandableCommonItemView.State.EXPANDED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.lon1.ui.fra1.LongPressPanelExpandableCommonItemView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
