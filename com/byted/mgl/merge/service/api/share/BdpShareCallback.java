package com.byted.mgl.merge.service.api.share;

import org.json.JSONArray;

/* loaded from: classes30.dex */
public interface BdpShareCallback {

    public enum ProcessResult {
        CUT_TEMPLATE_PROCESS_FAIL
    }

    void onCancel(String str);

    void onFail(String str, JSONArray jSONArray);

    void onProcess(ProcessResult processResult);

    void onPublishResponseFinish(boolean z, String str, boolean z2, String str2, boolean z3, String str3);

    void onSuccess(String str, JSONArray jSONArray);
}
