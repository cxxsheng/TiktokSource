package com.bytedance.android.livehostapi.business.depend.xplay;

/* loaded from: classes25.dex */
public interface IXplayMessageInterface {

    /* loaded from: classes4.dex */
    public interface ReceiveMsgListener {
        void onReceiveCustomMsg(String str);

        void onReceiveExitGameRequest();
    }

    public interface SendMsgListener {
        void onSendResult(boolean z, int i, String str, String str2);
    }

    void registerReceiveMsgListener(ReceiveMsgListener receiveMsgListener);

    void sendFrequentCustomMessage(String str);

    void sendMsgWithListener(String str, SendMsgListener sendMsgListener);
}
