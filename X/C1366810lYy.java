package X;

import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import java.util.List;

/* renamed from: X.0lYy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366810lYy {
    public static final float LJIILL = UIUtils.dip2Px(C2268221DjV.LIZIZ(), 86.0f);
    public static final float LJIILLIIL = UIUtils.dip2Px(C2268221DjV.LIZIZ(), 80.0f);
    public FragmentActivity LIZ;
    public TabLayout LIZIZ;
    public LinearLayout LIZJ;
    public LinearLayout LIZLLL;
    public StyleTextView LJ;
    public StyleTextView LJFF;
    public int LJI;
    public View LJII;
    public boolean LJIIIIZZ;
    public Vibrator LJIIIZ;
    public List<EffectCategoryResponse> LJIIJ;
    public String LJIIJJI;
    public float LJIIL;
    public float LJIILIIL;
    public final InterfaceC1366820lYz LJIILJJIL;

    public C1366810lYy(InterfaceC1366820lYz interfaceC1366820lYz) {
        this.LJIILJJIL = interfaceC1366820lYz;
    }

    public final void LIZIZ(View view, Bundle bundle) {
        this.LJFF.setText(bundle.getString("bundle_subtitle"));
        this.LIZLLL.setTranslationY(0.0f);
        this.LIZJ.setVisibility(8);
        view.setVisibility(0);
    }

    public final void LIZ(C1374850llw c1374850llw, int i) {
        C1374850llw tabAt = this.LIZIZ.getTabAt(this.LJI);
        if (this.LJI != i) {
            if (tabAt != null) {
                View view = tabAt.LJ;
                if (view instanceof C424940Gef) {
                    this.LJIILJJIL.LIZJ((C424940Gef) view, this.LIZ);
                }
            }
            if (c1374850llw != null) {
                View view2 = c1374850llw.LJ;
                if (view2 instanceof C424940Gef) {
                    this.LJIILJJIL.LIZLLL((C424940Gef) view2, this.LIZ);
                }
            }
        }
    }

    public static void LIZJ(View view, int i, int i2) {
        if (i != -1 || i2 != -1) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            if (i != -1) {
                marginLayoutParams.setMarginStart(i);
            }
            if (i2 != -1) {
                marginLayoutParams.setMarginEnd(i2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            view.invalidate();
        }
    }
}
