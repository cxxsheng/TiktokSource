package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.filter.view.api.FilterBoxActionType;

/* renamed from: X.0UHl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C773940UHl {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FilterBoxActionType.values().length];
        try {
            iArr[FilterBoxActionType.BUILTIN_CLICK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.rec1.fi.pa.FilterPanelViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FilterBoxActionType.INSERT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cre.rec1.fi.pa.FilterPanelViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FilterBoxActionType.REMOVE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.cre.rec1.fi.pa.FilterPanelViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
