package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;

/* renamed from: X.0QRq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public interface InterfaceC674670QRq {
    void onAvatarClickEvent(String str, NormalGiftMessage normalGiftMessage);

    void onGiftEndEvent(IBaseUser iBaseUser, String str, long j, IGiftMessage iGiftMessage, long j2);

    void onSpecialEffectEvent(IGiftMessage iGiftMessage);

    void onTrayClickEvent(NormalGiftMessage normalGiftMessage);
}
