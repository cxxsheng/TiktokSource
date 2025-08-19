package X;

import android.view.TextureView;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.o.common.alphavideo.AlphaVideoView;

/* renamed from: X.0a9B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C927980a9B implements InterfaceC21407118jK {
    public final /* synthetic */ AlphaVideoView LIZ;
    public final /* synthetic */ ImageView LIZIZ;

    @Override // X.InterfaceC21407118jK
    public final void LIZIZ(int i, int i2, DataSource.ScaleType scaleType) {
    }

    @Override // X.InterfaceC21407118jK
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC21407118jK
    public final void LIZ() {
        C1EWD.LIZJ(4, "FeedTreasureBoxLiveViewHolder", "alphaplayer play end");
        TextureView textureView = (TextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.LIZ, 0);
        if (textureView != null) {
            this.LIZIZ.setImageBitmap(textureView.getBitmap());
        }
        this.LIZ.LIZJ();
    }

    public C927980a9B(AlphaVideoView alphaVideoView, ImageView imageView) {
        this.LIZ = alphaVideoView;
        this.LIZIZ = imageView;
    }
}
