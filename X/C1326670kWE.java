package X;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;

/* renamed from: X.0kWE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326670kWE extends AbstractC1326700kWH {
    public final OnUIPlayListener LIZ;
    public final VideoSurfaceHolderImpl LIZIZ;
    public final C13ZT LIZJ;
    public Video LIZLLL;
    public final ViewGroup LJ;
    public final boolean LJFF;
    public final C1326680kWF LJI = new C1326680kWF(this);

    public final void LIZ() {
        if (this.LIZIZ.isTextureAvailable()) {
            C1326850kWW.LIZ.setSurface(this.LIZIZ.getSurface());
            return;
        }
        C13ZT c13zt = this.LIZJ;
        c13zt.b.LJ(this.LJI);
    }

    public C1326670kWE(ViewGroup viewGroup, OnUIPlayListener onUIPlayListener, boolean z) {
        new C1326690kWG(this);
        this.LJ = viewGroup;
        C13ZT c13zt = new C13ZT();
        c13zt.b = VideoSurfaceHolderImpl.LJIIJ(viewGroup, false);
        viewGroup.getContext();
        c13zt.b.LJ(new C1323440kR1(c13zt));
        this.LIZJ = c13zt;
        this.LIZIZ = c13zt.b;
        this.LIZ = onUIPlayListener;
        this.LJFF = z;
    }
}
