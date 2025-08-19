package X;

import android.content.Context;
import android.graphics.RectF;
import com.ss.android.ugc.aweme.property.ToolsVideoTemplateMainRatio;
import com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Sot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C737040Sot extends AbstractC735080Slj<C737040Sot> {
    public final int L;
    public final C738660SrV M;
    public final C738650SrU N;

    /* renamed from: O, reason: collision with root package name */
    public final int f2246O;
    public final boolean P;
    public final Lazy Q;

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJIJJ() {
        return this.P;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJJ() {
        return this.f2246O;
    }

    @Override // X.AbstractC735080Slj, com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final AbstractC733370Siy LJJJJJL() {
        return this.N;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJLI() {
        return this.L;
    }

    @Override // X.AbstractC735080Slj
    /* renamed from: LLIIL */
    public final BaseInteractStickerRender<C737040Sot> LJJJJJL() {
        return this.N;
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
    public final void LJLJJL(BubbleItemType bubbleItem) {
        Intrinsics.checkNotNullParameter(bubbleItem, "bubbleItem");
        InterfaceC733730SjY<T> interfaceC733730SjY = this.K;
        if (interfaceC733730SjY != 0) {
            interfaceC733730SjY.LJIILIIL(bubbleItem, this);
        }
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

    public final String LLIILZL(int i, int i2, int i3, String dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        TimonTransmit.android_view_View_post(((C739190SsM) this.Q.getValue()).LIZIZ, new Runnable() { // from class: X.0Sou
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLFF(false);
            }
        });
        return ((C739190SsM) this.Q.getValue()).LIZ(i, i2, i3, dir, ToolsVideoTemplateMainRatio.LIZ());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C737040Sot(Context context, int i, C738660SrV model, final C737010Soq c737010Soq, C734710Sl8 coordinateTransformer) {
        super(model.LIZ, c737010Soq);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
        this.L = i;
        this.M = model;
        C738650SrU c738650SrU = new C738650SrU(context, model, coordinateTransformer);
        this.N = c738650SrU;
        this.f2246O = 6;
        this.P = true;
        this.Q = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1251));
        c738650SrU.LIZIZ = new InterfaceC733730SjY<C737040Sot>() { // from class: X.0Sod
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
            public final /* bridge */ /* synthetic */ void LIZLLL(C737040Sot c737040Sot) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJFF(C737040Sot c737040Sot) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJI(C737040Sot c737040Sot) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJII(C737040Sot c737040Sot) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIIZ(C737040Sot c737040Sot) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIJ(C737040Sot c737040Sot) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIJJI(BaseSticker baseSticker) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIILJJIL(C737040Sot c737040Sot) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIILLIIL(C737040Sot c737040Sot) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJJ(C737040Sot c737040Sot) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJJLI(C737040Sot c737040Sot) {
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIILL(C737040Sot c737040Sot) {
                InterfaceC733730SjY<C737040Sot> interfaceC733730SjY = c737010Soq;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIILL(this);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIJ(C737040Sot c737040Sot) {
                InterfaceC733730SjY<C737040Sot> interfaceC733730SjY = c737010Soq;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIJ(this);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJ(C737040Sot c737040Sot, BoundingBoxScene boundingBoxScene) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIIIZZ(C737040Sot c737040Sot, BoundingBoxScene boundingBoxScene) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIL(C737040Sot c737040Sot, Float f) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJI(C737040Sot c737040Sot, boolean z) {
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIILIIL(BubbleItemType itemType, C737040Sot c737040Sot) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                InterfaceC733730SjY<C737040Sot> interfaceC733730SjY = c737010Soq;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIILIIL(itemType, this);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIIZILJ(BubbleItemType itemType, C737040Sot c737040Sot) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                InterfaceC733730SjY<C737040Sot> interfaceC733730SjY = c737010Soq;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIIZILJ(itemType, this);
                }
            }
        };
    }
}
