package X;

import com.bytedance.android.live.effect.beauty.LiveBeautifyFragmentNew;
import com.bytedance.android.live.effect.template.BeautifyTemplate;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;

/* renamed from: X.0nLO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1435270nLO implements InterfaceC1436400nND {
    public final /* synthetic */ LiveBeautifyFragmentNew LIZ;

    @Override // X.InterfaceC1436400nND
    public final void onSyncStickersFailed() {
        C1435240nLL c1435240nLLZV;
        LiveBeautifyFragmentNew liveBeautifyFragmentNew = this.LIZ;
        if (liveBeautifyFragmentNew.e && (c1435240nLLZV = liveBeautifyFragmentNew.zV(BeautifyTemplate.BeautifyContentType.MAKEUPS)) != null) {
            c1435240nLLZV.setDotVisibility(false);
        }
    }

    public C1435270nLO(LiveBeautifyFragmentNew liveBeautifyFragmentNew) {
        this.LIZ = liveBeautifyFragmentNew;
    }

    @Override // X.InterfaceC1436400nND
    public final void onSyncStickersSuccess(EffectChannelResponse effectChannelResponse) {
        LiveBeautifyFragmentNew liveBeautifyFragmentNew = this.LIZ;
        if (liveBeautifyFragmentNew.e && effectChannelResponse != null) {
            liveBeautifyFragmentNew.AV(effectChannelResponse, 0);
        }
    }
}
