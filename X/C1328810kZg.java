package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.discover.model.Commerce3DVideo;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.PrepareData;

/* renamed from: X.0kZg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328810kZg {
    public Context LIZ;
    public ViewStub LIZIZ;
    public ViewGroup LIZJ;
    public SmartImageView LIZLLL;
    public View LJ;
    public ViewGroup LJFF;
    public FrameLayout LJI;
    public SmartImageView LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public ISimPlayer LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public Commerce3DVideo LJIILJJIL;
    public int LJIILL;
    public AnimatedDrawable2 LJIILLIIL;
    public String LJIIZILJ;
    public PrepareData LJIJ;
    public boolean LJIJI;
    public final C1328790kZe LJIJJ = new C868790Xvu() { // from class: X.0kZe
        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPlayCompleted(String str) {
            String cid;
            long duration;
            ISimPlayer.IVideoInfoProvider videoInfoProvider;
            Commerce3DVideo commerce3DVideo = this.a.LJIILJJIL;
            if (commerce3DVideo != null) {
                cid = commerce3DVideo.getCid();
            } else {
                cid = null;
            }
            ISimPlayer iSimPlayer = this.a.LJIIJJI;
            if (iSimPlayer != null && (videoInfoProvider = iSimPlayer.getVideoInfoProvider()) != null) {
                duration = videoInfoProvider.getDuration();
            } else {
                duration = 0;
            }
            C0WOE.LIZIZ(duration, cid);
        }
    };

    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start play ");
        sb.append(!this.LJIJI);
        sb.append(", onStop: ");
        sb.append(this.LJIJI);
        StringBuilderCache.release(sb);
        if (this.LJIILIIL && this.LJIIL && !this.LJIJI) {
            ViewGroup viewGroup = this.LIZJ;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            SmartImageView smartImageView = this.LJII;
            if (smartImageView != null) {
                smartImageView.setVisibility(0);
            }
            AnimatedDrawable2 animatedDrawable2 = this.LJIILLIIL;
            if (animatedDrawable2 != null) {
                animatedDrawable2.start();
            }
        }
    }
}
