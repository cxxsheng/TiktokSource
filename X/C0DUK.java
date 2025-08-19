package X;

import com.bytedance.android.shopping.feedbackpanel.enums.WhereType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0DUK, reason: invalid class name */
/* loaded from: classes53.dex */
public /* synthetic */ class C0DUK {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[WhereType.values().length];
        try {
            iArr[WhereType.GROUP_TOP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.feedbackpanel.vie.PanelRVVH$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WhereType.GROUP_MID.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.feedbackpanel.vie.PanelRVVH$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WhereType.GROUP_BOTTOM.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.sh.feedbackpanel.vie.PanelRVVH$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WhereType.GROUP_ONLY_ONE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.sh.feedbackpanel.vie.PanelRVVH$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
