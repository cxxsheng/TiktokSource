package com.byted.cast.common.api;

/* loaded from: classes43.dex */
public interface ISendResultListener {

    /* renamed from: com.byted.cast.common.api.ISendResultListener$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$onFailure(ISendResultListener iSendResultListener, int i, String str) {
        }

        public static void $default$onReceive(ISendResultListener iSendResultListener, String str) {
        }
    }

    void onFailure(int i, String str);

    void onReceive(String str);

    void onSuccess();
}
