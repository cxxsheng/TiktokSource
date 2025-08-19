package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gaj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175700gaj {
    public final Context LIZ;
    public final FrameLayout LIZIZ;
    public CountDownTimer LIZJ;
    public String LIZLLL;
    public View LJ;
    public C1185950grG LJFF;
    public Function0<Unit> LJI;

    public C1175700gaj(Context context, FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = frameLayout;
    }

    public static int LIZ(String str, int i) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                    return i;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.h.com210", "gcol", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("CommodityBrowseGoldCoinLinearLayout", e.toString());
            }
        }
        return i;
    }
}
