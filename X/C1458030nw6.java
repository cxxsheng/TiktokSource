package X;

import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;

/* renamed from: X.0nw6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458030nw6 extends BaseLiveMessage implements IPublicScreenMessage {
    public User a;
    public long b;
    public ILiteGiftProtocol c;
    public PublicAreaCommon d;
    public long e;

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean canText() {
        return true;
    }

    @Override // X.AbstractC1602990rhu, com.ss.ugc.live.sdk.message.data.IMessage
    public final long getRoomId() {
        return this.e;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IBaseUser getUserInMessage() {
        return this.a;
    }

    public C1458030nw6() {
        this.type = MessageType.GIFT_GROUP;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IPublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.d == null) {
            this.d = new PublicAreaCommon();
        }
        return this.d;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean isCurrentRoom(long j) {
        if (this.e == j) {
            return true;
        }
        return false;
    }
}
