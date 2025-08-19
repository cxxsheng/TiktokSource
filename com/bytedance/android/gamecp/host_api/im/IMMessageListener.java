package com.bytedance.android.gamecp.host_api.im;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public interface IMMessageListener {
    void onMessage(LiveImType liveImType, IMMessage iMMessage);

    void onMessage(String str, String str2);

    public static final class DefaultImpls {
        public static void onMessage(IMMessageListener iMMessageListener, LiveImType type, IMMessage message) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(message, "message");
        }

        public static void onMessage(IMMessageListener iMMessageListener, String type, String msg) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(msg, "msg");
            IMMessageListenerKt.decode(iMMessageListener, type, msg);
        }
    }
}
