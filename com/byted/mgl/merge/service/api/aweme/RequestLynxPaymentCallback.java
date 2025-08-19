package com.byted.mgl.merge.service.api.aweme;

import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface RequestLynxPaymentCallback {

    /* renamed from: com.byted.mgl.merge.service.api.aweme.RequestLynxPaymentCallback$-CC, reason: invalid class name */
    /* loaded from: classes30.dex */
    public final /* synthetic */ class CC {
        public static void $default$payWidthType(RequestLynxPaymentCallback requestLynxPaymentCallback, String str) {
        }
    }

    JSONObject getMiniGameEventCommonParams();

    void onFailed(int i, String str);

    void onSuccess(int i, String str);

    void payWidthType(String str);
}
