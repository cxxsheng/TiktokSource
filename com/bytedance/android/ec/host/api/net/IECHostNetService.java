package com.bytedance.android.ec.host.api.net;

import android.content.Context;
import com.bytedance.retrofit2.Converter;

/* loaded from: classes7.dex */
public interface IECHostNetService {
    <T> T create(String str, Class<T> cls);

    <T> T create(String str, Class<T> cls, Converter.Factory factory);

    String getNetworkAccessType(Context context);
}
