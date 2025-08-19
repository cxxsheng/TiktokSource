package X;

import android.content.Context;
import android.graphics.Point;
import android.graphics.RectF;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxAction;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.info.InfoStickerView;
import com.ss.android.ugc.tools.sticker.info.VEStickerRender;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.ui.StickerHelpBoxView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sj9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C733480Sj9 extends BaseSticker {
    public final int K;
    public final C0SFO L;
    public final InterfaceC734980SlZ M;
    public final InterfaceC733730SjY<C733480Sj9> N;

    /* renamed from: O, reason: collision with root package name */
    public final VEStickerRender<C733480Sj9> f2231O;
    public final boolean P;
    public final boolean Q;
    public final boolean R;
    public boolean S;
    public final boolean T;
    public boolean U;

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJJZZI() {
    }

    public Integer LLIIL(int i) {
        return null;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public boolean LJIJJ() {
        return this.T;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJIIJ() {
        return this.R;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJIIZ() {
        return this.Q;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJIJIIJIL() {
        return this.S;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final AbstractC733370Siy LJJJJJL() {
        return this.f2231O;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJJJL() {
        return this.P;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public int LJJLI() {
        return this.K;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJJLIIIJLJLI() {
        InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIJJ(this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJJZ() {
        InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIILLIIL(this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJJJLL() {
        if (LJJLI() != 3) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJLILLLLZI() {
        return this.L.LIZIZ.isDynamicSticker();
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLIIL() {
        if (!C0S4R.LIZ()) {
            this.f2231O.LJJIIZ().getHelpBoxView().LJFF();
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final RectF LJJJJ() {
        return this.M.LJI().invoke(this, Integer.valueOf(this.L.LIZIZ.getIndex()), this.L.LIZIZ.getStickerUuid(), this.j);
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public boolean LJLJJLL() {
        if (this.a.LJJIJLIJ && !this.f2231O.LJIIIIZZ()) {
            if (!C0S4R.LIZ()) {
                LLFF(true);
                LLIIJI(false);
            }
            InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY = this.N;
            if (interfaceC733730SjY != null) {
                interfaceC733730SjY.LJIJI(this, false);
            }
            return true;
        }
        if (this.a.LJJII) {
            if (!C0S4R.LIZ()) {
                LLFF(true);
                this.f2231O.LIZJ(null);
                LLIIJI(false);
            }
            InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY2 = this.N;
            if (interfaceC733730SjY2 != null) {
                interfaceC733730SjY2.LJIJI(this, false);
            }
            return true;
        }
        super.LJLJJLL();
        InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY3 = this.N;
        if (interfaceC733730SjY3 != null) {
            interfaceC733730SjY3.LJIJI(this, false);
        }
        return true;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLZ() {
        if (this.L.LIZIZ.getInPixelTemplate() && this.U) {
            this.U = false;
        } else {
            if (this.L.LIZIZ.getRestoreFromPublishPreview() || this.L.LIZIZ.getRestoreFromDraft()) {
                return;
            }
            this.M.LJIIIIZZ().invoke(Integer.valueOf(this.L.LIZIZ.getIndex()), this.L.LIZIZ.getStickerUuid(), Integer.valueOf(LJJJJZ()), this.j);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJJLIIIJLLLLLLLZ(BoundingBoxScene boundingBoxScene) {
        InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIIIIZZ(this, null);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLJJL(BubbleItemType bubbleItem) {
        Intrinsics.checkNotNullParameter(bubbleItem, "bubbleItem");
        InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIILIIL(bubbleItem, this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLJLJ(BoundingBoxScene boundingBoxScene) {
        super.LJLJLJ(boundingBoxScene);
        InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJII(this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLJLLL(RectF rectF) {
        super.LJLJLLL(rectF);
        InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJII(this);
        }
    }

    public C0SZB LLIILII(int i) {
        return new C0SZB(this.L.LIZIZ.getIndex(), this.L.LIZIZ.getStickerUuid());
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public boolean LJLJL(RectF rectF) {
        if (this.a.LJJII && !this.f2231O.LJIIIIZZ()) {
            LLFF(true);
            LLIIJI(false);
            InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY = this.N;
            if (interfaceC733730SjY != null) {
                interfaceC733730SjY.LJIJI(this, false);
            }
            return true;
        }
        LLFF(true);
        InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY2 = this.N;
        if (interfaceC733730SjY2 != null) {
            interfaceC733730SjY2.LJIJI(this, false);
        }
        return true;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LLIIJI(boolean z) {
        if (C0S4R.LIZ()) {
            return;
        }
        C733290Siq c733290Siq = this.a;
        if ((!c733290Siq.LJJIJLIJ || !c733290Siq.LJJIII) && !c733290Siq.LJJIII) {
            this.f2231O.LJJIIZ().getHelpBoxView().LJII();
        } else {
            this.f2231O.LJJIIZ().getHelpBoxView().LJIJJ();
        }
        StickerMobParams stickerMobParams = this.i;
        if (stickerMobParams != null && stickerMobParams.isIMSticker()) {
            this.f2231O.LJJIIZ().getHelpBoxView().setHintTextShowInCenter(true);
        } else {
            this.f2231O.LJJIIZ().getHelpBoxView().setHintTextShowInCenter(false);
        }
        if (this.a.LJJIL) {
            this.f2231O.LJJIIZ().getHelpBoxView().LIZLLL();
        }
        this.f2231O.LJJIIZ().getHelpBoxView().LJIILJJIL();
        C733290Siq c733290Siq2 = this.a;
        if (c733290Siq2.LJJIJLIJ) {
            this.f2231O.LJJIIZ().getHelpBoxView().LJIILLIIL();
        } else {
            if (z || !c733290Siq2.LJJII) {
                return;
            }
            this.f2231O.LJJIIZ().getHelpBoxView().LJIILL();
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJIIIIZZ(float f, float f2) {
        if (this.f2231O.LJIIIIZZ() && this.f2231O.LJIIJJI(f, f2)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJIIIZ(float f, float f2) {
        if (this.f2231O.LJIIIIZZ() && this.f2231O.LJIIL(f, f2)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final boolean LJIILIIL(float f, float f2) {
        if (this.f2231O.LJIIIIZZ() && this.f2231O.LJIILJJIL(f, f2)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public boolean LJIILL(float f, float f2) {
        if (this.f2231O.LJIIIIZZ() && this.f2231O.LJIILL(f, f2)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public void LJJLIIIJL(BoundingBoxAction action, BoundingBoxScene boundingBoxScene) {
        InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY;
        Intrinsics.checkNotNullParameter(action, "action");
        int i = C733240Sil.LIZ[action.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && (interfaceC733730SjY = this.N) != null) {
                    interfaceC733730SjY.LJIJJ(this);
                    return;
                }
                return;
            }
            InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY2 = this.N;
            if (interfaceC733730SjY2 == null) {
                return;
            }
            interfaceC733730SjY2.LJIILLIIL(this);
            return;
        }
        InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY3 = this.N;
        if (interfaceC733730SjY3 == null) {
            return;
        }
        interfaceC733730SjY3.LJIIIIZZ(this, boundingBoxScene);
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJLL(float f, float f2) {
        InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY;
        if (this.L.LIZIZ.getInPixelTemplate() && (interfaceC733730SjY = this.N) != null) {
            interfaceC733730SjY.LJI(this);
        }
        this.f2231O.LJJIIZI();
        super.LJLL(f, f2);
        InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY2 = this.N;
        if (interfaceC733730SjY2 != null) {
            interfaceC733730SjY2.LIZLLL(this);
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.manager.BaseSticker
    public final void LJZI(float f, float f2) {
        ((Point) this.f2231O.LJJII().LJIIJ.getValue()).set(((int) f) - C736350Snm.LJIIIZ(C736350Snm.LIZ), (int) f2);
        super.LJZI(f, f2);
        InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY = this.N;
        if (interfaceC733730SjY != null) {
            interfaceC733730SjY.LJIIJ(this);
        }
    }

    public /* synthetic */ C733480Sj9(Context context, int i, C0SFO c0sfo, InterfaceC734980SlZ interfaceC734980SlZ, InterfaceC733730SjY interfaceC733730SjY, int i2) {
        this(context, i, c0sfo, interfaceC734980SlZ, (InterfaceC733730SjY<C733480Sj9>) ((i2 & 16) != 0 ? null : interfaceC733730SjY), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C733480Sj9(final Context context, int i, final C0SFO model, final InterfaceC734980SlZ editor, InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY, boolean z) {
        VEStickerRender<C733480Sj9> c734940SlV;
        boolean z2;
        super(model.LIZ);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.K = i;
        this.L = model;
        this.M = editor;
        this.N = interfaceC733730SjY;
        if (model.LIZIZ.isBufferSticker()) {
            c734940SlV = new C734920SlT(context, model, editor, this);
        } else if (LJJLI() == 3) {
            c734940SlV = new VEStickerRender<C733480Sj9>(context, model, editor, this) { // from class: X.0SlX
                public final C733480Sj9 LJFF;
                public final int LJI;
                public final String LJII;
                public final InfoStickerView LJIIIIZZ;

                @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender
                public final BaseSticker LJJIII() {
                    return this.LJFF;
                }

                @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender
                public final int LJJIIJ() {
                    return this.LJI;
                }

                @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender
                public final String LJJIIJZLJL() {
                    return this.LJII;
                }

                @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender
                public final InfoStickerView LJJIIZ() {
                    return this.LJIIIIZZ;
                }

                @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender, X.InterfaceC733390Sj0
                public final void LJIIIZ(float f, float f2) {
                    ViewGroup viewGroup;
                    ViewParent parent = this.LJIIIIZZ.getParent();
                    if (parent instanceof ViewGroup) {
                        viewGroup = (ViewGroup) parent;
                    } else {
                        viewGroup = null;
                    }
                    float fLIZ = C734990Sla.LIZ(this.LJFF, f, viewGroup);
                    float fLIZIZ = C734990Sla.LIZIZ(this.LJFF, f2, viewGroup);
                    C733290Siq c733290Siq = this.LIZ;
                    if (!c733290Siq.LJJIIJZLJL) {
                        fLIZ = 0.0f;
                    }
                    if (!c733290Siq.LJJIIZ) {
                        fLIZIZ = 0.0f;
                    }
                    this.LIZIZ.LJIIZILJ().invoke(this.LJFF, Float.valueOf(fLIZ), Float.valueOf(fLIZIZ), this.LJFF.j);
                    this.LJIIIIZZ.LJIIJJI(fLIZ, fLIZIZ);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(model.LIZ, editor);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(model, "model");
                    Intrinsics.checkNotNullParameter(editor, "editor");
                    Intrinsics.checkNotNullParameter(this, "sticker");
                    this.LJFF = this;
                    int index = model.LIZIZ.getIndex();
                    this.LJI = index;
                    String stickerUuid = model.LIZIZ.getStickerUuid();
                    this.LJII = stickerUuid;
                    this.LJIIIIZZ = new InfoStickerView(context, model.LIZ, this, index, stickerUuid, editor);
                }

                @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender, X.AbstractC733370Siy
                public final void LJIJJ(float f, float f2, float f3, float f4, boolean z3, boolean z4, float f5, float f6) {
                    float f7 = f;
                    float f8 = f2;
                    C733290Siq c733290Siq = this.LIZ;
                    if (!c733290Siq.LJJIIJZLJL) {
                        f7 = 0.0f;
                    }
                    if (!c733290Siq.LJJIIZ) {
                        f8 = 0.0f;
                    }
                    this.LIZIZ.LJIJ().invoke(this.LJFF, Integer.valueOf(this.LJI), this.LJII, Float.valueOf(this.LJIIIIZZ.getInnerCenterX() + f7), Float.valueOf(this.LJIIIIZZ.getInnerCenterY() + f8), Float.valueOf(f7), Float.valueOf(f8), Float.valueOf(0.0f), Float.valueOf(1.0f), Boolean.valueOf(z3), this.LJFF.j);
                    this.LJIIIIZZ.LJIIJJI(f7, f8);
                }
            };
        } else if (LJJLI() == 29) {
            Intrinsics.checkNotNull(editor, "null cannot be cast to non-null type com.ss.android.ugc.tools.sticker.info.IPixelTemplateResourceSlotEditor");
            c734940SlV = new C734940SlV(context, model, this, (InterfaceC735020Sld) editor);
        } else {
            c734940SlV = new VEStickerRender<C733480Sj9>(context, model, editor, this) { // from class: X.0SlW
                public final int LJFF;
                public final String LJI;
                public final InfoStickerView LJII;
                public final C733480Sj9 LJIIIIZZ;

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

                @Override // X.AbstractC733370Siy
                public final void LJIL(float f) {
                    this.LIZIZ.LJIIIZ().invoke(this.LJIIIIZZ, Integer.valueOf(this.LJFF), this.LJI, Float.valueOf(f), this.LJIIIIZZ.j);
                    this.LJII.setInitScale(f);
                }

                @Override // X.AbstractC733370Siy
                public final boolean LJIIJJI(float f, float f2) {
                    if (C0S4R.LIZ()) {
                        return false;
                    }
                    StickerHelpBoxView helpBoxView = this.LJII.getHelpBoxView();
                    helpBoxView.getClass();
                    RectF rectF = helpBoxView.p;
                    return new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom).contains(f, f2);
                }

                @Override // X.AbstractC733370Siy
                public final boolean LJIIL(float f, float f2) {
                    if (C0S4R.LIZ()) {
                        return false;
                    }
                    StickerHelpBoxView helpBoxView = this.LJII.getHelpBoxView();
                    helpBoxView.getClass();
                    RectF rectF = helpBoxView.c;
                    return new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom).contains(f, f2);
                }

                @Override // X.AbstractC733370Siy
                public final boolean LJIILJJIL(float f, float f2) {
                    if (C0S4R.LIZ()) {
                        return false;
                    }
                    StickerHelpBoxView helpBoxView = this.LJII.getHelpBoxView();
                    helpBoxView.getClass();
                    RectF rectF = helpBoxView.i;
                    return new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom).contains(f, f2);
                }

                @Override // X.AbstractC733370Siy
                public final boolean LJIILL(float f, float f2) {
                    if (C0S4R.LIZ()) {
                        return false;
                    }
                    StickerHelpBoxView helpBoxView = this.LJII.getHelpBoxView();
                    helpBoxView.getClass();
                    RectF rectF = helpBoxView.f;
                    return new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom).contains(f, f2);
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
        }
        this.f2231O = c734940SlV;
        this.P = true;
        if (LJJLI() != 3 && LJJLI() != 5) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.Q = z2;
        this.R = LJJLI() != 5;
        this.S = model.LIZIZ.getInPixelTemplate();
        this.T = true;
        this.U = true;
        if (!model.LIZIZ.getInPixelTemplate()) {
            c734940SlV.LJJIJ();
        } else {
            c734940SlV.LJJIIZ().LJIIIIZZ(0.0f, 0.0f);
        }
        C733290Siq c733290Siq = model.LIZ;
        c734940SlV.LJII(c733290Siq.LIZ, c733290Siq.LIZIZ);
        c734940SlV.LIZJ = new InterfaceC733730SjY<C733480Sj9>() { // from class: X.0Sja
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
            public final boolean L9() {
                InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY2 = this.a.N;
                if (interfaceC733730SjY2 == null || !interfaceC733730SjY2.L9()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LIZLLL(C733480Sj9 c733480Sj9) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJFF(C733480Sj9 c733480Sj9) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJI(C733480Sj9 c733480Sj9) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJII(C733480Sj9 c733480Sj9) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIJ(C733480Sj9 c733480Sj9) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIJJI(BaseSticker baseSticker) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIILJJIL(C733480Sj9 c733480Sj9) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIILLIIL(C733480Sj9 c733480Sj9) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJJ(C733480Sj9 c733480Sj9) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJJLI(C733480Sj9 c733480Sj9) {
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIIIZ(C733480Sj9 c733480Sj9) {
                C733480Sj9 c733480Sj92 = this.a;
                InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY2 = c733480Sj92.N;
                if (interfaceC733730SjY2 != null) {
                    interfaceC733730SjY2.LJIIIZ(c733480Sj92);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIILL(C733480Sj9 c733480Sj9) {
                C733480Sj9 c733480Sj92 = this.a;
                InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY2 = c733480Sj92.N;
                if (interfaceC733730SjY2 != null) {
                    interfaceC733730SjY2.LJIILL(c733480Sj92);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIJ(C733480Sj9 c733480Sj9) {
                C733480Sj9 c733480Sj92 = this.a;
                InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY2 = c733480Sj92.N;
                if (interfaceC733730SjY2 != null) {
                    interfaceC733730SjY2.LJIJ(c733480Sj92);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJ(C733480Sj9 c733480Sj9, BoundingBoxScene boundingBoxScene) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIIIIZZ(C733480Sj9 c733480Sj9, BoundingBoxScene boundingBoxScene) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJI(C733480Sj9 c733480Sj9, boolean z3) {
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIIL(C733480Sj9 c733480Sj9, Float f) {
                C733480Sj9 c733480Sj92 = this.a;
                InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY2 = c733480Sj92.N;
                if (interfaceC733730SjY2 != null) {
                    interfaceC733730SjY2.LJIIL(c733480Sj92, f);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIILIIL(BubbleItemType itemType, C733480Sj9 c733480Sj9) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                C733480Sj9 c733480Sj92 = this.a;
                InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY2 = c733480Sj92.N;
                if (interfaceC733730SjY2 != null) {
                    interfaceC733730SjY2.LJIILIIL(itemType, c733480Sj92);
                }
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIIZILJ(BubbleItemType itemType, C733480Sj9 c733480Sj9) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                C733480Sj9 c733480Sj92 = this.a;
                InterfaceC733730SjY<C733480Sj9> interfaceC733730SjY2 = c733480Sj92.N;
                if (interfaceC733730SjY2 != null) {
                    interfaceC733730SjY2.LJIIZILJ(itemType, c733480Sj92);
                }
            }
        };
    }
}
