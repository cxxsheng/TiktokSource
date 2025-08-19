package X;

import com.lynx.animax.ability.BaseAbility;
import com.lynx.animax.util.LynxAnimaX;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.image.ImageUrlRedirectUtils;
import com.lynx.tasm.event.LynxCustomEvent;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1GZl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338621GZl extends BaseAbility implements InterfaceC1139450feG {
    public boolean LJI = true;
    public final WeakReference<LynxBaseUI> LJII;
    public final WeakReference<LynxContext> LJIIIIZZ;

    @Override // com.lynx.animax.ability.BaseAbility
    public final C1139520feN LJIIJ() {
        return LynxAnimaX.inst().getScope();
    }

    @Override // X.InterfaceC1139450feG
    public final void LIZ(C1139500feL c1139500feL) {
        LJIIL("repeat", c1139500feL);
    }

    @Override // X.InterfaceC1139450feG
    public final void LIZIZ(C1139500feL c1139500feL) {
        LJIIL("completion", c1139500feL);
    }

    @Override // X.InterfaceC1139450feG
    public final void LIZJ(C1139470feI c1139470feI) {
        LJIIL("error", c1139470feI);
    }

    @Override // X.InterfaceC1139450feG
    public final void LIZLLL(C1139490feK c1139490feK) {
        LJIIL("taplayers", c1139490feK);
    }

    @Override // X.InterfaceC1139450feG
    public final void LJ(C1139500feL c1139500feL) {
        LJIIL("ready", c1139500feL);
    }

    @Override // X.InterfaceC1139450feG
    public final void LJFF(C1139500feL c1139500feL) {
        LJIIL("cancel", c1139500feL);
    }

    @Override // X.InterfaceC1139450feG
    public final void LJI(C1139500feL c1139500feL) {
        LJIIL("start", c1139500feL);
    }

    @Override // X.InterfaceC1139450feG
    public final void LJIIIIZZ(C1139480feJ c1139480feJ) {
        LJIIL("fps", c1139480feJ);
    }

    @Override // X.InterfaceC1139450feG
    public final void LJIIIZ(C1139500feL c1139500feL) {
        LJIIL("firstframe", c1139500feL);
    }

    @Override // X.InterfaceC1139450feG
    public final void LJII(C1139500feL c1139500feL) {
        if (this.LJI) {
            LJIIL("update", c1139500feL);
        }
    }

    @Override // com.lynx.animax.ability.BaseAbility
    public final String LJIIJJI(String str) {
        LynxContext lynxContext = this.LJIIIIZZ.get();
        if (lynxContext == null) {
            return str;
        }
        return ImageUrlRedirectUtils.redirectUrl(lynxContext, str);
    }

    public C2338621GZl(LynxContext lynxContext, LynxBaseUI lynxBaseUI) {
        this.LJII = new WeakReference<>(lynxBaseUI);
        this.LJIIIIZZ = new WeakReference<>(lynxContext);
        ((CopyOnWriteArrayList) this.LIZIZ).add(this);
    }

    public final void LJIIL(final String str, C1139500feL c1139500feL) {
        LynxBaseUI lynxBaseUI = this.LJII.get();
        LynxContext lynxContext = this.LJIIIIZZ.get();
        if (lynxBaseUI != null && lynxContext != null) {
            EventEmitter eventEmitter = lynxContext.getEventEmitter();
            final int sign = lynxBaseUI.getSign();
            final Map<String, Object> map = c1139500feL.LIZ;
            eventEmitter.sendCustomEvent(new LynxCustomEvent(sign, str, map) { // from class: X.18ly
                @Override // com.lynx.tasm.event.LynxCustomEvent
                public final String paramsName() {
                    return "detail";
                }
            });
        }
    }
}
