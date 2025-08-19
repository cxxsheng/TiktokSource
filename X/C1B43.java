package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;

/* renamed from: X.1B43, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1B43 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PullType.values().length];
        try {
            iArr[PullType.EXPIRED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.mob.bu.MLChannelCardMobKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PullType.FIRST_REQUEST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ml.vi.cha1.mob.bu.MLChannelCardMobKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PullType.LOGIN_CHANGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ml.vi.cha1.mob.bu.MLChannelCardMobKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PullType.PERSONAL_RECOMMEND_CHANGE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ml.vi.cha1.mob.bu.MLChannelCardMobKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
