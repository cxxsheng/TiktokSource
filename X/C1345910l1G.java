package X;

import android.graphics.Color;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0l1G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1345910l1G {
    public static final Regex LIZ = new Regex("rgb\\((\\d{1,3}),\\s*(\\d{1,3}),\\s*(\\d{1,3})\\)");
    public static final Regex LIZIZ = new Regex("rgba\\((\\d{1,3}),\\s*(\\d{1,3}),\\s*(\\d{1,3}),\\s*((0|1)(\\.\\d+)?)\\)");

    public static int LIZIZ(String str) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = 0;
        if (str == null) {
            return 0;
        }
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.p.dit.uti.col68", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        }
    }

    public static int LIZ(String str) {
        Object obj = null;
        if (str != null) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                return LIZIZ(str);
            }
        } else {
            str = "";
        }
        try {
            MatchResult matchResultMatchEntire = LIZ.matchEntire(str);
            if (matchResultMatchEntire != null) {
                MatchResult.Destructured destructured = matchResultMatchEntire.getDestructured();
                return Color.rgb(Integer.parseInt(destructured.getMatch().getGroupValues().get(1)), Integer.parseInt(destructured.getMatch().getGroupValues().get(2)), Integer.parseInt(destructured.getMatch().getGroupValues().get(3)));
            }
            MatchResult matchResultMatchEntire2 = LIZIZ.matchEntire(str);
            if (matchResultMatchEntire2 != null) {
                MatchResult.Destructured destructured2 = matchResultMatchEntire2.getDestructured();
                return Color.argb(MathKt__MathJVMKt.roundToInt(Float.parseFloat(destructured2.getMatch().getGroupValues().get(4)) * 255), Integer.parseInt(destructured2.getMatch().getGroupValues().get(1)), Integer.parseInt(destructured2.getMatch().getGroupValues().get(2)), Integer.parseInt(destructured2.getMatch().getGroupValues().get(3)));
            }
            return ViewCompat.MEASURED_STATE_MASK;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.p.dit.uti.col68", "parseRgbColor", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Object obj2 = (Void) obj;
            if (obj2 != null) {
                return ((Number) obj2).intValue();
            }
            return ViewCompat.MEASURED_STATE_MASK;
        }
    }
}
