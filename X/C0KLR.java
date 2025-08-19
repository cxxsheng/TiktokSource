package X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.content.settings.PoiContentSetting;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageDownloadHelper;
import com.ss.android.ugc.aweme.poi.data.PoiCommentImage;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0KLR, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KLR extends C0KLY implements StatefulMethod {
    public final Activity LIZJ() {
        Context context;
        ContextProviderFactory contextProviderFactory;
        XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
        if (contextProviderFactory2 == null || (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) == null || (context = (Context) contextProviderFactory.provideInstance(Context.class)) == null) {
            XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
            if (contextProviderFactory3 != null) {
                context = (Context) contextProviderFactory3.provideInstance(Context.class);
            } else {
                context = null;
            }
        }
        if (!(context instanceof Activity)) {
            return null;
        }
        return (Activity) context;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        C0KLP c0klp;
        AVPublishInfo aVPublishInfoN;
        C0KLW params = (C0KLW) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String strLIZ = C0KPX.LIZ(getContextProviderFactory());
        if (strLIZ == null) {
            strLIZ = "";
        }
        C520400KMh.LJII(strLIZ, params, null, null, 28);
        PoiContentSetting.LIZ.getClass();
        if (!PoiContentSetting.LIZ()) {
            C520400KMh.LJII(strLIZ, params, null, "Download ability is turned off", 16);
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Download ability is turned off", null, 4, null);
            return;
        }
        ComponentCallbacks2 componentCallbacks2LIZJ = LIZJ();
        if ((componentCallbacks2LIZJ instanceof C0KLP) && (c0klp = (C0KLP) componentCallbacks2LIZJ) != null && (aVPublishInfoN = c0klp.N()) != null) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (Object obj : params.getUrlList()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C0KLS c0kls = (C0KLS) obj;
                C520490KMq c520490KMq = new C520490KMq();
                c520490KMq.LIZ(c0kls.getId());
                c520490KMq.LJI = c0kls.getUri();
                c520490KMq.LIZLLL = c0kls.getId();
                aVPublishInfoN.addImageItem(c520490KMq);
                arrayList.add(new PoiCommentImage(c0kls.getId(), c0kls.getUrl(), c0kls.getUri(), i));
                i = i2;
            }
            PoiContentSetting.LIZ.getClass();
            if (PoiContentSetting.LIZIZ()) {
                ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS235S0300000_12(aVPublishInfoN, (AVPublishInfo) this, (C0KLR) arrayList, (List<PoiCommentImage>) 52));
            } else {
                PoiImageDownloadHelper.LJIIJJI(aVPublishInfoN, C0KPX.LIZ(getContextProviderFactory()), arrayList, null);
            }
            C0KLV c0klv = (C0KLV) XBridgeKTXKt.createXModel(C0KLV.class);
            C520400KMh.LJII(strLIZ, params, c0klv, null, 24);
            CompletionBlock.DefaultImpls.onSuccess$default(callback, c0klv, null, 2, null);
            return;
        }
        C520400KMh.LJII(strLIZ, params, null, "PublishInfo is null!", 16);
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "PublishInfo is null!", null, 4, null);
    }
}
