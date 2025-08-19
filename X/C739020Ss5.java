package X;

import android.content.Context;
import android.graphics.RectF;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobStickerMobHelper;
import com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerCallback;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.flash_mob.FlashMobStickerModel;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ss5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739020Ss5 extends AbstractC735080Slj<C739020Ss5> {
    public final int L;
    public final FlashMobStickerModel M;
    public final C739400Ssh N;

    /* renamed from: O, reason: collision with root package name */
    public final boolean f2248O;
    public final int P;
    public final boolean Q;
    public final boolean R;

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJJLL() {
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJIJIIJIL() {
        return this.Q;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJIJL() {
        return this.f2248O;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJJ() {
        return this.P;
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
    public final BaseInteractStickerRender<C739020Ss5> LJJJJJL() {
        return this.N;
    }

    @Override // X.AbstractC735080Slj
    public final boolean LLIILII() {
        return this.R;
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
    public final boolean LJLLL(float f) {
        boolean zLJLLL = super.LJLLL(f);
        if (zLJLLL) {
            Object obj = this.K;
            if (obj instanceof FlashMobStickerCallback) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerCallback");
                ((FlashMobStickerCallback) obj).LJIL(f);
            }
        }
        return zLJLLL;
    }

    @Override // X.AbstractC735080Slj, com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLL(float f, float f2) {
        super.LJLL(f, f2);
        InterfaceC733730SjY<T> interfaceC733730SjY = this.K;
        if (interfaceC733730SjY != 0) {
            interfaceC733730SjY.LIZLLL(this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJLLI(float f, float f2) {
        super.LJLLI(f, f2);
        Object obj = this.K;
        if (obj instanceof FlashMobStickerCallback) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerCallback");
            FlashMobStickerCallback flashMobStickerCallback = (FlashMobStickerCallback) obj;
            flashMobStickerCallback.getClass();
            FlashMobStickerMobHelper.LIZ("prop_move", "video_edit_page", flashMobStickerCallback.a.getShortVideoContext().getEditReportModel().getContentType(), flashMobStickerCallback.a.getShortVideoContext().getEditReportModel().getContentSource(), flashMobStickerCallback.a.getShortVideoContext().getEditContextModel().getCreationId(), flashMobStickerCallback.a.getShortVideoContext().getEditReportModel().getShootWay(), null);
            return true;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C739020Ss5(Context context, int i, FlashMobStickerModel model, final FlashMobStickerCallback flashMobStickerCallback, C734710Sl8 coordinateTransformer) {
        super(model.getUiConfig(), flashMobStickerCallback);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
        this.L = i;
        this.M = model;
        C739400Ssh c739400Ssh = new C739400Ssh(context, model, coordinateTransformer);
        this.N = c739400Ssh;
        this.f2248O = true;
        this.P = 12;
        this.Q = true;
        this.R = true;
        c739400Ssh.LIZIZ = new InterfaceC733730SjY<C739020Ss5>() { // from class: X.0SsC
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
            public final /* bridge */ /* synthetic */ void LIZLLL(C739020Ss5 c739020Ss5) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJFF(C739020Ss5 c739020Ss5) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJI(C739020Ss5 c739020Ss5) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJII(C739020Ss5 c739020Ss5) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIIZ(C739020Ss5 c739020Ss5) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIJ(C739020Ss5 c739020Ss5) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIJJI(BaseSticker baseSticker) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIILJJIL(C739020Ss5 c739020Ss5) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIILL(C739020Ss5 c739020Ss5) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIILLIIL(C739020Ss5 c739020Ss5) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJ(C739020Ss5 c739020Ss5) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJJ(C739020Ss5 c739020Ss5) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJJLI(C739020Ss5 c739020Ss5) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJ(C739020Ss5 c739020Ss5, BoundingBoxScene boundingBoxScene) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIIIZZ(C739020Ss5 c739020Ss5, BoundingBoxScene boundingBoxScene) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIL(C739020Ss5 c739020Ss5, Float f) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJI(C739020Ss5 c739020Ss5, boolean z) {
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIIZILJ(BubbleItemType itemType, C739020Ss5 c739020Ss5) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIILIIL(BubbleItemType itemType, C739020Ss5 c739020Ss5) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                InterfaceC733730SjY<C739020Ss5> interfaceC733730SjY = flashMobStickerCallback;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIILIIL(itemType, c739020Ss5);
                }
            }
        };
    }
}
