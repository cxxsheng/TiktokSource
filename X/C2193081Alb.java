package X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.ViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Alb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2193081Alb extends AbstractC2193471AmE {
    public C1ATM n;
    public Surface o;

    @Override // X.AbstractC2193471AmE
    public final String LJJIIZI() {
        return "Dsp.VideoPlayerViewController";
    }

    @Override // X.AbstractC2193471AmE
    public final Surface LJJ() {
        return this.o;
    }

    @Override // X.AbstractC2193471AmE
    public final void LJJIII() {
        Surface surface = this.o;
        if (surface != null) {
            surface.release();
        }
    }

    @Override // X.AbstractC2193471AmE
    public final void LJJI() {
        if (this.g) {
            return;
        }
        this.j = true;
        if (!LJJII()) {
            LJJIJ(0);
        }
    }

    @Override // X.AbstractC2193471AmE
    public final void LJJIIJZLJL() {
        Integer numValueOf;
        C1ATM c1atm;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIL2;
        if (this.g) {
            return;
        }
        InterfaceC2193541AmL interfaceC2193541AmL = this.a;
        Integer numValueOf2 = null;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL.LJLLLL()) != null && (interfaceC2194661Ao9LJIIL2 = abstractC2194381AnhLJLLLL2.LJIIL()) != null) {
            numValueOf = Integer.valueOf(interfaceC2194661Ao9LJIIL2.getVideoWidth());
        } else {
            numValueOf = null;
        }
        InterfaceC2193541AmL interfaceC2193541AmL2 = this.a;
        if (interfaceC2193541AmL2 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL2.LJLLLL()) != null && (interfaceC2194661Ao9LJIIL = abstractC2194381AnhLJLLLL.LJIIL()) != null) {
            numValueOf2 = Integer.valueOf(interfaceC2194661Ao9LJIIL.getVideoHeight());
        }
        if (numValueOf != null && numValueOf2 != null && (c1atm = this.n) != null) {
            int iIntValue = numValueOf.intValue();
            int iIntValue2 = numValueOf2.intValue();
            C1ATN c1atn = c1atm.a;
            c1atn.LIZ = iIntValue;
            c1atn.LIZIZ = iIntValue2;
            c1atn.LIZ();
        }
    }

    @Override // X.AbstractC2193471AmE
    public final void LJJIIZ(int i) {
        C1ATM c1atm = this.n;
        if (c1atm != null) {
            c1atm.setDisplayMode(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2193081Alb(ViewStub mVsVideoPlayer) {
        super(mVsVideoPlayer);
        Intrinsics.checkNotNullParameter(mVsVideoPlayer, "mVsVideoPlayer");
    }

    @Override // X.AbstractC2193471AmE
    public final void LJJIFFI(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.n == null) {
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1ATM c1atm = new C1ATM(context);
            c1atm.setDisplayMode(4);
            c1atm.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.1Ali
                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    this.a.LJJI();
                    return true;
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    this.a.LJJIJIIJI(surface);
                    this.a.LJJIIJZLJL();
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    this.a.LJJIJIIJI(surface);
                }
            });
            this.n = c1atm;
            parent.addView(this.n, 0, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    public final void LJJIJIIJI(SurfaceTexture surfaceTexture) {
        Surface surface;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        if (this.g) {
            return;
        }
        Surface surface2 = this.o;
        if (surface2 != null) {
            surface2.release();
        }
        if (surfaceTexture == null) {
            surface = null;
        } else {
            surface = new Surface(surfaceTexture);
        }
        this.o = surface;
        InterfaceC2193541AmL interfaceC2193541AmL = this.a;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null) {
            Surface surface3 = this.o;
            InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIL = abstractC2194381AnhLJLLLL.LJIIL();
            if (interfaceC2194661Ao9LJIIL != null) {
                interfaceC2194661Ao9LJIIL.setSurface(surface3);
            }
        }
        if (LJJII()) {
            LJJIJ(8);
        }
        this.j = false;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
        C1ATM c1atm = this.n;
        if (c1atm != null) {
            C1ATN c1atn = c1atm.a;
            c1atn.LIZ = i;
            c1atn.LIZIZ = i2;
            c1atn.LIZ();
        }
    }
}
