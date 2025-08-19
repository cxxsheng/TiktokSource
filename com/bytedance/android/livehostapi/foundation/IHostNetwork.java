package com.bytedance.android.livehostapi.foundation;

import X.C1DG2;
import X.C1DGE;
import X.InterfaceC1430280nDL;
import X.InterfaceC1479160oUB;
import X.InterfaceC444310HNq;
import android.content.Context;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* loaded from: classes25.dex */
public interface IHostNetwork extends IMiddlewareHostNetwork, IHostNetworkForSaas {
    /* synthetic */ InputStream doPost(String str, String str2, Map<String, String> map, Map<String, Object> map2);

    /* synthetic */ InterfaceC1430280nDL<HttpResponse> downloadFile(boolean z, int i, String str, List<NameValuePair> list, Object obj);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    /* synthetic */ InterfaceC1430280nDL<HttpResponse> downloadFileStreaming(boolean z, int i, String str, List<NameValuePair> list, Object obj);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    /* synthetic */ InterfaceC1430280nDL<HttpResponse> get(String str, List<NameValuePair> list);

    /* synthetic */ InterfaceC1430280nDL<HttpResponse> get(String str, List<NameValuePair> list, Boolean bool);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    /* synthetic */ Map<String, String> getCommonParams();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    /* synthetic */ String getHostDomain();

    InterfaceC1479160oUB getRetrofitInstanceV2();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    /* synthetic */ InterfaceC1430280nDL<HttpResponse> post(String str, List<NameValuePair> list, String str2, byte[] bArr);

    /* synthetic */ InterfaceC1430280nDL<HttpResponse> post(String str, List<NameValuePair> list, String str2, byte[] bArr, Boolean bool);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    C1DGE registerWsChannel(Context context, String str, Map<String, String> map, Map<String, String> map2, C1DG2 c1dg2, int i, String str2);

    /* synthetic */ InterfaceC1430280nDL<HttpResponse> uploadFile(int i, String str, List<NameValuePair> list, String str2, byte[] bArr, long j, String str3);

    InterfaceC1430280nDL<HttpResponse> uploadLargeFile(int i, String str, List<NameValuePair> list, File file, InterfaceC444310HNq interfaceC444310HNq);
}
