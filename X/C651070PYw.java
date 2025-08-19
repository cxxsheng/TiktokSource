package X;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Build;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PYw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C651070PYw {
    public ImageView LIZ;
    public TextView LIZIZ;
    public TextView LIZJ;
    public ConstraintLayout LIZLLL;
    public TextView LJ;
    public TextView LJFF;
    public ImageView LJI;
    public final float[] LJII = ArraysKt___ArraysKt.toFloatArray(new Float[]{Float.valueOf(0.0f), Float.valueOf(0.3f), Float.valueOf(0.7f)});
    public final int[] LJIIIIZZ = ArraysKt___ArraysKt.toIntArray(new Integer[]{Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#fff6fd")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffe9d5")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#f9c19a"))});

    public final void LIZIZ() {
        ConstraintLayout constraintLayout = this.LIZLLL;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
    }

    public final void LIZ(ConstraintLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZLLL = container;
        this.LIZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id._0_3_res_0x7f0ab19b);
        this.LIZIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.ny4);
        this.LIZJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.ny7);
        this.LJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.ny6);
        this.LJFF = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.ny5);
        this.LJI = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.ny3);
    }

    public final void LIZJ(TextView textView, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 29) {
            textView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, f, f2, this.LJIIIIZZ, this.LJII, Shader.TileMode.CLAMP));
        } else {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F9C19A"));
        }
    }
}
