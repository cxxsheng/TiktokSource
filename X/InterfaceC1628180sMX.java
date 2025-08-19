package X;

import com.bytedance.android.livesdk.link.model.bridge.IRtmMessageBridge;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;

/* renamed from: X.0sMX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1628180sMX {
    InterfaceC1638720sdX LIZ(IRtmMessageBridge iRtmMessageBridge);

    void addInterceptor(IInterceptor iInterceptor);

    void addMessageListener(String str, OnMessageListener onMessageListener);

    void addWRDSMessageListener(String str, OnMessageListener onMessageListener, String str2);

    void insertMessage(IMessage iMessage, boolean z);

    void removeMessageListener(String str, OnMessageListener onMessageListener);
}
