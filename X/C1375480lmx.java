package X;

import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.effectmanager.effect.model.Effect;

/* renamed from: X.0lmx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375480lmx implements InterfaceC1375540ln3 {
    public final /* synthetic */ C1375450lmu LIZ;

    public C1375480lmx(C1375450lmu c1375450lmu) {
        this.LIZ = c1375450lmu;
    }

    public final void LIZ(Effect effect, String str) {
        AVServiceImpl.LIZ().setLastStickerId(effect.getEffectId(), effect.getResourceId(), 33);
        InterfaceC1375510ln0 interfaceC1375510ln0 = this.LIZ.LJ;
        if (interfaceC1375510ln0 != null) {
            interfaceC1375510ln0.b2(effect, str, null);
        }
        if (!C739500Ssr.LJIILJJIL(effect) && !C739500Ssr.LJ(effect)) {
            this.LIZ.hideStickerView();
        }
    }
}
