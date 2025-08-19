package com.byted.cast.common.sink;

/* loaded from: classes43.dex */
public interface ISendResultListener extends com.byted.cast.common.api.ISendResultListener {

    /* renamed from: com.byted.cast.common.sink.ISendResultListener$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$onReceive(ISendResultListener iSendResultListener, String str) {
        }
    }

    void onError(String str, int i, String str2);

    @Override // com.byted.cast.common.api.ISendResultListener
    void onReceive(String str);

    @Override // com.byted.cast.common.api.ISendResultListener
    void onSuccess();
}
