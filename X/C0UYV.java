package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.InitiativeLoadType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UYV, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UYV {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InitiativeLoadType.values().length];
        try {
            iArr[InitiativeLoadType.REFRESH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.les.pre68.initiative.InitiativeLoadMorePresenter$initComponent$1$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InitiativeLoadType.LOAD_MORE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.cla.les.pre68.initiative.InitiativeLoadMorePresenter$initComponent$1$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InitiativeLoadType.LOAD_LATEST.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.cla.les.pre68.initiative.InitiativeLoadMorePresenter$initComponent$1$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
