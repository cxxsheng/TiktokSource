package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BxC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2225751BxC extends AbstractC2225741BxB {
    public final String LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2225751BxC(final IApiRuntime sandboxAppApiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsAsyncApiHandler(sandboxAppApiRuntime, apiInfoEntity) { // from class: X.1BxB
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
                C2225731BxA c2225731BxA = new C2225731BxA(apiInvokeInfo);
                ApiCallbackData apiCallbackData = c2225731BxA.LIZ;
                if (apiCallbackData != null) {
                    callbackData(apiCallbackData);
                    return;
                }
                C2225751BxC c2225751BxC = (C2225751BxC) this;
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                BdpLogger.i(c2225751BxC.LIZ, c2225731BxA.LIZIZ);
                C2225761BxD c2225761BxD = new C2225761BxD();
                c2225761BxD.LIZ.put("errNo", 0);
                c2225761BxD.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "reportLocalExperimentalData: ok");
                c2225751BxC.callbackOk(c2225761BxD.LIZ);
            }

            {
                super(sandboxAppApiRuntime, apiInfoEntity);
                sandboxAppApiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZ = "reportLocalExperimentalData";
    }
}
