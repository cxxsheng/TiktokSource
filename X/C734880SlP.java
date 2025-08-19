package X;

import android.content.Context;
import android.graphics.Point;
import android.graphics.RectF;
import com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.info.InfoStickerView;
import com.ss.android.ugc.tools.sticker.info.VEStickerRender;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SlP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734880SlP extends BaseSticker {
    public final int K;
    public final C734910SlS L;
    public final InterfaceC734980SlZ M;
    public final InterfaceC733730SjY<C734880SlP> N;

    /* renamed from: O, reason: collision with root package name */
    public final C734890SlQ f2238O;
    public final boolean P;
    public final int Q;

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJJLL() {
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJJ() {
        return this.Q;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final AbstractC733370Siy LJJJJJL() {
        return this.f2238O;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJJJL() {
        return this.P;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final int LJJLI() {
        return this.K;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJLJJLL() {
        super.LJLJJLL();
        InterfaceC733730SjY<C734880SlP> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIJI(this, false);
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final RectF LJJJJ() {
        return this.M.LJI().invoke(this, Integer.valueOf(this.L.LIZIZ.getIndex()), this.L.LIZIZ.getStickerUuid(), this.j);
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLZ() {
        this.M.LJIIIIZZ().invoke(Integer.valueOf(this.L.LIZIZ.getIndex()), this.L.LIZIZ.getStickerUuid(), Integer.valueOf(LJJJJZ()), this.j);
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJLJL(RectF rectF) {
        LLFF(true);
        InterfaceC733730SjY<C734880SlP> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIJI(this, false);
        }
        return true;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLJLJ(BoundingBoxScene boundingBoxScene) {
        super.LJLJLJ(boundingBoxScene);
        InterfaceC733730SjY<C734880SlP> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJII(this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLJLLL(RectF rectF) {
        super.LJLJLLL(rectF);
        InterfaceC733730SjY<C734880SlP> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJII(this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLL(float f, float f2) {
        LJJIIZI();
        super.LJLL(f, f2);
        InterfaceC733730SjY<C734880SlP> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LIZLLL(this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJZI(float f, float f2) {
        ((Point) LJJII().LJIIJ.getValue()).set(((int) f) - C736350Snm.LJIIIZ(C736350Snm.LIZ), (int) f2);
        super.LJZI(f, f2);
        InterfaceC733730SjY<C734880SlP> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIIJ(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0SlQ, com.ss.android.ugc.tools.sticker.info.VEStickerRender] */
    public C734880SlP(final Context context, int i, final C734910SlS model, final InfoStickerEditorVEImpl editor, C735450SmK c735450SmK) {
        super(model.LIZ);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.K = i;
        this.L = model;
        this.M = editor;
        this.N = c735450SmK;
        ?? r2 = new VEStickerRender<C734880SlP>(context, model, editor, this) { // from class: X.0SlQ
            public final int LJFF;
            public final String LJI;
            public final InfoStickerView LJII;
            public final C734880SlP LJIIIIZZ;

            @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender
            public final BaseSticker LJJIII() {
                return this.LJIIIIZZ;
            }

            @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender
            public final int LJJIIJ() {
                return this.LJFF;
            }

            @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender
            public final String LJJIIJZLJL() {
                return this.LJI;
            }

            @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender
            public final InfoStickerView LJJIIZ() {
                return this.LJII;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(model.LIZ, editor);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(editor, "editor");
                Intrinsics.checkNotNullParameter(this, "sticker");
                int index = model.LIZIZ.getIndex();
                this.LJFF = index;
                String stickerUuid = model.LIZIZ.getStickerUuid();
                this.LJI = stickerUuid;
                this.LJII = new InfoStickerView(context, model.LIZ, this, index, stickerUuid, editor);
                this.LJIIIIZZ = this;
            }
        };
        this.f2238O = r2;
        this.P = true;
        this.Q = 5;
        r2.LJJIJ();
        C733290Siq c733290Siq = model.LIZ;
        r2.LJII(c733290Siq.LIZ, c733290Siq.LIZIZ);
        r2.LIZJ = new InterfaceC733730SjY<C734880SlP>() { // from class: X.0SlR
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
            public final /* bridge */ /* synthetic */ void LIZLLL(C734880SlP c734880SlP) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJFF(C734880SlP c734880SlP) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJI(C734880SlP c734880SlP) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJII(C734880SlP c734880SlP) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIIZ(C734880SlP c734880SlP) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIJ(C734880SlP c734880SlP) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIJJI(BaseSticker baseSticker) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIILJJIL(C734880SlP c734880SlP) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIILLIIL(C734880SlP c734880SlP) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJJ(C734880SlP c734880SlP) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJJLI(C734880SlP c734880SlP) {
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIILL(C734880SlP c734880SlP) {
                C734880SlP c734880SlP2 = this.a;
                InterfaceC733730SjY<C734880SlP> interfaceC733730SjY = c734880SlP2.N;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIILL(c734880SlP2);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIJ(C734880SlP c734880SlP) {
                C734880SlP c734880SlP2 = this.a;
                InterfaceC733730SjY<C734880SlP> interfaceC733730SjY = c734880SlP2.N;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIJ(c734880SlP2);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJ(C734880SlP c734880SlP, BoundingBoxScene boundingBoxScene) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIIIZZ(C734880SlP c734880SlP, BoundingBoxScene boundingBoxScene) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIL(C734880SlP c734880SlP, Float f) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJI(C734880SlP c734880SlP, boolean z) {
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIILIIL(BubbleItemType itemType, C734880SlP c734880SlP) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                C734880SlP c734880SlP2 = this.a;
                InterfaceC733730SjY<C734880SlP> interfaceC733730SjY = c734880SlP2.N;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIILIIL(itemType, c734880SlP2);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIIZILJ(BubbleItemType itemType, C734880SlP c734880SlP) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                C734880SlP c734880SlP2 = this.a;
                InterfaceC733730SjY<C734880SlP> interfaceC733730SjY = c734880SlP2.N;
                if (interfaceC733730SjY != null) {
                    interfaceC733730SjY.LJIIZILJ(itemType, c734880SlP2);
                }
            }
        };
    }
}
