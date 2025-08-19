package X;

import Y.AUListenerS215S0200000_14;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.shopping.mall.homepage.component.ECMFTopBarComponent;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Mos, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C584150Mos implements InterfaceC584160Mot {
    public View LIZIZ;
    public int LIZLLL;
    public int LJ;
    public final /* synthetic */ ECMFTopBarComponent LJFF;
    public boolean LIZ = true;
    public int LIZJ = -1;

    public final void LIZIZ() {
        ViewGroup viewGroup;
        ECLynxCard eCLynxCard;
        View viewTryFindElementByName;
        if (this.LIZJ <= 0 && (eCLynxCard = this.LJFF.b) != null && (viewTryFindElementByName = eCLynxCard.tryFindElementByName("rename-tip")) != null) {
            this.LIZIZ = viewTryFindElementByName;
            this.LIZJ = viewTryFindElementByName.getHeight();
        }
        if (this.LIZJ <= 0 || (viewGroup = this.LJFF.LJIILIIL().LJIJJ) == null) {
            return;
        }
        int i = this.LIZJ;
        int i2 = this.LIZLLL;
        if (i - i2 != 0) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, i);
            valueAnimatorOfInt.setDuration(250L);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS215S0200000_14(viewGroup, this, 2));
            valueAnimatorOfInt.start();
        }
    }

    public C584150Mos(ECMFTopBarComponent eCMFTopBarComponent) {
        this.LJFF = eCMFTopBarComponent;
    }

    @Override // X.InterfaceC584160Mot
    public final void LIZ(int i) {
        ViewGroup viewGroup;
        int i2;
        int iCoerceAtLeast;
        ECLynxCard eCLynxCard;
        View viewTryFindElementByName;
        if (this.LIZJ <= 0 && (eCLynxCard = this.LJFF.b) != null && (viewTryFindElementByName = eCLynxCard.tryFindElementByName("rename-tip")) != null) {
            this.LIZIZ = viewTryFindElementByName;
            this.LIZJ = viewTryFindElementByName.getHeight();
        }
        if (!this.LIZ || this.LIZJ <= 0 || (viewGroup = this.LJFF.LJIILIIL().LJIJJ) == null) {
            return;
        }
        if (i > 1) {
            int i3 = this.LIZLLL;
            int i4 = this.LIZJ;
            if (i3 < i4) {
                iCoerceAtLeast = RangesKt___RangesKt.coerceAtMost(i4 - i3, (i * 3) / 4);
            } else {
                return;
            }
        } else if (i < -1 && (i2 = this.LIZLLL) > 0 && this.LJ + i <= i2) {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(-i2, (i * 3) / 4);
        } else {
            return;
        }
        if (iCoerceAtLeast != 0) {
            viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop() - iCoerceAtLeast, viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
            int i5 = this.LIZLLL + iCoerceAtLeast;
            this.LIZLLL = i5;
            View view = this.LIZIZ;
            if (view != null) {
                view.setAlpha(RangesKt___RangesKt.coerceAtLeast(1 - ((i5 * 1.5f) / this.LIZJ), 0.0f));
            }
        }
    }
}
