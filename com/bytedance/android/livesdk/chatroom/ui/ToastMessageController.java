package com.bytedance.android.livesdk.chatroom.ui;

import X.C2446409bX;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ToastMessageController implements OnMessageListener {
    public ToastMessageController(RoomContext roomContext) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        roomContext.LJIIL().LIZ(new ALambdaS889S0100000_5(this, 100));
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage msg) {
        C2446409bX c2446409bX;
        String str;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if ((msg instanceof C2446409bX) && (c2446409bX = (C2446409bX) msg) != null && (str = c2446409bX.a) != null) {
            ToastUtil.centerToast(str);
        }
    }
}
