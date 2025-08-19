package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RotateDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.shopping.anchorv4.video.base.BasePdVideoView;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryContext;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryViewModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.video.VideoButtonLayout;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.video.VideoProgressBar;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.video.VideoProgressTextLayout;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CuJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332720CuJ {
    public final View LIZ;
    public final BasePdVideoView LIZIZ;
    public final GalleryContext LIZJ;
    public final InterfaceC332860CuX LIZLLL;
    public final TextView LJ;
    public final View LJFF;
    public final VideoProgressBar LJI;
    public final VideoButtonLayout LJII;
    public final VideoProgressTextLayout LJIIIIZZ;
    public int LJIIIZ;
    public final RunnableC332780CuP LJIIJ;

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZ() {
        GalleryViewModel galleryViewModel;
        MutableLiveData mutableLiveData;
        Boolean bool;
        GalleryContext galleryContext = this.LIZJ;
        if (galleryContext != null && (galleryViewModel = galleryContext.LJ) != null && (mutableLiveData = galleryViewModel.a) != null && (bool = (Boolean) mutableLiveData.getValue()) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void LIZIZ() {
        Drawable drawable = this.LJ.getCompoundDrawables()[2];
        boolean z = drawable instanceof RotateDrawable;
        Drawable drawable2 = drawable;
        if (!z) {
            RotateDrawable rotateDrawable = new RotateDrawable();
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context = this.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            rotateDrawable.setDrawable(companion.getDrawable(context, R.drawable.__res_0x7f080431));
            this.LJ.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, rotateDrawable, (Drawable) null);
            drawable2 = rotateDrawable;
        }
        if (LIZ()) {
            drawable2.setLevel(0);
            this.LJ.setText("收起全部");
        } else {
            drawable2.setLevel(5000);
            this.LJ.setText("全部视频");
        }
    }

    public C332720CuJ(View layoutControl, BasePdVideoView videoView, GalleryContext galleryContext, C332710CuI callback) {
        Intrinsics.checkNotNullParameter(layoutControl, "layoutControl");
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = layoutControl;
        this.LIZIZ = videoView;
        this.LIZJ = galleryContext;
        this.LIZLLL = callback;
        this.LJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layoutControl, R.id._2pm_res_0x7f0aba82);
        this.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layoutControl, R.id.od4);
        this.LJI = (VideoProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layoutControl, R.id._4h2_res_0x7f0ac5ed);
        this.LJII = (VideoButtonLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layoutControl, R.id._4c1_res_0x7f0ac522);
        this.LJIIIIZZ = (VideoProgressTextLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(layoutControl, R.id._4h5_res_0x7f0ac5f0);
        this.LJIIJ = new RunnableC332780CuP(this);
    }
}
