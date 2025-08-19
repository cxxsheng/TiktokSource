package X;

import android.content.Context;
import android.graphics.RectF;
import android.view.ViewParent;
import com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C737070Sow extends AbstractC735080Slj<C737070Sow> {
    public final int L;
    public final C737120Sp1 M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final C737100Soz f2247O;
    public final boolean P;
    public final int Q;
    public final boolean R;
    public final boolean S;
    public final boolean T;
    public int U;
    public boolean V;

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJJLL() {
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJIIZ() {
        return this.T;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJIJIIJIL() {
        return this.R;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJIJL() {
        return this.P;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJJ() {
        return this.Q;
    }

    @Override // X.AbstractC735080Slj, com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final AbstractC733370Siy LJJJJJL() {
        return this.f2247O;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJJLZIJ() {
        return this.U;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJLI() {
        return this.L;
    }

    @Override // X.AbstractC735080Slj
    /* renamed from: LLIIL */
    public final BaseInteractStickerRender<C737070Sow> LJJJJJL() {
        return this.f2247O;
    }

    @Override // X.AbstractC735080Slj
    public final boolean LLIILII() {
        return this.S;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJIIZI() {
        return super.LJJIIZI();
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLLJ() {
        InterfaceC733730SjY<T> interfaceC733730SjY = this.K;
        if (interfaceC733730SjY != 0) {
            interfaceC733730SjY.LJIIJJI(this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJLJJLL() {
        super.LJLJJLL();
        InterfaceC733730SjY<T> interfaceC733730SjY = this.K;
        if (interfaceC733730SjY != 0) {
            interfaceC733730SjY.LJIJI(this, false);
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJLJL(RectF rectF) {
        LLFF(true);
        InterfaceC733730SjY<T> interfaceC733730SjY = this.K;
        if (interfaceC733730SjY != 0) {
            interfaceC733730SjY.LJIJI(this, false);
        }
        return true;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLJLJ(BoundingBoxScene boundingBoxScene) {
        super.LJLJLJ(boundingBoxScene);
        InterfaceC733730SjY<T> interfaceC733730SjY = this.K;
        if (interfaceC733730SjY != 0) {
            interfaceC733730SjY.LJII(this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLJLLL(RectF rectF) {
        super.LJLJLLL(rectF);
        InterfaceC733730SjY<T> interfaceC733730SjY = this.K;
        if (interfaceC733730SjY != 0) {
            interfaceC733730SjY.LJII(this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LLI(int i) {
        this.C = i;
        this.M.LIZIZ.LIZ.setEndTime(super.LJJIIZI());
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LLIIIILZ(int i) {
        this.U = i;
        this.M.LIZIZ.LIZ.setStartTime(i);
    }

    @Override // X.AbstractC735080Slj, com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLL(float f, float f2) {
        StickerContainer stickerContainer;
        if (!this.V) {
            ViewParent parent = getParent();
            if ((parent instanceof StickerContainer) && (stickerContainer = (StickerContainer) parent) != null) {
                stickerContainer.setLeftBorderMarginDp(20.0f);
            }
            this.V = true;
        }
        super.LJLL(f, f2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C737070Sow(Context context, int i, C737120Sp1 model, final C737110Sp0 c737110Sp0, C734710Sl8 coordinateTransformer) {
        super(model.LIZ, c737110Sp0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
        this.L = i;
        this.M = model;
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1252));
        C737100Soz c737100Soz = new C737100Soz(context, model, coordinateTransformer);
        this.f2247O = c737100Soz;
        this.P = true;
        this.Q = 7;
        this.R = true;
        this.S = true;
        this.T = i == 2004;
        this.U = this.a.LJIILIIL;
        c737100Soz.LIZIZ = new InterfaceC733730SjY<C737070Sow>() { // from class: X.0Sob
            @Override // X.InterfaceC733730SjY
            public final boolean L9() {
                return false;
            }

            @Override // X.InterfaceC733730SjY
            public final boolean LIZ(int i2) {
                return false;
            }

            @Override // X.InterfaceC733730SjY
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC733730SjY
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LIZLLL(C737070Sow c737070Sow) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJFF(C737070Sow c737070Sow) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJI(C737070Sow c737070Sow) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJII(C737070Sow c737070Sow) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIIZ(C737070Sow c737070Sow) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIJ(C737070Sow c737070Sow) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIJJI(BaseSticker baseSticker) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIILJJIL(C737070Sow c737070Sow) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIILLIIL(C737070Sow c737070Sow) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJJ(C737070Sow c737070Sow) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJJLI(C737070Sow c737070Sow) {
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIILL(C737070Sow c737070Sow) {
                InterfaceC733730SjY<C737070Sow> interfaceC733730SjY = c737110Sp0;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIILL(this);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIJ(C737070Sow c737070Sow) {
                InterfaceC733730SjY<C737070Sow> interfaceC733730SjY = c737110Sp0;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIJ(this);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJ(C737070Sow c737070Sow, BoundingBoxScene boundingBoxScene) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIIIZZ(C737070Sow c737070Sow, BoundingBoxScene boundingBoxScene) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIL(C737070Sow c737070Sow, Float f) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJI(C737070Sow c737070Sow, boolean z) {
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIILIIL(BubbleItemType itemType, C737070Sow c737070Sow) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                InterfaceC733730SjY<C737070Sow> interfaceC733730SjY = c737110Sp0;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIILIIL(itemType, this);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIIZILJ(BubbleItemType itemType, C737070Sow c737070Sow) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                InterfaceC733730SjY<C737070Sow> interfaceC733730SjY = c737110Sp0;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIIZILJ(itemType, this);
                }
            }
        };
    }
}
