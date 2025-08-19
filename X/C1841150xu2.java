package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xu2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841150xu2 extends AbstractC1838680xq3 {
    public final InterfaceC1841240xuB LIZIZ;
    public ConstraintLayout LIZJ;
    public ValueAnimator LIZLLL;

    public C1841150xu2(InterfaceC1841240xuB recPickerContext) {
        Intrinsics.checkNotNullParameter(recPickerContext, "recPickerContext");
        this.LIZIZ = recPickerContext;
    }

    @Override // X.AbstractC1838680xq3
    public final View LIZ(Context context) throws Throwable {
        ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1899, null, false);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ConstraintLayout) || (constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) == null) {
            return null;
        }
        this.LIZJ = constraintLayout;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.lph);
        String strValueOf = String.valueOf(C1490220om1.LIZ(this.LIZIZ));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.LIZIZ.getContext().getString(R.string.__res_0x7f114113, strValueOf));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ResUtilKt.getColor(R.color.__res_0x7f060f65)), 2, strValueOf.length() + 2, 17);
        textView.setText(spannableStringBuilder);
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-2, UnitExtKt.getDp2px(100.0f));
        }
        layoutParams.width = -2;
        layoutParams.height = UnitExtKt.getDp2px(100.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams);
        return constraintLayout;
    }
}
