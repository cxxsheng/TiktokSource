package X;

import android.util.Log;
import com.bytedance.bdp.app.minigame.lynx.GameBullet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.lynx.MiniGameBulletStartUpParam;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Bxu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2226191Bxu extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    public final void LIZ(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("open bullet container error:%s", str), 0, 2, "F").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C2226201Bxv c2226201Bxv = new C2226201Bxv(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c2226201Bxv.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C2226181Bxt c2226181Bxt = (C2226181Bxt) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = c2226181Bxt.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema=");
        sb.append(c2226201Bxv);
        sb.append(".schema container_type=");
        sb.append(c2226201Bxv.LIZIZ);
        sb.append(" tag=");
        sb.append(c2226201Bxv.LJI);
        sb.append(" inMainProcess=");
        sb.append(c2226201Bxv.LIZJ.booleanValue());
        sb.append(" initialData=");
        sb.append(c2226201Bxv.LJ);
        sb.append(" globalProps=");
        sb.append(c2226201Bxv.LJFF);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        Lazy lazy = GameBullet.LIZ;
        BdpAppContext context = c2226181Bxt.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String str2 = c2226201Bxv.LIZIZ;
        Boolean bool = c2226201Bxv.LIZJ;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.inMainProcess");
        boolean zBooleanValue = bool.booleanValue();
        String str3 = c2226201Bxv.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(str3, "paramParser.schema");
        GameBullet.LIZIZ(context, new MiniGameBulletStartUpParam(str2, zBooleanValue, str3, c2226201Bxv.LJI, c2226201Bxv.LJ, c2226201Bxv.LJFF), new IBulletLifecycleListener.Base() { // from class: X.1Bxq
            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener.Base, com.tt.miniapp.lynx.IBulletLifecycleListener
            public final void onOpen() {
                super.onOpen();
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener.Base, com.tt.miniapp.lynx.IBulletLifecycleListener
            public final void onClose(String containerId) throws JSONException {
                Intrinsics.checkNotNullParameter(containerId, "containerId");
                super.onClose(containerId);
                BdpAppContext context2 = c2226181Bxt.LIZ;
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("containerId", containerId);
                C495190JNi.LIZ(context2, "close", jSONObject);
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener.Base, com.tt.miniapp.lynx.IBulletLifecycleListener
            public final void onLoadFailed(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                c2226181Bxt.LIZ(msg);
                super.onLoadFailed(msg);
                BdpLogger.e(c2226181Bxt.LIZIZ, msg);
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener.Base, com.tt.miniapp.lynx.IBulletLifecycleListener
            public final void onLoadSuccess(String containerId) {
                Intrinsics.checkNotNullParameter(containerId, "containerId");
                C2226181Bxt c2226181Bxt2 = c2226181Bxt;
                C2226161Bxr c2226161Bxr = new C2226161Bxr();
                c2226161Bxr.LIZ.put("containerId", containerId);
                c2226181Bxt2.callbackOk(c2226161Bxr.LIZ);
                super.onLoadSuccess(containerId);
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener.Base, com.tt.miniapp.lynx.IBulletLifecycleListener
            public final void onLoadFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                String stackTraceString = Log.getStackTraceString(throwable);
                Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(throwable)");
                c2226181Bxt.LIZ(stackTraceString);
                super.onLoadFailed(throwable);
                BdpLogger.e(c2226181Bxt.LIZIZ, throwable);
            }
        });
    }

    public AbstractC2226191Bxu(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
