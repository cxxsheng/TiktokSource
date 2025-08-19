package X;

import android.view.ViewGroup;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.discover.commodity.PriceTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0YF0, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YF0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0YF2 a;
    public final /* synthetic */ Integer b;
    public final /* synthetic */ String c;

    public C0YF0(C0YF2 c0yf2, Integer num, String str) {
        this.a = c0yf2;
        this.b = num;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C0YF2 c0yf2 = this.a;
        c0yf2.LIZLLL = c0yf2.LIZ.getMeasuredWidth();
        C0YF2 c0yf22 = this.a;
        Integer num = this.b;
        PriceTextView priceTextView = c0yf22.LIZIZ;
        if (num != null) {
            priceTextView.setVisibility(0);
            priceTextView.LIZLLL(c0yf22.LJFF, c0yf22.LJI, c0yf22.LJII, num.intValue(), c0yf22.LJ);
        } else {
            priceTextView.setVisibility(8);
        }
        C0YF2 c0yf23 = this.a;
        String str = this.c;
        DmtTextView dmtTextView = c0yf23.LIZJ;
        if (str != null) {
            dmtTextView.setText(str);
            PriceTextView priceTextView2 = c0yf23.LIZIZ;
            ViewGroup.LayoutParams layoutParams = priceTextView2.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                i = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            } else {
                i = 0;
            }
            c0yf23.LIZLLL -= C0YN2.LJFF(priceTextView2).getFirst().intValue() + i;
            int iIntValue = c0yf23.LIZLLL - C0YN2.LJFF(dmtTextView).getFirst().intValue();
            if (iIntValue >= 0) {
                dmtTextView.setVisibility(0);
                c0yf23.LIZLLL = iIntValue;
                return;
            } else {
                dmtTextView.setVisibility(8);
                return;
            }
        }
        dmtTextView.setVisibility(8);
    }
}
