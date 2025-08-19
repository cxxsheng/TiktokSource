package X;

import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import org.json.JSONException;

/* renamed from: X.0sfs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640170sfs extends AbstractC1640110sfm<NormalGiftMessage> {
    public C1640170sfs() {
        this.a = "CMessageManager";
    }

    @Override // X.AbstractC1640110sfm
    public final InterfaceC1640190sfu<NormalGiftMessage> LJFF() {
        return new C1640160sfr();
    }

    @Override // X.AbstractC1640110sfm, X.InterfaceC1639660sf3
    public final Object LIZJ() {
        NormalGiftMessage normalGiftMessage = (NormalGiftMessage) super.LIZJ();
        if (normalGiftMessage != null) {
            normalGiftMessage.setTimeStampMap(3, C946800adX.LIZIZ());
        }
        return normalGiftMessage;
    }

    public final int LJIIL(Object obj) throws JSONException {
        NormalGiftMessage normalGiftMessage = (NormalGiftMessage) obj;
        if (normalGiftMessage == null) {
            C1642800sk7.LJIJJLI("normalMsg == null");
            return -1;
        }
        C1642800sk7.LJIILIIL(normalGiftMessage, this.g, this.h);
        normalGiftMessage.setTimeStampMap(11, this.f.size());
        normalGiftMessage.setTimeStampMap(12, this.f.LIZJ());
        this.f.put(normalGiftMessage);
        return 0;
    }
}
