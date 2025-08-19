package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.visualsearch.model.MobType;

/* renamed from: X.0UI8, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UI8 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MobType.values().length];
        try {
            iArr[MobType.DECONSTRUCT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.VisualIntermediateActivity$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MobType.VISUAL_TEXT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.vis1.VisualIntermediateActivity$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
