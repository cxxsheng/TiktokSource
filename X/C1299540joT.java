package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0joT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299540joT {
    public C1180380giH LIZ;

    public final View LIZ(Context context, int i, ViewGroup root) {
        View viewLIZ;
        C1180380giH c1180380giH;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(root, "root");
        try {
            c1180380giH = this.LIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.opt.poi165", "infv", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
        if (c1180380giH != null) {
            viewLIZ = c1180380giH.LIZ(i);
        } else {
            viewLIZ = null;
        }
        if (viewLIZ == null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, root, false);
        }
        return viewLIZ;
    }
}
