package X;

import android.graphics.Color;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0bxv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997880bxv {
    public static final /* synthetic */ int LIZ = 0;

    public static Integer LIZIZ(NearbyVideoAttribute.NearbyTags nearbyTags) {
        Double d;
        String str = null;
        if (nearbyTags != null) {
            d = nearbyTags.g;
            str = nearbyTags.f;
        } else {
            d = null;
        }
        return LIZLLL(d, str);
    }

    public static int LIZ(float f) {
        float f2 = 255;
        int i = (int) ((0.0f * f2) + 0.5f);
        return Color.argb((int) ((f * f2) + 0.5f), i, i, i);
    }

    public static int LIZJ(String str) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = 0;
        if (str == null) {
            return 0;
        }
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas1.ut.f.col68", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        }
    }

    public static Integer LIZLLL(Double d, String str) {
        double dDoubleValue;
        String strRemovePrefix;
        if (C0G0F.LIZ(str)) {
            if (d != null) {
                dDoubleValue = d.doubleValue();
            } else {
                dDoubleValue = 1.0d;
            }
            if (str == null) {
                strRemovePrefix = null;
            } else {
                try {
                    strRemovePrefix = StringsKt__StringsKt.removePrefix(str, (CharSequence) "#");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.ut.f.col68", "pacol", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            CharsKt.checkRadix(16);
            String string = Integer.toString((int) ((255.0f * dDoubleValue) + 0.5f), 16);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb.append(string);
            sb.append(strRemovePrefix);
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb)));
        }
        return null;
    }
}
