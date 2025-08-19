package com.byted.mgl.merge.service.api.aweme;

import org.json.JSONObject;

/* loaded from: classes30.dex */
public interface OnInvitePanelCallback {
    void onClose(int i);

    void onError(String str);

    void onInviteClick();

    void onInviteFail(String str);

    void onInviteSuccess(JSONObject jSONObject);

    void onShow();
}
