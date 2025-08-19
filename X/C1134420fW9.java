package X;

import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckybird.incentive.component.pendant.CustomTypefaceSpan;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import java.util.Iterator;
import java.util.List;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0fW9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134420fW9 {
    public static CharSequence LIZ(List list) {
        boolean z;
        String strLIZJ;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        Typeface typefaceLIZLLL;
        if (list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1134410fW8 c1134410fW8 = (C1134410fW8) it.next();
            if (c1134410fW8 != null) {
                try {
                    strLIZJ = c1134410fW8.LIZJ();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luckybird.inc4.com3.pen1.PendantDataKt", "gespa1str", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("append string failed: textAttr=");
                    sb.append(c1134410fW8);
                    sb.append(", t=");
                    sb.append(th);
                    ALog.e("ui_data", StringBuilderCache.release(sb));
                }
            } else {
                strLIZJ = null;
            }
            if (strLIZJ != null && strLIZJ.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                SpannableString spannableString = new SpannableString(strLIZJ);
                String strLIZLLL = c1134410fW8.LIZLLL();
                if (strLIZLLL != null && strLIZLLL.length() != 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!z3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c1134410fW8.LIZLLL())), 0, strLIZJ.length(), 33);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(MathKt__MathJVMKt.roundToInt(c1134410fW8.LJ() * 1.0f), true), 0, strLIZJ.length(), 33);
                if (c1134410fW8.LIZIZ()) {
                    i = 1;
                } else {
                    i = 0;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(i), 0, strLIZJ.length(), 33);
                String strLIZ = c1134410fW8.LIZ();
                if (strLIZ != null && strLIZ.length() != 0) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (!z4 && (typefaceLIZLLL = UIExtKt.LIZLLL(strLIZ)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new CustomTypefaceSpan(typefaceLIZLLL), 0, strLIZJ.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
            }
        }
        return spannableStringBuilder;
    }
}
