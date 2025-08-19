package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sharer.model.VisualMode;

/* renamed from: X.0eJ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public /* synthetic */ class C1087830eJ0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VisualMode.values().length];
        try {
            iArr[VisualMode.light.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha13.ui.SharePanelIconModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
