package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;

/* renamed from: X.0yPo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1860850yPo {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[UnreadState.UnreadStyle.values().length];
        try {
            iArr[UnreadState.UnreadStyle.Dot.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ri.lis.SessionDiffCallbackProviderKt$diffCallBack2$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UnreadState.UnreadStyle.Number.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.mod.ses.ri.lis.SessionDiffCallbackProviderKt$diffCallBack2$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
