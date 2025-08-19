package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FAW, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1FAW<T> {
    public final View LIZ;
    public final DuxImageView LIZIZ;
    public final DuxTextView LIZJ;
    public final DuxTextView LIZLLL;
    public int LJ;

    public abstract void LIZ(T t2);

    public C1FAW(View tagView) {
        Intrinsics.checkNotNullParameter(tagView, "tagView");
        this.LIZ = tagView;
        this.LIZIZ = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tagView, R.id.iv_icon);
        this.LIZJ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tagView, R.id.tv_desc);
        this.LIZLLL = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tagView, R.id._2y5_res_0x7f0abbfe);
        this.LJ = 8;
    }

    public final void LIZJ(int i) {
        DuxImageView duxImageView;
        DuxTextView duxTextView;
        CharSequence text;
        if (i == 0 && ((duxTextView = this.LIZJ) == null || (text = duxTextView.getText()) == null || text.length() == 0)) {
            LIZJ(8);
            EnsureManager.ensureNotReachHere(new Exception("try to show empty moment tag"));
        }
        this.LJ = i;
        this.LIZ.setVisibility(i);
        DuxTextView duxTextView2 = this.LIZJ;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(i);
        }
        DuxTextView duxTextView3 = this.LIZLLL;
        if (duxTextView3 != null) {
            duxTextView3.setVisibility(i);
        }
        if (i == 8 && (duxImageView = this.LIZIZ) != null) {
            duxImageView.setVisibility(i);
        }
    }

    public static void LIZIZ(DuxTextView duxTextView, boolean z) {
        if (z) {
            if (duxTextView != null) {
                duxTextView.setShadowLayer(DimensUtilKt.LIZ(2), 0.0f, DimensUtilKt.LIZ(1), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000"));
            }
        } else {
            if (duxTextView == null) {
                return;
            }
            duxTextView.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        }
    }
}
