package X;

import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.RecordSlideLogicComponent$actionConfig$1;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rhl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707140Rhl extends C708980Rkj {
    public final C2301191Eva LJIILIIL;
    public final IActionConfig LJIILJJIL;
    public SlipEffect LJIILL;
    public SlipEffect.SlipHotEffect LJIILLIIL;
    public boolean LJIIZILJ;
    public PresetResource LJIJ;
    public boolean LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public int LJIL;
    public C2301291Evk LJJ;
    public String LJJI;

    @Override // X.C708980Rkj
    public final C2301191Eva LIZJ() {
        return this.LJIILIIL;
    }

    @Override // X.C708980Rkj
    public final void LIZLLL(C431710Gpa effectModel) {
        IStickerRepository iStickerRepositoryLJJIJIIJIL;
        C0RWK c0rwkLJIIJ;
        Intrinsics.checkNotNullParameter(effectModel, "effectModel");
        Effect effect = effectModel.LIZ;
        InterfaceC700130RRo interfaceC700130RRo = this.LJIIJ;
        if (interfaceC700130RRo != null && (iStickerRepositoryLJJIJIIJIL = interfaceC700130RRo.LJJIJIIJIL()) != null && (c0rwkLJIIJ = iStickerRepositoryLJJIJIIJIL.LJIIJ()) != null && c0rwkLJIIJ.LIZIZ(effect, true)) {
            this.LJI.add(effect);
            return;
        }
        InterfaceC700130RRo interfaceC700130RRo2 = this.LJIIJ;
        if (interfaceC700130RRo2 == null) {
            return;
        }
        interfaceC700130RRo2.LJFF(effectModel, new C707150Rhm(this, effect));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C707140Rhl(C2301191Eva slideConfig, RecordSlideLogicComponent$actionConfig$1 actionConfig) {
        super(slideConfig, actionConfig);
        Intrinsics.checkNotNullParameter(slideConfig, "slideConfig");
        Intrinsics.checkNotNullParameter(actionConfig, "actionConfig");
        this.LJIILIIL = slideConfig;
        this.LJIILJJIL = actionConfig;
        this.LJJI = "";
    }
}
