package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mix.refactor.dialog.header.AbsDialogHeader;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XDp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C849380XDp extends AbsDialogHeader {
    public final RelativeLayout LJIIIZ;
    public final View LJIIJ;
    public final DuxTextView LJIIJJI;
    public final View LJIIL;
    public final DuxTextView LJIILIIL;
    public final DuxTextView LJIILJJIL;
    public final DuxImageView LJIILL;
    public final ImageView LJIILLIIL;
    public final DuxTextView LJIIZILJ;
    public final DuxTextView LJIJ;
    public final DuxTextView LJIJI;
    public final DuxTextView LJIJJ;
    public final AppCompatImageView LJIJJLI;
    public boolean LJIL;
    public Function1<? super View, Unit> LJJ;

    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.header.AbsDialogHeader
    public final int LJIIIIZZ() {
        return R.layout.__res_0x7f0d0a17;
    }

    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.header.AbsDialogHeader
    public final void LJI() {
        if (this.LIZIZ) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.TextPrimary);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.__res_0x7f06028c);
            DuxImageView duxImageView = this.LJIILL;
            if (duxImageView != null) {
                duxImageView.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            DuxTextView duxTextView = this.LJIILJJIL;
            if (duxTextView != null) {
                duxTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            DuxTextView duxTextView2 = this.LJIJI;
            if (duxTextView2 != null) {
                duxTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            DuxTextView duxTextView3 = this.LJIIJJI;
            if (duxTextView3 != null) {
                duxTextView3.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
            }
            DuxTextView duxTextView4 = this.LJIILIIL;
            if (duxTextView4 != null) {
                duxTextView4.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
            }
            ImageView imageView = this.LJIILLIIL;
            if (imageView != null) {
                imageView.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            ImageView imageView2 = this.LJIILLIIL;
            if (imageView2 != null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                float fApplyDimension = TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                gradientDrawable.setCornerRadii(new float[]{fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension});
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.BGInput));
                imageView2.setBackground(gradientDrawable);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0224  */
    @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.header.AbsDialogHeader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.ss.android.ugc.aweme.feed.model.Aweme r14, com.ss.android.ugc.aweme.feed.model.MixStruct r15) {
        /*
            Method dump skipped, instructions count: 768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C849380XDp.LJFF(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.MixStruct):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C849380XDp(Context context, boolean z, Function1<? super View, Unit> function1) {
        super(context, z, function1);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.f4e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIIIZ = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.f36);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJIIJJI = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.f3l);
        this.LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.uah);
        this.LJIILIIL = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.f2y);
        this.LJIILJJIL = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.eny);
        this.LJIILL = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.f4f);
        this.LJIILLIIL = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.c_x_res_0x7f0a19ab);
        this.LJIIZILJ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.f2g);
        this.LJIJ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.f40);
        this.LJIJI = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.f24);
        this.LJIJJ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.f3o);
        this.LJIJJLI = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.et6);
    }
}
