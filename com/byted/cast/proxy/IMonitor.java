package com.byted.cast.proxy;

import java.util.Map;

/* loaded from: classes30.dex */
public interface IMonitor {
    void onEvent(String str, Event event);

    void onEvent(String str, Map<String, String> map);

    void onException(String str, Exception exc);
}
