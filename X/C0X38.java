package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0X38, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X38 implements C0Y9R {
    public final View LIZ;
    public final SmartImageView LIZIZ;

    @Override // X.C0Y9R
    public final void LJJJJZI(Aweme aweme) {
    }

    @Override // X.C0Y9R
    public final void LJJJLIIL() {
        View view = this.LIZ;
        if (view != null && (view instanceof ViewGroup)) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) this.LIZ, this.LIZIZ);
            ((ViewGroup) this.LIZ).addView(this.LIZIZ, layoutParams);
        }
    }

    @Override // X.C0Y9R
    public final void LJJJJZ(boolean z) {
        SmartImageView smartImageView = this.LIZIZ;
        if (smartImageView != null) {
            smartImageView.setVisibility(8);
        }
    }

    @Override // X.C0Y9R
    public final void LJJJJLL(boolean z) {
        View view = this.LIZ;
        if (view != null && (view instanceof ViewGroup) && ((ViewGroup) view).indexOfChild(this.LIZIZ) <= 0) {
            LJJJLIIL();
        }
        SmartImageView smartImageView = this.LIZIZ;
        if (smartImageView != null) {
            smartImageView.setVisibility(0);
        }
    }

    public C0X38(View view) {
        this.LIZ = view;
        if (view != null) {
            SmartImageView smartImageView = new SmartImageView(view.getContext());
            this.LIZIZ = smartImageView;
            smartImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            smartImageView.setId(R.id.o75);
            SceneContextHookUtil.setViewInvokePoint(smartImageView, "com.ss.android.ugc.aweme.xsearch.live.LynxLiveCover.<init>()");
            LJJJLIIL();
        }
    }
}
