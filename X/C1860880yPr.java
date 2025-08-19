package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.rips.FastMediaState;

/* renamed from: X.0yPr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1860880yPr {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FastMediaState.Type.values().length];
        try {
            iArr[FastMediaState.Type.ExchangePicture.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ri.lis.vh.NewRipsSessionViewHolder$logFastMediaShow$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
