package com.bytedance.android.livelite.network;

import X.C0HOJ;
import java.util.List;

/* loaded from: classes3.dex */
public interface IHostNetwork {
    C0HOJ<Object> get(String str, List<NameValuePair> list);

    C0HOJ<Object> get(String str, List<NameValuePair> list, Boolean bool);

    String getHostDomain();

    C0HOJ<Object> post(String str, List<NameValuePair> list, String str2, byte[] bArr);

    C0HOJ<Object> post(String str, List<NameValuePair> list, String str2, byte[] bArr, Boolean bool);
}
