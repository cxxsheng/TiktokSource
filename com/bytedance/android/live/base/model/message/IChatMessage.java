package com.bytedance.android.live.base.model.message;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import java.util.Map;

/* loaded from: classes27.dex */
public interface IChatMessage extends IPinMessage {
    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    Map<String, String> getBuriedPoint();

    String getChatContent();

    IBaseUser getChatUserInfo();

    IPublicAreaCommon getCommonArea();

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    long getPinMessageShowArea();

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    IBaseUser getPinUser();

    IText getRichText();

    /* renamed from: com.bytedance.android.live.base.model.message.IChatMessage$-CC, reason: invalid class name */
    /* loaded from: classes51.dex */
    public final /* synthetic */ class CC {
        public static Map $default$getBuriedPoint(IChatMessage iChatMessage) {
            return null;
        }

        public static long $default$getPinMessageShowArea(IChatMessage iChatMessage) {
            return 2L;
        }
    }
}
