package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;

/* renamed from: X.1B3y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2203031B3y {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PullType.values().length];
        try {
            iArr[PullType.LOAD_MORE_OUTER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.rep.par2.OutFlowParams$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
