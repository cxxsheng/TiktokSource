package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kC0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314130kC0 implements InterfaceC1367410lZw {
    public final SeekBar LIZ;
    public final ImageView LIZIZ;
    public final ViewGroup LIZJ;

    @Override // X.InterfaceC1367410lZw
    public final View LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1367410lZw
    public final SeekBar LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1367410lZw
    public final boolean getVisibility() {
        if (this.LIZ.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1367410lZw
    public final void LIZLLL(boolean z) {
        int i;
        ImageView imageView = this.LIZIZ;
        if (imageView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
    }

    @Override // X.InterfaceC1367410lZw
    public final void LIZIZ(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = this.LIZJ.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.bottomMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZJ, marginLayoutParams);
        }
    }

    @Override // X.InterfaceC1367410lZw
    public final void setVisibility(boolean z) {
        int i;
        SeekBar seekBar = this.LIZ;
        int i2 = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        seekBar.setVisibility(i);
        ImageView imageView = this.LIZIZ;
        if (imageView != null) {
            if (!z) {
                i2 = 8;
            }
            imageView.setVisibility(i2);
        }
    }

    public C1314130kC0(ViewGroup container, SeekBar seekBar, ImageView imageView) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        this.LIZ = seekBar;
        this.LIZIZ = imageView;
        this.LIZJ = container;
        seekBar.setVisibility(0);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }
}
