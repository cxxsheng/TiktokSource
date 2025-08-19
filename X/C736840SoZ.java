package X;

import android.content.Context;
import android.graphics.RectF;
import com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SoZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736840SoZ extends AbstractC735080Slj<C736840SoZ> {
    public final C736940Soj L;
    public final InterfaceC733730SjY<C736840SoZ> M;
    public final int N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f2245O;

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJIJL() {
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJJLL() {
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJLI() {
        return 2019;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJJ() {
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

    @Override // X.AbstractC735080Slj
    /* renamed from: LLIIL */
    public final BaseInteractStickerRender<C736840SoZ> LJJJJJL() {
        return (BaseInteractStickerRender) this.f2245O.getValue();
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLJJL(BubbleItemType bubbleItem) {
        Intrinsics.checkNotNullParameter(bubbleItem, "bubbleItem");
        InterfaceC733730SjY<C736840SoZ> interfaceC733730SjY = this.M;
        if (interfaceC733730SjY != null) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C736840SoZ(Context context, C736940Soj model, C736950Sok c736950Sok, C734710Sl8 coordinateTransformer) {
        super(model.LIZ, c736950Sok);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
        this.L = model;
        this.M = c736950Sok;
        this.N = 16;
        this.f2245O = LazyKt__LazyJVMKt.lazy(new ALambdaS291S0300000_17(context, this, coordinateTransformer, 31));
        LJJJJJL().LIZIZ = new InterfaceC733730SjY<C736840SoZ>() { // from class: X.0SoY
            @Override // X.InterfaceC733730SjY
            public final boolean L9() {
                return false;
            }

            @Override // X.InterfaceC733730SjY
            public final boolean LIZ(int i) {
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
            public final /* bridge */ /* synthetic */ void LIZLLL(C736840SoZ c736840SoZ) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJFF(C736840SoZ c736840SoZ) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJI(C736840SoZ c736840SoZ) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJII(C736840SoZ c736840SoZ) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIJ(C736840SoZ c736840SoZ) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIJJI(BaseSticker baseSticker) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIILJJIL(C736840SoZ c736840SoZ) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIILLIIL(C736840SoZ c736840SoZ) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJJ(C736840SoZ c736840SoZ) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJJLI(C736840SoZ c736840SoZ) {
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIIIZ(C736840SoZ c736840SoZ) {
                C736840SoZ c736840SoZ2 = this.a;
                InterfaceC733730SjY<C736840SoZ> interfaceC733730SjY = c736840SoZ2.M;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIIIZ(c736840SoZ2);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIILL(C736840SoZ c736840SoZ) {
                C736840SoZ c736840SoZ2 = this.a;
                InterfaceC733730SjY<C736840SoZ> interfaceC733730SjY = c736840SoZ2.M;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIILL(c736840SoZ2);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIJ(C736840SoZ c736840SoZ) {
                C736840SoZ c736840SoZ2 = this.a;
                InterfaceC733730SjY<C736840SoZ> interfaceC733730SjY = c736840SoZ2.M;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIJ(c736840SoZ2);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJ(C736840SoZ c736840SoZ, BoundingBoxScene boundingBoxScene) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIIIZZ(C736840SoZ c736840SoZ, BoundingBoxScene boundingBoxScene) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIL(C736840SoZ c736840SoZ, Float f) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJI(C736840SoZ c736840SoZ, boolean z) {
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIILIIL(BubbleItemType itemType, C736840SoZ c736840SoZ) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                C736840SoZ c736840SoZ2 = this.a;
                InterfaceC733730SjY<C736840SoZ> interfaceC733730SjY = c736840SoZ2.M;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIILIIL(itemType, c736840SoZ2);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIIZILJ(BubbleItemType itemType, C736840SoZ c736840SoZ) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                C736840SoZ c736840SoZ2 = this.a;
                InterfaceC733730SjY<C736840SoZ> interfaceC733730SjY = c736840SoZ2.M;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIIZILJ(itemType, c736840SoZ2);
                }
            }
        };
    }
}
