package X;

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0rCj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583660rCj extends RecyclerView.ViewHolder {
    public final HSImageView a;
    public final FrameLayout b;
    public InterfaceC1583770rCu c;

    public C1583660rCj(View view) {
        super(view);
        this.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hl2);
        this.b = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wi);
    }

    public final void h2(HSImageView hSImageView, IImageModel iImageModel) {
        int iMin = Math.min(((C1621630sBy.LJJI() - C1621630sBy.LIZJ(32.0f)) - (C1621630sBy.LIZJ(6.0f) * 3)) / 4, C1621630sBy.LIZJ(81.0f));
        float fLIZJ = iMin / C1621630sBy.LIZJ(81.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        layoutParams.width = iMin;
        layoutParams.height = (int) (C1621630sBy.LIZJ(30.0f) * fLIZJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
        int width = iImageModel.getWidth();
        int height = iImageModel.getHeight();
        if (width != 0 && height != 0) {
            float f = 27 * fLIZJ;
            float height2 = (f / iImageModel.getHeight()) * iImageModel.getWidth();
            float fLIZJ2 = C1621630sBy.LIZJ(f);
            float fMin = Math.min(iMin, C1621630sBy.LIZJ(height2));
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) hSImageView.getLayoutParams();
            layoutParams2.width = (int) fMin;
            layoutParams2.height = (int) fLIZJ2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams2);
        }
    }
}
