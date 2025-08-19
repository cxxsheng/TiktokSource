package com.bytedance.android.live.livepullstream.service;

import X.InterfaceC1430280nDL;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.videoarch.strategy.network.IHttpExecutor;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.text.Charsets;

/* loaded from: classes25.dex */
public final class BuildInHttpExecutor implements IHttpExecutor {
    @Override // com.ss.videoarch.strategy.network.IHttpExecutor
    public final String executeGet(String str) {
        byte[] bArr;
        InterfaceC1430280nDL<HttpResponse> interfaceC1430280nDL;
        HttpResponse httpResponseLIZ;
        INetworkService iNetworkService = (INetworkService) ServiceManager.getService(INetworkService.class);
        if (iNetworkService == null || (interfaceC1430280nDL = iNetworkService.get(str, null)) == null || (httpResponseLIZ = interfaceC1430280nDL.LIZ()) == null || (bArr = httpResponseLIZ.LJ) == null) {
            bArr = new byte[0];
        }
        return new String(bArr, Charsets.UTF_8);
    }

    @Override // com.ss.videoarch.strategy.network.IHttpExecutor
    public final String executePost(String str, byte[] bArr, String str2, String str3) {
        byte[] bArr2;
        InterfaceC1430280nDL<HttpResponse> interfaceC1430280nDLPost;
        HttpResponse httpResponseLIZ;
        List<NameValuePair> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new NameValuePair("x-tt-request-tag", (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.live.livepullstream.service.BuildInHttpExecutor$executePost$requestTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second));
        INetworkService iNetworkService = (INetworkService) ServiceManager.getService(INetworkService.class);
        if (iNetworkService == null || (interfaceC1430280nDLPost = iNetworkService.post(str, listListOf, str3, bArr)) == null || (httpResponseLIZ = interfaceC1430280nDLPost.LIZ()) == null || (bArr2 = httpResponseLIZ.LJ) == null) {
            bArr2 = new byte[0];
        }
        return new String(bArr2, Charsets.UTF_8);
    }
}
