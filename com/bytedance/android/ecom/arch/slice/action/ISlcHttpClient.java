package com.bytedance.android.ecom.arch.slice.action;

import java.util.Map;

/* loaded from: classes.dex */
public interface ISlcHttpClient {
    String get(String str);

    String post(String str, Map<String, ? extends Object> map);
}
