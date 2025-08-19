package X;

import com.bytedance.bdp.app.miniapp.lynx.OneBullet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapp.trust.BulletEventHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1By1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226261By1 extends AbstractC2226241Bxz {
    public final String LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2226261By1(final IApiRuntime apiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsAsyncApiHandler(apiRuntime, apiInfoEntity) { // from class: X.1Bxz
            public final BdpAppContext LIZ;

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
                C2226251By0 c2226251By0 = new C2226251By0(apiInvokeInfo);
                ApiCallbackData apiCallbackData = c2226251By0.LIZ;
                if (apiCallbackData != null) {
                    callbackData(apiCallbackData);
                    return;
                }
                C2226261By1 c2226261By1 = (C2226261By1) this;
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                boolean z = OneBullet.LIZ;
                String str = c2226251By0.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(str, "paramParser.containerId");
                String strLIZ = OneBullet.LIZ(str);
                BulletEventHelper.STAGE stage = BulletEventHelper.STAGE.SUCCESS;
                if (strLIZ == null) {
                    c2226261By1.callbackOk();
                } else {
                    c2226261By1.callbackInternalError(strLIZ);
                    stage = BulletEventHelper.STAGE.FAILED;
                    BdpLogger.e(c2226261By1.LIZIZ, strLIZ);
                }
                BulletEventHelper bulletEventHelper = BulletEventHelper.INSTANCE;
                BdpAppContext bdpAppContext = c2226261By1.LIZ;
                String str2 = c2226251By0.LIZIZ;
                bulletEventHelper.mpDynamicContainerStage(bdpAppContext, str2, str2, BulletEventHelper.OPERATIONTYPE.CLOSE, stage, strLIZ);
                C2226341By9.LIZ(c2226261By1.LIZ, c2226251By0.LIZIZ);
            }

            {
                super(apiRuntime, apiInfoEntity);
                this.LIZ = apiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = "CloseBulletContainer";
    }
}
