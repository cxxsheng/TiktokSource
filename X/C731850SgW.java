package X;

import android.view.View;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SgW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731850SgW extends AbstractC732600Shj implements InterfaceC732430ShS<BaseSticker> {
    public final InterfaceC733950Sju a;
    public final InterfaceC731860SgX b;
    public BaseSticker c;
    public boolean d;
    public boolean e;
    public boolean f;
    public float g;
    public float h;
    public final Lazy i;

    @Override // X.InterfaceC732430ShS
    public final void LJII() {
    }

    @Override // X.InterfaceC732430ShS
    public final void LJIIIZ() {
    }

    @Override // X.InterfaceC732430ShS
    public final void LJIIL() {
        this.d = false;
        this.e = false;
    }

    public final TextStickerV2 LIZ() {
        return (TextStickerV2) this.i.getValue();
    }

    public C731850SgW(InterfaceC733950Sju stickerService, C725140SPt listener) {
        Intrinsics.checkNotNullParameter(stickerService, "stickerService");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = stickerService;
        this.b = listener;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 395));
    }

    @Override // X.InterfaceC732430ShS
    public final /* bridge */ /* synthetic */ void LJIILL(BaseSticker baseSticker, float f, float f2) {
    }

    @Override // X.InterfaceC732430ShS
    public final boolean LJIIJJI(Object obj, float f, float f2) {
        Boolean boolValueOf;
        AbstractC733370Siy abstractC733370SiyLJJJJJL;
        BaseSticker target = (BaseSticker) obj;
        Intrinsics.checkNotNullParameter(target, "target");
        if (Intrinsics.areEqual(this.c, LIZ())) {
            this.b.P9();
            return true;
        }
        BaseSticker baseSticker = this.c;
        if (baseSticker != null && (abstractC733370SiyLJJJJJL = baseSticker.LJJJJJL()) != null) {
            boolValueOf = Boolean.valueOf(abstractC733370SiyLJJJJJL.LJIIIIZZ());
        } else {
            boolValueOf = null;
        }
        if (C759160TjT.LIZLLL(boolValueOf)) {
            BaseSticker baseSticker2 = this.c;
            Intrinsics.checkNotNull(baseSticker2);
            if (baseSticker2.LJJJJJL().LJIIJJI(f, f2)) {
                this.b.R9();
                return true;
            }
            BaseSticker baseSticker3 = this.c;
            Intrinsics.checkNotNull(baseSticker3);
            if (baseSticker3.LJJJJJL().LJIILJJIL(f, f2)) {
                this.b.J9();
                return true;
            }
            if (ADVEditorExtKt.LJFF(this.c)) {
                BaseSticker baseSticker4 = this.c;
                Intrinsics.checkNotNull(baseSticker4);
                if (baseSticker4.LJJJJJL().LJIIL(f, f2)) {
                    this.b.H9();
                    return true;
                }
            }
            if (ADVEditorExtKt.LJFF(this.c)) {
                BaseSticker baseSticker5 = this.c;
                Intrinsics.checkNotNull(baseSticker5);
                if (baseSticker5.LJJJJJL().LJIILIIL(f, f2)) {
                    this.b.O9(false);
                    return true;
                }
            }
            if (C724810SOm.LIZ()) {
                BaseSticker baseSticker6 = this.c;
                if (baseSticker6 instanceof TextStickerV2) {
                    Intrinsics.checkNotNull(baseSticker6);
                    if (baseSticker6.LJIIJJI(f, f2)) {
                        InterfaceC731860SgX interfaceC731860SgX = this.b;
                        BaseSticker baseSticker7 = this.c;
                        Intrinsics.checkNotNull(baseSticker7, "null cannot be cast to non-null type com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2");
                        interfaceC731860SgX.I9((TextStickerV2) baseSticker7);
                        return true;
                    }
                }
                BaseSticker baseSticker8 = this.c;
                if (baseSticker8 instanceof C733600SjL) {
                    Intrinsics.checkNotNull(baseSticker8, "null cannot be cast to non-null type com.ss.android.ugc.aweme.editSticker.text.template.v2.TextTemplateStickerV2");
                    if (!C733590SjK.LIZJ(((C733600SjL) baseSticker8).L.LIZIZ) && !ADVEditorExtKt.LJI(this.c) && !ADVEditorExtKt.LJFF(this.c)) {
                        BaseSticker baseSticker9 = this.c;
                        Intrinsics.checkNotNull(baseSticker9);
                        if (baseSticker9.LJIIJJI(f, f2)) {
                            InterfaceC731860SgX interfaceC731860SgX2 = this.b;
                            BaseSticker baseSticker10 = this.c;
                            Intrinsics.checkNotNull(baseSticker10, "null cannot be cast to non-null type com.ss.android.ugc.aweme.editSticker.text.template.v2.TextTemplateStickerV2");
                            interfaceC731860SgX2.I9((C733600SjL) baseSticker10);
                            return true;
                        }
                    }
                }
            }
            if (ADVEditorExtKt.LJI(this.c)) {
                BaseSticker baseSticker11 = this.c;
                Intrinsics.checkNotNull(baseSticker11);
                if (baseSticker11.LJJJJJL().LJIILIIL(f, f2)) {
                    this.b.O9(false);
                    return true;
                }
            }
            if (ADVEditorExtKt.LJI(this.c)) {
                BaseSticker baseSticker12 = this.c;
                Intrinsics.checkNotNull(baseSticker12);
                if (baseSticker12.LJJJJJL().LJIIL(f, f2)) {
                    this.b.H9();
                    return true;
                }
            }
            BaseSticker baseSticker13 = this.c;
            Intrinsics.checkNotNull(baseSticker13);
            if (baseSticker13.LJJJJJL().LJIIL(f, f2)) {
                this.b.removeSticker();
                return true;
            }
        }
        if (target.LJJLI() == 5 && (target instanceof C733480Sj9)) {
            if (!C0S4R.LIZ()) {
                C733480Sj9 c733480Sj9 = (C733480Sj9) target;
                c733480Sj9.f2231O.LJJIIZ().getHelpBoxView().LJIJ();
                if (!c733480Sj9.L.LIZ.LJJIIJ) {
                    c733480Sj9.f2231O.LJJIIZ().getHelpBoxView().LJI();
                }
            }
            if (target.LJLIL()) {
                this.b.O9(true);
                return true;
            }
        }
        if (ADVEditorExtKt.LJI(target) && (target instanceof C733600SjL) && target.LJLIL()) {
            this.b.O9(true);
            return true;
        }
        if (target.LJJLI() == 0 && (target instanceof C733480Sj9) && !C0S4R.LIZ()) {
            ((C733480Sj9) target).f2231O.LJJIIZ().getHelpBoxView().LJIIZILJ();
        }
        if (target.LJJLI() == 11 && (target instanceof C733480Sj9) && !C0S4R.LIZ()) {
            ((C733480Sj9) target).f2231O.LJJIIZ().getHelpBoxView().LJIIZILJ();
        }
        if (ADVEditorExtKt.LJI(target) && (target instanceof C733600SjL) && !C0S4R.LIZ()) {
            ((C733600SjL) target).L0.LJJIII().LJIIZILJ();
        }
        this.b.K9(target);
        return false;
    }

    @Override // X.InterfaceC732430ShS
    public final /* bridge */ /* synthetic */ void LJIIIIZZ(BaseSticker baseSticker, float f, float f2, float f3, float f4) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0095, code lost:
    
        if (r0.LJJJJJL().LJIILJJIL(r2, r1) != false) goto L35;
     */
    @Override // X.InterfaceC732430ShS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.tools.sticker.manager.BaseSticker LJIIJ(int r10, int r11, float r12, float r13, kotlin.jvm.functions.Function2 r14) {
        /*
            Method dump skipped, instructions count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C731850SgW.LJIIJ(int, int, float, float, kotlin.jvm.functions.Function2):com.ss.android.ugc.tools.sticker.manager.BaseSticker");
    }

    @Override // X.InterfaceC732430ShS
    public final boolean LJIILIIL(BaseSticker baseSticker, View touchLayer, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        BaseSticker target = baseSticker;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
        if (Intrinsics.areEqual(this.c, LIZ())) {
            return true;
        }
        if (!target.LJLIL() && !Intrinsics.areEqual(this.a.LJJJI(), target)) {
            return true;
        }
        if (!z) {
            this.e = true;
        }
        return false;
    }

    @Override // X.InterfaceC732430ShS
    public final boolean LJIILJJIL(BaseSticker baseSticker, View touchLayer, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z) {
        String str;
        boolean z2;
        BaseSticker target = baseSticker;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
        if (Intrinsics.areEqual(this.c, LIZ())) {
            return true;
        }
        if (!target.LJLIL() && !Intrinsics.areEqual(this.a.LJJJI(), target)) {
            return true;
        }
        if (!z) {
            if (!this.f) {
                this.d = true;
            }
        } else if (this.d) {
            this.b.M9(target);
        } else if (this.e) {
            InterfaceC731860SgX interfaceC731860SgX = this.b;
            if (target.LJJJJZI() > this.g) {
                str = "zoom_out";
            } else if (target.LJJJJZI() < this.g) {
                str = "zoom_in";
            } else {
                str = "none";
            }
            if (target.LJJJJLI() == this.h) {
                z2 = true;
            } else {
                z2 = false;
            }
            interfaceC731860SgX.L9(target, str, true ^ z2);
        } else {
            this.b.N9(target);
        }
        return false;
    }
}
