package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoView;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DS1, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DS1 extends TransitionViewHolder {
    public final ECVideoView a;
    public final ECVideoPlayer b;
    public GalleryMediaModel c;

    public final void h2(GalleryMediaModel galleryMediaModel) {
        Intrinsics.checkNotNullParameter(galleryMediaModel, "galleryMediaModel");
        this.b.LJIJ();
        this.c = galleryMediaModel;
        String coverUrl = galleryMediaModel.getCoverUrl();
        if (coverUrl != null) {
            this.a.setCoverUrl(coverUrl);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DS1(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4gy_res_0x7f0ac5c1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ECVideoView eCVideoView = (ECVideoView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = eCVideoView;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ECVideoPlayer eCVideoPlayer = new ECVideoPlayer(context);
        this.b = eCVideoPlayer;
        eCVideoView.setPlayer(eCVideoPlayer);
        eCVideoView.setScaleType(0);
        eCVideoPlayer.LJIILL(true);
    }
}
