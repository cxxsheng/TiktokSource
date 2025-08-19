package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.RecordLivePhotoOptimize;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerModule;
import com.ss.android.ugc.effectmanager.effect.model.Effect;

/* renamed from: X.0QxH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C691280QxH implements InterfaceC691860QyD {
    public InterfaceC691860QyD LIZ;
    public final /* synthetic */ C687860Qrl LIZIZ;

    public C691280QxH(C687860Qrl c687860Qrl) {
        this.LIZIZ = c687860Qrl;
    }

    @Override // X.InterfaceC691860QyD
    public final boolean LIZ(boolean z) {
        Effect effectLIZLLL;
        boolean z2;
        boolean z3;
        boolean z4;
        C687860Qrl c687860Qrl = this.LIZIZ;
        IStickerModule iStickerModule = (IStickerModule) c687860Qrl.findReadyComponent(c687860Qrl, C0RHL.class);
        if (iStickerModule != null) {
            effectLIZLLL = C700060RRh.LIZLLL(iStickerModule);
        } else {
            effectLIZLLL = null;
        }
        boolean zLIZ = C0RQX.LIZ(effectLIZLLL);
        C687860Qrl c687860Qrl2 = this.LIZIZ;
        InterfaceC691210QxA interfaceC691210QxA = (InterfaceC691210QxA) c687860Qrl2.findReadyComponent(c687860Qrl2, InterfaceC691210QxA.class);
        if (interfaceC691210QxA != null && interfaceC691210QxA.sF()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean zLIZ2 = RecordLivePhotoOptimize.LIZ();
        if (z2 && !zLIZ2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (C701590RXe.LIZ && !zLIZ && !z3) {
            z4 = true;
        } else {
            z4 = z;
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("originAudioStatus: ");
        sb.append(z);
        sb.append(", delegateAudioRecorderStatus: ");
        sb.append(z4);
        sb.append(", isDisableMicEffect: ");
        sb.append(zLIZ);
        C1G59.LIZLLL(c1339120kqJ, "DelegateComponent", StringBuilderCache.release(sb));
        InterfaceC691860QyD interfaceC691860QyD = this.LIZ;
        if (interfaceC691860QyD != null) {
            if (!interfaceC691860QyD.LIZ(z) && !z4) {
                return false;
            }
            return true;
        }
        return z4;
    }
}
