package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;

/* renamed from: X.0T7Q, reason: invalid class name */
/* loaded from: classes11.dex */
public /* synthetic */ class C0T7Q {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InfiniPackMode.values().length];
        try {
            iArr[InfiniPackMode.SINGLE_IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.mu.bea6.InfiniAbstractSlidesMusicBeatStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
