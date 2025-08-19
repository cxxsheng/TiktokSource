package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;

/* renamed from: X.0T7R, reason: invalid class name */
/* loaded from: classes11.dex */
public /* synthetic */ class C0T7R {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InfiniPackMode.values().length];
        try {
            iArr[InfiniPackMode.SINGLE_IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.inf.cal2.InfiniPublishEndingTaskCallback$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
