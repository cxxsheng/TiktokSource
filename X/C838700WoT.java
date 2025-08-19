package X;

import android.content.res.ColorStateList;
import android.text.style.TextAppearanceSpan;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.bean.RichText;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0WoT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838700WoT {
    public static final TextAppearanceSpan LIZ(RichText richText, int i, int i2) {
        boolean z;
        boolean z2;
        String textColor;
        int iRoundToInt = i2;
        String textColor2 = richText.getTextColor();
        if (textColor2 != null && !StringsKt__StringsKt.isBlank(textColor2)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                String textColor3 = richText.getTextColor();
                if (textColor3 != null && !StringsKt__StringsKt.isBlank(textColor3)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    if (!StringsKt__StringsJVMKt.startsWith$default(richText.getTextColor(), "#", false, 2, null)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('#');
                        sb.append(richText.getTextColor());
                        textColor = StringBuilderCache.release(sb);
                    } else {
                        textColor = richText.getTextColor();
                    }
                    if (textColor.length() == 7 || textColor.length() == 9) {
                        i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor);
                    }
                }
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.les.vie.out9.cla21", "teapp10spa", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            }
        }
        if (richText.getTextSize() != null && richText.getTextSize().intValue() > 0) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, richText.getTextSize().floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        boolean zIsBold = richText.isBold();
        return new TextAppearanceSpan(null, zIsBold ? 1 : 0, iRoundToInt, ColorStateList.valueOf(i), null);
    }
}
