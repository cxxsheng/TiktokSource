package X;

import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkPrecisionMatchDataContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1710, reason: invalid class name */
/* loaded from: classes39.dex */
public /* synthetic */ class AnonymousClass1710 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PkPrecisionMatchDataContext.MatchMsgStatus.values().length];
        try {
            iArr[PkPrecisionMatchDataContext.MatchMsgStatus.START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.vm.linkout.PkPrecisionMatchDataContext$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PkPrecisionMatchDataContext.MatchMsgStatus.OPPO_REJECT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.rev.im.pk.vm.linkout.PkPrecisionMatchDataContext$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PkPrecisionMatchDataContext.MatchMsgStatus.ALL_AGREE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.rev.im.pk.vm.linkout.PkPrecisionMatchDataContext$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
