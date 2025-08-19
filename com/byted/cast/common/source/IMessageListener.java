package com.byted.cast.common.source;

/* loaded from: classes43.dex */
public interface IMessageListener {
    void onMessage(ServiceInfo serviceInfo, String str);

    String onMessageSync(String str);
}
