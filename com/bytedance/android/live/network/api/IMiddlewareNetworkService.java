package com.bytedance.android.live.network.api;

import X.C1DG2;
import X.C1DGE;
import X.InterfaceC1430280nDL;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.google.gson.Gson;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* loaded from: classes25.dex */
public interface IMiddlewareNetworkService extends IService, IMiddlewareHostNetwork {
    /* synthetic */ InputStream doPost(String str, String str2, Map<String, String> map, Map<String, Object> map2);

    /* synthetic */ InterfaceC1430280nDL<HttpResponse> downloadFile(boolean z, int i, String str, List<NameValuePair> list, Object obj);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    /* synthetic */ InterfaceC1430280nDL<HttpResponse> downloadFileStreaming(boolean z, int i, String str, List<NameValuePair> list, Object obj);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    /* synthetic */ InterfaceC1430280nDL<HttpResponse> get(String str, List<NameValuePair> list);

    /* synthetic */ InterfaceC1430280nDL<HttpResponse> get(String str, List<NameValuePair> list, Boolean bool);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    Map<String, String> getCommonParams();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    /* synthetic */ String getHostDomain();

    <T> IProtoDecoder<T> getProtoDecoder(Class<T> cls);

    void injectProtoDecoders(Map<Class, IProtoDecoder> map);

    void interceptResponseBody(String str, Object obj, String str2, String str3, String str4);

    void loadNinePatchDrawable(IImageModel iImageModel, View view, boolean z, Runnable runnable);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    /* synthetic */ InterfaceC1430280nDL<HttpResponse> post(String str, List<NameValuePair> list, String str2, byte[] bArr);

    /* synthetic */ InterfaceC1430280nDL<HttpResponse> post(String str, List<NameValuePair> list, String str2, byte[] bArr, Boolean bool);

    Gson provideNetworkGson();

    Gson provideUploadLinkGson();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    /* synthetic */ C1DGE registerWsChannel(Context context, String str, Map<String, String> map, Map<String, String> map2, C1DG2 c1dg2, int i, String str2);

    /* synthetic */ InterfaceC1430280nDL<HttpResponse> uploadFile(int i, String str, List<NameValuePair> list, String str2, byte[] bArr, long j, String str3);
}
