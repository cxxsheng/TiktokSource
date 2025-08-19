package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.minigame.merge.miniapp.video.view.widget.RotateImageView;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1CBo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2230491CBo {
    public RotateImageView LIZ;
    public View LIZIZ;
    public View LIZJ;
    public TextView LIZLLL;
    public TextView LJ;
    public InterfaceC1219030hic LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;

    public final void LIZLLL() {
        if (this.LJI) {
            LIZ(60, R.drawable.__res_0x7f084887);
            TextView textView = this.LIZLLL;
            if (textView != null) {
                textView.setTextSize(2, 18);
            }
            LIZJ(false);
            LIZIZ(18, R.drawable.__res_0x7f084851, 18);
            return;
        }
        LIZ(44, R.drawable.__res_0x7f084886);
        TextView textView2 = this.LIZLLL;
        if (textView2 != null) {
            textView2.setTextSize(2, 14);
        }
        LIZJ(this.LJIIIIZZ);
        LIZIZ(14, R.drawable.__res_0x7f084850, 14);
    }

    public final void LIZJ(boolean z) {
        int i;
        int i2;
        View view = this.LIZJ;
        if (view != null && view.getVisibility() == 0) {
            TextView textView = this.LIZLLL;
            boolean z2 = this.LJII;
            if (z) {
                if (z2) {
                    i = R.string.__res_0x7f115b4f;
                } else {
                    i = R.string.__res_0x7f115b51;
                }
            } else if (z2) {
                i = R.string.__res_0x7f115b4e;
            } else {
                i = R.string.__res_0x7f115b50;
            }
            textView.setText(i);
            TextView textView2 = this.LJ;
            if (this.LIZJ.getVisibility() == 0 && !z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            C496360JRv.LJIJJ(textView2, i2);
        }
    }

    public final void LIZ(int i, int i2) {
        RotateImageView rotateImageView = this.LIZ;
        if (rotateImageView == null) {
            return;
        }
        rotateImageView.getContext();
        ViewGroup.LayoutParams layoutParams = this.LIZ.getLayoutParams();
        if (layoutParams != null) {
            float f = i;
            layoutParams.width = (int) C496360JRv.LIZIZ(f);
            layoutParams.height = (int) C496360JRv.LIZIZ(f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ, layoutParams);
        }
        this.LIZ.setImageResource(i2);
    }

    public final void LIZIZ(int i, int i2, int i3) {
        TextView textView = this.LJ;
        if (textView == null) {
            return;
        }
        textView.getContext();
        ViewGroup.LayoutParams layoutParams = this.LJ.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) C496360JRv.LIZIZ(i3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJ, layoutParams);
        }
        this.LJ.setTextSize(2, i);
        this.LJ.setBackgroundResource(i2);
    }
}
