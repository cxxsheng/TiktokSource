package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.widget.PriceWithExtraInfoTextView;
import com.ss.android.ugc.aweme.widget.UnderlinePriceTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YJy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C876510YJy {
    public final View LIZ;
    public final Integer LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;
    public int LJI;
    public final PriceWithExtraInfoTextView LJII;
    public final TextView LJIIIIZZ;
    public final UnderlinePriceTextView LJIIIZ;
    public final int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;

    public final void LJ() {
        PriceWithExtraInfoTextView priceWithExtraInfoTextView = this.LJII;
        if (priceWithExtraInfoTextView != null) {
            priceWithExtraInfoTextView.setVisibility(8);
        }
        UnderlinePriceTextView underlinePriceTextView = this.LJIIIZ;
        if (underlinePriceTextView != null) {
            underlinePriceTextView.setVisibility(8);
        }
        TextView textView = this.LJIIIIZZ;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public final void LIZLLL() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        int i;
        int i2;
        int i3;
        int width;
        TextView textView;
        this.LJIIL = (this.LIZ.getWidth() - this.LIZ.getPaddingLeft()) - this.LIZ.getPaddingRight();
        C0YN1 c0yn1LJI = C0YN2.LJI(this.LJII);
        C0YN1 c0yn1LJI2 = C0YN2.LJI(this.LJIIIIZZ);
        ViewGroup.LayoutParams layoutParams2 = this.LJII.getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        } else {
            marginLayoutParams = null;
        }
        UnderlinePriceTextView underlinePriceTextView = this.LJIIIZ;
        if (underlinePriceTextView != null) {
            layoutParams = underlinePriceTextView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams2 = null;
        }
        ViewGroup.LayoutParams layoutParams3 = this.LJIIIIZZ.getLayoutParams();
        if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
        } else {
            marginLayoutParams3 = null;
        }
        if (marginLayoutParams != null) {
            i = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
        } else {
            i = 0;
        }
        if (marginLayoutParams2 != null) {
            i2 = marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin;
        } else {
            i2 = 0;
        }
        if (marginLayoutParams3 != null) {
            i3 = marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin;
        } else {
            i3 = 0;
        }
        int i4 = c0yn1LJI.LIZ + c0yn1LJI2.LIZ + i + i3;
        UnderlinePriceTextView underlinePriceTextView2 = this.LJIIIZ;
        if (underlinePriceTextView2 != null) {
            width = underlinePriceTextView2.getWidth();
        } else {
            width = 0;
        }
        int i5 = width + i2;
        if (i4 > this.LJIIL) {
            this.LJIIIIZZ.setVisibility(8);
        }
        for (View view : DitoUIUtils.INSTANCE.getChildren(this.LJII)) {
            if ((view instanceof TextView) && (textView = (TextView) view) != null) {
                textView.setIncludeFontPadding(false);
            }
        }
        UnderlinePriceTextView underlinePriceTextView3 = this.LJIIIZ;
        if ((underlinePriceTextView3 != null && underlinePriceTextView3.getWidth() == 0) || this.LJIIL - i4 > i5) {
            return;
        }
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.leftMargin = 0;
        }
        UnderlinePriceTextView underlinePriceTextView4 = this.LJIIIZ;
        if (underlinePriceTextView4 != null) {
            underlinePriceTextView4.setVisibility(4);
        }
        UnderlinePriceTextView underlinePriceTextView5 = this.LJIIIZ;
        if (underlinePriceTextView5 == null) {
            return;
        }
        underlinePriceTextView5.setText("");
    }

    public static int LIZIZ(String str) throws NumberFormatException {
        Integer numValueOf;
        if (str == null) {
            return 0;
        }
        try {
            numValueOf = Integer.valueOf(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.sea103", "gpri1", "java/lang/Exception", ProfileManager.VERSION);
            numValueOf = 0;
        }
        Intrinsics.checkNotNull(numValueOf);
        return numValueOf.intValue();
    }

    public static int LIZJ(int i, String str) {
        try {
            i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.sea103", "gtecol", "java/lang/Exception", ProfileManager.VERSION);
            return i;
        }
    }

    public C876510YJy(View mContainer, Integer num) {
        Intrinsics.checkNotNullParameter(mContainer, "mContainer");
        this.LIZ = mContainer;
        this.LIZIZ = num;
        this.LIZJ = 10.0f;
        this.LIZLLL = 18.0f;
        this.LJ = 13.0f;
        this.LJFF = 10.0f;
        this.LJI = (int) C938603ev.LIZ(2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mContainer, R.id.y_3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        PriceWithExtraInfoTextView priceWithExtraInfoTextView = (PriceWithExtraInfoTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJII = priceWithExtraInfoTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mContainer, R.id.wr0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIIIIZZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJIIIZ = (UnderlinePriceTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mContainer, R.id._3sa_res_0x7f0ac141);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(priceWithExtraInfoTextView.getContext(), R.color.__res_0x7f060156);
        this.LJIIJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        this.LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mContainer.getContext(), R.color.__res_0x7f060187);
        priceWithExtraInfoTextView.LJII(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        priceWithExtraInfoTextView.setPricePadding(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0359  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r21, com.ss.android.ugc.aweme.search.mob.ItemMobParam r22) {
        /*
            Method dump skipped, instructions count: 863
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C876510YJy.LIZ(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, com.ss.android.ugc.aweme.search.mob.ItemMobParam):void");
    }
}
