package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.091p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23474091p {
    public static final int LIZ = (int) DuxUnitExtensionKt.LJ(-4);

    public static final View LIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.sha.iim", "finvbidsaf1", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ("findViewById getError");
            return null;
        }
    }
}
