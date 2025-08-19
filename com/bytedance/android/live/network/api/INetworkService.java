package com.bytedance.android.live.network.api;

import X.InterfaceC1430280nDL;
import android.view.View;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* loaded from: classes25.dex */
public interface INetworkService extends IHostNetwork, IMiddlewareNetworkService {
    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    /* synthetic */ InputStream doPost(String str, String str2, Map<String, String> map, Map<String, Object> map2);

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    /* synthetic */ InterfaceC1430280nDL<HttpResponse> downloadFile(boolean z, int i, String str, List<NameValuePair> list, Object obj);

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork, com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    /* synthetic */ InterfaceC1430280nDL<HttpResponse> downloadFileStreaming(boolean z, int i, String str, List<NameValuePair> list, Object obj);

    void ensureFeedProtoInjected(Runnable runnable);

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork, com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    /* synthetic */ InterfaceC1430280nDL<HttpResponse> get(String str, List<NameValuePair> list);

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    /* synthetic */ InterfaceC1430280nDL<HttpResponse> get(String str, List<NameValuePair> list, Boolean bool);

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork, com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    /* synthetic */ String getHostDomain();

    @Override // com.bytedance.android.live.network.api.IMiddlewareNetworkService
    void injectProtoDecoders(Map<Class, IProtoDecoder> map);

    @Override // com.bytedance.android.live.network.api.IMiddlewareNetworkService
    void loadNinePatchDrawable(IImageModel iImageModel, View view, boolean z, Runnable runnable);

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork, com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    /* synthetic */ InterfaceC1430280nDL<HttpResponse> post(String str, List<NameValuePair> list, String str2, byte[] bArr);

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    /* synthetic */ InterfaceC1430280nDL<HttpResponse> post(String str, List<NameValuePair> list, String str2, byte[] bArr, Boolean bool);

    void putCommonParams(Map<String, String> map);

    void setEnsureProtoDecodersInjected(Runnable runnable);

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    /* synthetic */ InterfaceC1430280nDL<HttpResponse> uploadFile(int i, String str, List<NameValuePair> list, String str2, byte[] bArr, long j, String str3);
}
