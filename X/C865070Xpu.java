package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Xpu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C865070Xpu {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:33:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final android.widget.TextView r8, final com.ss.android.ugc.aweme.feed.model.Aweme r9, final android.text.SpannableStringBuilder r10, final int r11, final kotlin.jvm.functions.Function0 r12) {
        /*
            java.lang.String r0 = "descView"
            r6 = r8
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "descSpanBuilder"
            r5 = r10
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.VideoAbstractOuterIconExperiment.LIZ()
            if (r0 != 0) goto L13
            return
        L13:
            r3 = r9
            if (r3 == 0) goto L6d
            com.ss.android.ugc.aweme.feed.model.search.VideoAbstract r4 = r3.videoAbstract
            if (r4 == 0) goto L6d
            android.content.Context r0 = r6.getContext()
            boolean r0 = X.C0Z8X.LIZ(r0)
            r2 = 0
            if (r0 == 0) goto L72
            com.ss.android.ugc.aweme.feed.model.search.Prefix r0 = r4.getPrefix()
            if (r0 == 0) goto L7d
            java.lang.String r1 = r0.getDescIconDark()
        L2f:
            com.ss.android.ugc.aweme.feed.model.search.Prefix r0 = r4.getPrefix()
            if (r0 == 0) goto L70
            java.lang.Integer r8 = r0.getDescIconWidth()
            if (r8 == 0) goto L70
            int r0 = r8.intValue()
            if (r0 <= 0) goto L70
        L41:
            com.ss.android.ugc.aweme.feed.model.search.Prefix r0 = r4.getPrefix()
            if (r0 == 0) goto L6e
            java.lang.Integer r10 = r0.getDescIconHeight()
            if (r10 == 0) goto L6e
            int r0 = r10.intValue()
            if (r0 <= 0) goto L6e
        L53:
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r1)
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            r1.bitmapConfig(r0)
            android.content.Context r0 = r6.getContext()
            r1.with(r0)
            X.0Y0x r2 = new X.0Y0x
            r7 = r12
            r9 = r11
            r2.<init>()
            r1.loadBitmap(r2)
        L6d:
            return
        L6e:
            r10 = r2
            goto L53
        L70:
            r8 = r2
            goto L41
        L72:
            com.ss.android.ugc.aweme.feed.model.search.Prefix r0 = r4.getPrefix()
            if (r0 == 0) goto L7d
            java.lang.String r1 = r0.getDescIcon()
            goto L2f
        L7d:
            r1 = r2
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C865070Xpu.LIZ(android.widget.TextView, com.ss.android.ugc.aweme.feed.model.Aweme, android.text.SpannableStringBuilder, int, kotlin.jvm.functions.Function0):void");
    }

    public static SpannableStringBuilder LIZJ(Context context, TextView descView, CharSequence charSeq, List list, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(descView, "descView");
        Intrinsics.checkNotNullParameter(charSeq, "charSeq");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSeq);
        if (list == null) {
            return spannableStringBuilder;
        }
        int length = spannableStringBuilder.length();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TextExtraStruct textExtraStruct = (TextExtraStruct) it.next();
            if (textExtraStruct.getType() == 11 || textExtraStruct.getType() == 30) {
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(textExtraStruct.getStart(), 0);
                int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(textExtraStruct.getEnd(), length);
                if (iCoerceAtLeast < iCoerceAtMost && iCoerceAtMost <= ((String) charSeq).length()) {
                    if (textExtraStruct.getType() == 11) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060976)), iCoerceAtLeast, iCoerceAtMost, 33);
                    } else if (textExtraStruct.getType() == 30) {
                        TextPaint paint = descView.getPaint();
                        Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                        z = z;
                        spannableStringBuilder.setSpan(new C0YNC(new C871580Y0z(paint, false, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0618b0), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0618b1), 0.0f, C850710XIs.LIZIZ(10), 0.0f, z)), iCoerceAtLeast, iCoerceAtMost, 33);
                    }
                }
            }
        }
        return spannableStringBuilder;
    }
}
