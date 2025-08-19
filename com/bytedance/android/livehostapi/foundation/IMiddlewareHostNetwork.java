package com.bytedance.android.livehostapi.foundation;

import X.C1DG2;
import X.C1DGE;
import X.InterfaceC1430280nDL;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import java.util.List;
import java.util.Map;

/* loaded from: classes25.dex */
public interface IMiddlewareHostNetwork extends IService {
    InterfaceC1430280nDL<HttpResponse> downloadFileStreaming(boolean z, int i, String str, List<NameValuePair> list, Object obj);

    InterfaceC1430280nDL<HttpResponse> get(String str, List<NameValuePair> list);

    Map<String, String> getCommonParams();

    String getHostDomain();

    InterfaceC1430280nDL<HttpResponse> post(String str, List<NameValuePair> list, String str2, byte[] bArr);

    C1DGE registerWsChannel(Context context, String str, Map<String, String> map, Map<String, String> map2, C1DG2 c1dg2, int i, String str2);
}
