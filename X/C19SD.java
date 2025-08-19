package X;

import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformPhase;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformPriority;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.19SD, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19SD extends MensaTransformParent {
    public static final C19SD b = new C19SD();
    public static final MensaTransformPriority c = MensaTransformPriority.TOGGLE;
    public static final MensaTransformPhase d = MensaTransformPhase.BEFORE_LAYOUT;

    @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
    public final boolean LJFF(MensaContext mContext, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
    public final MensaTransformPhase LIZIZ() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
    public final MensaTransformPriority LIZJ() {
        return c;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007f A[PHI: r16
      0x007f: PHI (r16v2 boolean) = (r16v0 boolean), (r16v3 boolean) binds: [B:32:0x007c, B:17:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0168  */
    @Override // com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(com.ss.android.ugc.aweme.feed.mensa.model.MensaContext r18, com.ss.android.ugc.aweme.feed.model.Aweme r19) {
        /*
            Method dump skipped, instructions count: 789
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19SD.LJI(com.ss.android.ugc.aweme.feed.mensa.model.MensaContext, com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public static SpannableStringBuilder LJII(MensaContext mContext, String originalText, boolean z, int i, Integer num) {
        CenterImageSpan centerImageSpan;
        Drawable drawable;
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(originalText, "originalText");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(originalText);
        if (z) {
            if (num != null && (drawable = ContextCompat.getDrawable(C19RT.LIZJ(mContext), i)) != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                InterfaceC987230bgk interfaceC987230bgkLJFF = C21620319cc.LIZIZ.LJFF();
                if (interfaceC987230bgkLJFF == FeedFontMode.SCALE_100) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else if (interfaceC987230bgkLJFF == FeedFontMode.SCALE_115) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else if (interfaceC987230bgkLJFF == FeedFontMode.SCALE_130) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                drawableMutate.setBounds(0, 0, iRoundToInt, iRoundToInt);
                DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C19RT.LIZJ(mContext), num.intValue()));
                centerImageSpan = new CenterImageSpan(drawableMutate);
            } else {
                centerImageSpan = new CenterImageSpan(C19RT.LIZJ(mContext), i);
            }
            spannableStringBuilder.append((CharSequence) ">");
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableStringBuilder, ">", 0, false, 6, (Object) null);
            spannableStringBuilder.setSpan(centerImageSpan, iIndexOf$default, iIndexOf$default + 1, 33);
        }
        return spannableStringBuilder;
    }
}
