package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.trust.BdpDynamicContainerSettingsHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bxy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226231Bxy extends AbstractC2226211Bxw {
    public final String LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2226231Bxy(final IApiRuntime apiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsAsyncApiHandler(apiRuntime, apiInfoEntity) { // from class: X.1Bxw
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
                C2226221Bxx c2226221Bxx = new C2226221Bxx(apiInvokeInfo);
                ApiCallbackData apiCallbackData = c2226221Bxx.LIZ;
                if (apiCallbackData != null) {
                    callbackData(apiCallbackData);
                    return;
                }
                C2226231Bxy c2226231Bxy = (C2226231Bxy) this;
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                if (!BdpDynamicContainerSettingsHelper.INSTANCE.getEnable()) {
                    c2226231Bxy.callbackData(ApiCallbackData.Builder.createFail(c2226231Bxy.getApiName(), "api is disable", 0, 1, "F").build());
                    return;
                }
                BdpBulletService bdpBulletService = (BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class);
                String str = c2226231Bxy.LIZ;
                Integer num = c2226221Bxx.LIZJ;
                if (num == null) {
                    num = 1;
                }
                int iIntValue = num.intValue();
                String str2 = c2226221Bxx.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.schema");
                bdpBulletService.preloadAndPrefetch(str, iIntValue, str2, c2226221Bxx.LIZLLL);
                c2226231Bxy.callbackOk();
            }

            {
                super(apiRuntime, apiInfoEntity);
                apiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZ = "PreloadBulletResources";
    }
}
