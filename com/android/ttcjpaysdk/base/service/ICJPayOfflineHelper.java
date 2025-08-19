package com.android.ttcjpaysdk.base.service;

import android.content.Context;
import android.webkit.WebResourceResponse;

/* loaded from: classes26.dex */
public interface ICJPayOfflineHelper {
    boolean checkCJGeckoUseful(String str);

    boolean checkLiveChannelUseful(String str);

    void forceUpdateChannel(IUpdateConfig iUpdateConfig);

    String getAK();

    String getChannel(String str);

    String getChannelVersion(String str);

    String getOfflineDir();

    WebResourceResponse shouldInterceptRequestByUrl(String str, Context context);
}
