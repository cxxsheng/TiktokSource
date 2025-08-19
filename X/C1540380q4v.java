package X;

import android.webkit.WebResourceResponse;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.gecko.LiveResourcesDistribution;
import com.bytedance.android.livesdk.gecko.offline.IResourceService;
import com.lynx.tasm.provider.AbsTemplateProvider;
import java.io.InputStream;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q4v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540380q4v extends AbsTemplateProvider {
    public static final C1540380q4v a = new C1540380q4v();

    @Override // com.lynx.tasm.provider.AbsTemplateProvider
    public final void loadTemplate(String url, final AbsTemplateProvider.Callback callback) {
        WebResourceResponse webResourceResponseInterceptRequest;
        InputStream data;
        byte[] bytes;
        Intrinsics.checkNotNullParameter(url, "url");
        LiveResourcesDistribution liveResourcesDistribution = LiveResourcesDistribution.INSTANCE;
        IResourceService resourceClient = liveResourcesDistribution.getResourceClient(url);
        if (resourceClient != null && resourceClient.isNeedUseXResource(url) && (webResourceResponseInterceptRequest = liveResourcesDistribution.interceptRequest(null, url)) != null && (data = webResourceResponseInterceptRequest.getData()) != null && (bytes = ByteStreamsKt.readBytes(data)) != null) {
            if (callback != null) {
                callback.onSuccess(bytes);
                return;
            }
            return;
        }
        ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).loadTemplate(url, new InterfaceC1259680imB() { // from class: X.0q4w
            @Override // X.InterfaceC1259680imB
            public final void onFailed(String str) {
                AbsTemplateProvider.Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onFailed(str);
                }
            }

            @Override // X.InterfaceC1259680imB
            public final void onSuccess(byte[] bArr) {
                AbsTemplateProvider.Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onSuccess(bArr);
                }
            }
        });
    }
}
