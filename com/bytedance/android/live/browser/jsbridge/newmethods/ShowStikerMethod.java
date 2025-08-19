package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.bytedance.android.livesdk.chatroom.event.OpenStickerEventKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;

/* loaded from: classes25.dex */
public final class ShowStikerMethod extends BaseStatelessMethod<Params, Object> {

    public static final class Params {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(Params params, CallContext callContext) {
        RxBus.LIZJ().LIZ(new OpenStickerEventKt());
        return null;
    }
}
