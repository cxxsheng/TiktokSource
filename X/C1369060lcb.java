package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.filter.view.internal.main.FilterViewAndBoxCombiner;

/* renamed from: X.0lcb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1369060lcb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FilterViewAndBoxCombiner.State.values().length];
        try {
            iArr[FilterViewAndBoxCombiner.State.FILTER_BOX_SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fi.v.in.mai.FilterViewAndBoxCombiner$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FilterViewAndBoxCombiner.State.FILTER_VIEW_SHOW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fi.v.in.mai.FilterViewAndBoxCombiner$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FilterViewAndBoxCombiner.State.HIDE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fi.v.in.mai.FilterViewAndBoxCombiner$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
