package com.alibaba.alibclinkpartner.simple.data;

import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.alibclinkpartner.simple.a;

/* loaded from: classes21.dex */
public class ALPCallbackInfo {
    public a callback;
    public String packageName;
    public String pluginRule;
    public long timeStamp;

    public boolean isDataMatch(String str, String str2) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(this.packageName) || TextUtils.isEmpty(str2) || !this.packageName.equals(str) || !this.pluginRule.equals(str2)) ? false : true;
    }

    public void onError(int i) {
        a aVar = this.callback;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    public void onSuccess(int i, Bundle bundle) {
        a aVar = this.callback;
        if (aVar != null) {
            aVar.a(i, bundle);
        }
    }
}
