package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IGv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468020IGv {
    public static int LIZ;

    static {
        new LinkedHashMap();
    }

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (C468010IGu.LIZLLL == null) {
                synchronized (C468010IGu.class) {
                    if (C468010IGu.LIZLLL == null) {
                        C468010IGu.LIZLLL = new C468010IGu(context);
                    }
                }
            }
            String strLIZ = C468010IGu.LIZLLL.LIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZ, "getString(...)");
            LIZ = Integer.parseInt(strLIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.paa.liv173", "insdve", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
