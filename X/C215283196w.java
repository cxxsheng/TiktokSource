package X;

import android.animation.ObjectAnimator;
import androidx.core.content.ContextCompat;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.ButtonViewHolder;
import com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.BaseNativeButtonView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.196w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C215283196w extends BaseNativeButtonView implements InterfaceC215282196v {
    @Override // X.InterfaceC215282196v
    public final void LJIILL(CharSequence charSequence) {
        LJIILLIIL();
        this.LIZJ = 0;
        LJIJJ().setVisibility(8);
        LJIJJLI().setVisibility(8);
        LJJI().setText(charSequence);
        LJJ().setContentDescription(charSequence);
        LJJ().setVisibility(8);
        LJIIZILJ().setVisibility(0);
    }

    @Override // X.InterfaceC215282196v
    public final void LIZ(CharSequence charSequence) {
        LJIILLIIL();
        this.LIZJ = 4;
        LJIIIIZZ(1.0f, this.LIZ.LIZJ, 0);
        LJIJJ().setVisibility(8);
        LJIJJLI().setVisibility(8);
        LJJI().setVisibility(0);
        LJJI().setText(charSequence);
        LJJI().setContentDescription(charSequence);
        LJJ().setVisibility(8);
        LJIIZILJ().setVisibility(8);
    }

    @Override // X.InterfaceC215282196v
    public final void LIZLLL(String str) {
        LJIILLIIL();
        this.LIZJ = 4;
        LJIIIIZZ(0.6f, this.LIZ.LIZLLL, 0);
        LJIJJ().setVisibility(0);
        LJIJJLI().setVisibility(0);
        LJJI().setVisibility(0);
        LJJI().setText("0%");
        LJJI().setContentDescription("0%");
        LJJ().setVisibility(0);
        LJJ().setText(str);
        LJIIZILJ().setVisibility(8);
    }

    @Override // X.InterfaceC215282196v
    public final void LJII(CharSequence charSequence) {
        LJIILLIIL();
        this.LIZJ = 3;
        LJIJJ().setVisibility(8);
        LJIJJLI().setVisibility(8);
        LJJI().setVisibility(0);
        LJJI().setText(charSequence);
        LJJI().setContentDescription(LJJI().getText());
        LJJ().setVisibility(8);
        LJIIZILJ().setVisibility(8);
        LJIIIIZZ(1.0f, this.LIZ.LIZJ, 0);
    }

    @Override // X.InterfaceC215282196v
    public final void LJIILJJIL(CharSequence charSequence) {
        LJIILLIIL();
        this.LIZJ = 2;
        LJIIIIZZ(1.0f, this.LIZ.LIZJ, 0);
        LJIJJ().setVisibility(8);
        LJIJJLI().setVisibility(8);
        LJJI().setVisibility(0);
        LJJI().setText(charSequence);
        LJJI().setContentDescription(LJJI().getText());
        LJJ().setVisibility(8);
        LJIIZILJ().setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C215283196w(C196U buttonData, ButtonViewHolder buttonViewHolder) {
        super(buttonData, buttonViewHolder);
        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
        Intrinsics.checkNotNullParameter(buttonViewHolder, "buttonViewHolder");
    }

    @Override // X.InterfaceC215282196v
    public final void LJIIJ(CharSequence charSequence, String str) {
        LJIIIIZZ(0.6f, this.LIZ.LIZLLL, 0);
        ObjectAnimator objectAnimator = this.LJIILIIL;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            LJIJJ().setBackgroundResource(R.drawable.__res_0x7f08150f);
            LJIJJLI().setBackgroundResource(R.drawable.__res_0x7f08150f);
            float screenWidth = UIUtils.getScreenWidth(LJIJI());
            float f = -screenWidth;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(LJIJJ(), "translationX", f, screenWidth);
            this.LJIILIIL = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(4000L);
            }
            ObjectAnimator objectAnimator2 = this.LJIILIIL;
            if (objectAnimator2 != null) {
                objectAnimator2.setRepeatCount(-1);
            }
            ObjectAnimator objectAnimator3 = this.LJIILIIL;
            if (objectAnimator3 != null) {
                objectAnimator3.start();
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(LJIJJLI(), "translationX", f, screenWidth);
            this.LJIILJJIL = objectAnimatorOfFloat2;
            if (objectAnimatorOfFloat2 != null) {
                objectAnimatorOfFloat2.setDuration(4000L);
            }
            ObjectAnimator objectAnimator4 = this.LJIILJJIL;
            if (objectAnimator4 != null) {
                objectAnimator4.setStartDelay(1000L);
            }
            ObjectAnimator objectAnimator5 = this.LJIILJJIL;
            if (objectAnimator5 != null) {
                objectAnimator5.setRepeatCount(-1);
            }
            ObjectAnimator objectAnimator6 = this.LJIILJJIL;
            if (objectAnimator6 != null) {
                objectAnimator6.start();
            }
        }
        this.LIZJ = 4;
        LJIJJ().setVisibility(0);
        LJIJJLI().setVisibility(0);
        LJJI().setVisibility(0);
        LJJI().setText(charSequence);
        LJJI().setContentDescription(ContextCompat.getString(LJIJI(), R.string.__res_0x7f111c4b));
        LJJ().setVisibility(0);
        LJJ().setText(str);
        LJIIZILJ().setVisibility(8);
    }
}
