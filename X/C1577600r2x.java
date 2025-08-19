package X;

import com.bytedance.android.live.base.model.message.IGiftGroupMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;

/* renamed from: X.0r2x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577600r2x extends AbstractC1576840r1j implements IGiftGroupMessage {
    public IBaseUser a;
    public long b;
    public String c;
    public long d;
    public ILiteGiftProtocol e;
    public int f;
    public long g;
    public IPublicAreaCommon h;
    public boolean i;
    public long j;
    public boolean k;

    @Override // X.AbstractC1576840r1j, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean canText() {
        return true;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final byte[] getRawPayload() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IBaseUser getUserInMessage() {
        return this.a;
    }

    public C1577600r2x() {
        setMessageMethod("GiftGroupMessage");
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IPublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.h == null) {
            this.h = (IPublicAreaCommon) C21248617yr.LIZLLL(IPublicAreaCommon.class);
        }
        return this.h;
    }

    @Override // com.bytedance.android.live.base.model.message.IGiftGroupMessage
    public final ILiteGiftProtocol getRealGift() {
        ILiteGiftProtocol iLiteGiftProtocol = this.e;
        if (iLiteGiftProtocol != null) {
            return iLiteGiftProtocol;
        }
        return ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).findLiteGiftById(this.b);
    }

    @Override // X.AbstractC1576840r1j, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1576840r1j, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean isCurrentRoom(long j) {
        if (this.j == j) {
            return true;
        }
        return false;
    }
}
