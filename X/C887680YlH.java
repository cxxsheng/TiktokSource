package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.discover.helper.ColorParseException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YlH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887680YlH {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(String colorString) {
        Intrinsics.checkNotNullParameter(colorString, "colorString");
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(colorString);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.h.col40", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, O.C("ColorParserWithMonitor parseColor ", colorString, " error."));
            throw new ColorParseException();
        }
    }
}
