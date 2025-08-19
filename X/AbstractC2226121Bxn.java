package X;

import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.lynx.OneBullet;
import com.bytedance.bdp.app.miniapp.lynx.handler.OpenBulletContainer;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.lynx.StartUpParam;
import com.tt.miniapp.trust.BdpDynamicContainerSettingsHelper;
import com.tt.miniapp.trust.BulletEventHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Bxn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2226121Bxn extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    public final void LIZ(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("open bullet container error:%s", str), 0, 2, "F").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        final C2226141Bxp c2226141Bxp = new C2226141Bxp(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c2226141Bxp.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final OpenBulletContainer openBulletContainer = (OpenBulletContainer) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final boolean zCompareAndSet = openBulletContainer.LIZJ.compareAndSet(true, false);
        BulletEventHelper.STAGE stage = BulletEventHelper.STAGE.START;
        openBulletContainer.setBulletLoadStage(zCompareAndSet, stage.getDesc());
        BulletEventHelper bulletEventHelper = BulletEventHelper.INSTANCE;
        BdpAppContext bdpAppContext = openBulletContainer.LIZ;
        String str = c2226141Bxp.LIZJ;
        BulletEventHelper.OPERATIONTYPE operationtype = BulletEventHelper.OPERATIONTYPE.OPEN;
        bulletEventHelper.mpDynamicContainerStage(bdpAppContext, null, str, operationtype, stage, null);
        BdpDynamicContainerSettingsHelper bdpDynamicContainerSettingsHelper = BdpDynamicContainerSettingsHelper.INSTANCE;
        if (!bdpDynamicContainerSettingsHelper.getEnable()) {
            openBulletContainer.callbackData(ApiCallbackData.Builder.createFail(openBulletContainer.getApiName(), "api is disable", 0, 1, "F").build());
            BulletEventHelper.STAGE stage2 = BulletEventHelper.STAGE.ERROR;
            openBulletContainer.setBulletLoadStage(zCompareAndSet, stage2.getDesc());
            bulletEventHelper.mpDynamicContainerStage(openBulletContainer.LIZ, null, c2226141Bxp.LIZJ, operationtype, stage2, "callbackApiIsDisable");
            return;
        }
        Boolean boolValueOf = c2226141Bxp.LJI;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(bdpDynamicContainerSettingsHelper.getDelayLCP());
        }
        boolean zBooleanValue = boolValueOf.booleanValue();
        boolean z = OneBullet.LIZ;
        BdpAppContext context = openBulletContainer.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String str2 = c2226141Bxp.LJIIIIZZ;
        String str3 = c2226141Bxp.LIZIZ;
        String str4 = c2226141Bxp.LIZLLL;
        String str5 = c2226141Bxp.LIZJ;
        Intrinsics.checkNotNullExpressionValue(str5, "paramParser.schema");
        String str6 = c2226141Bxp.LJ;
        JSONObject jSONObject = c2226141Bxp.LJFF;
        if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject());
        }
        OneBullet.LIZJ(context, new StartUpParam(str2, str3, str4, str5, str6, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, zBooleanValue), new IBulletLifecycleListener.Base() { // from class: X.1Bxo
            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener.Base, com.tt.miniapp.lynx.IBulletLifecycleListener
            public final void onOpen() {
                super.onOpen();
                openBulletContainer.setBulletLoadStage(zCompareAndSet, BulletEventHelper.STAGE.OPEN.getDesc());
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener.Base, com.tt.miniapp.lynx.IBulletLifecycleListener
            public final void onClose(String containerId) throws JSONException {
                Intrinsics.checkNotNullParameter(containerId, "containerId");
                super.onClose(containerId);
                if (Intrinsics.areEqual(c2226141Bxp.LJII, "tmar")) {
                    BdpAppContext context2 = openBulletContainer.LIZ;
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("containerId", containerId);
                    C1794020wg1.LIZ(context2, "close", jSONObject2);
                }
                openBulletContainer.setBulletLoadStage(zCompareAndSet, BulletEventHelper.STAGE.CLOSE.getDesc());
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener.Base, com.tt.miniapp.lynx.IBulletLifecycleListener
            public final void onLoadFailed(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                openBulletContainer.LIZ(msg);
                super.onLoadFailed(msg);
                BdpLogger.e(openBulletContainer.LIZIZ, msg);
                OpenBulletContainer openBulletContainer2 = openBulletContainer;
                boolean z2 = zCompareAndSet;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(BulletEventHelper.STAGE.FAILED.getDesc());
                sb.append(':');
                sb.append(msg);
                openBulletContainer2.setBulletLoadStage(z2, StringBuilderCache.release(sb));
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener.Base, com.tt.miniapp.lynx.IBulletLifecycleListener
            public final void onLoadSuccess(String containerId) {
                Intrinsics.checkNotNullParameter(containerId, "containerId");
                OpenBulletContainer openBulletContainer2 = openBulletContainer;
                C2226171Bxs c2226171Bxs = new C2226171Bxs();
                c2226171Bxs.LIZ.put("containerId", containerId);
                openBulletContainer2.callbackOk(c2226171Bxs.LIZ);
                openBulletContainer.setBulletLoadStage(zCompareAndSet, BulletEventHelper.STAGE.LOADSUCCESS.getDesc());
                super.onLoadSuccess(containerId);
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener.Base, com.tt.miniapp.lynx.IBulletLifecycleListener
            public final void onLoadFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                String stackTraceString = Log.getStackTraceString(throwable);
                Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(throwable)");
                openBulletContainer.LIZ(stackTraceString);
                super.onLoadFailed(throwable);
                BdpLogger.e(openBulletContainer.LIZIZ, throwable);
                OpenBulletContainer openBulletContainer2 = openBulletContainer;
                boolean z2 = zCompareAndSet;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(BulletEventHelper.STAGE.FAILED.getDesc());
                sb.append(':');
                sb.append(stackTraceString);
                openBulletContainer2.setBulletLoadStage(z2, StringBuilderCache.release(sb));
            }
        });
    }

    public AbstractC2226121Bxn(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
