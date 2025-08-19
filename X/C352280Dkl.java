package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.popup.IPopupConfig;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.ec.yata.event.ability.uplink.response.UplinkFailedException;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.android.ec.yata.store.node.RenderNode;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuErrorMonitorType;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonThreadUtils;
import com.bytedance.android.shopping.sku.inner.container.SkuYataFragment;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Dkl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352280Dkl implements InterfaceC363520E6x {
    public final SkuYataFragment LIZ;

    @Override // X.C0E70
    public final void LIZ() {
    }

    @Override // X.C0E70
    @Deprecated(message = "老版的临时过渡的接口方法，SDK不再深度维护，最好不要使用")
    public final void LIZLLL(RenderNode renderNode) {
    }

    @Override // X.C0E7B
    public final void LJI(C357800Dtf c357800Dtf) {
    }

    public C352280Dkl(SkuYataFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
    }

    @Override // X.C0E7F
    public final void LJII(YataStoreData storeData) {
        Intrinsics.checkNotNullParameter(storeData, "storeData");
        Strategy strategy = storeData.LIZJ;
        Lazy lazy = SkuCommonLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onProtocolDispatchEnd(开始渲染)  source:");
        sb.append(strategy.getMode());
        SkuCommonLog.LIZJ("SkuYataProgressCallback", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC363150E5m
    public final void LJIILIIL(C358600Dux model) {
        C0E6E source = C0E6E.LIZIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(model, "model");
        Lazy lazy = SkuCommonLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFetchBegin(开始Uplink请求)  source:");
        sb.append(source.getMode());
        SkuCommonLog.LIZJ("SkuYataProgressCallback", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(source, source)) {
            this.LIZ.onUplinkStart(model);
        }
    }

    @Override // X.C0E6N
    public final void LJIIJJI(C0E6Y c0e6y, IPopupConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ.onPopupWillShow(c0e6y, config);
    }

    @Override // X.C0E7F
    public final void LJIIIZ(YataStoreData storeData, Object obj) {
        Object obj2;
        String str;
        Map map;
        Map<String, Object> mapLJIIIZ;
        Intrinsics.checkNotNullParameter(storeData, "storeData");
        Strategy strategy = storeData.LIZJ;
        Lazy lazy = SkuCommonLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onProtocolDispatchEnd(渲染结束)  source:");
        sb.append(strategy.getMode());
        SkuCommonLog.LIZJ("SkuYataProgressCallback", StringBuilderCache.release(sb));
        this.LIZ.onUpScreenFinish();
        String mode = strategy.getMode();
        C0E6E c0e6e = C0E6E.LIZIZ;
        if (Intrinsics.areEqual(mode, c0e6e.getMode())) {
            HandlerC361120Dz1 handlerC361120Dz1 = SkuCommonThreadUtils.LIZ;
            SkuCommonThreadUtils.LIZJ(new ALambdaS838S0100000_7(this, 1000));
        }
        if (Intrinsics.areEqual(strategy.getMode(), C0E6D.LIZIZ.getMode()) || Intrinsics.areEqual(strategy.getMode(), c0e6e.getMode())) {
            YaTaInstance yataInstance = this.LIZ.getYataInstance();
            Object obj3 = null;
            if (yataInstance != null && (mapLJIIIZ = yataInstance.LJIIIZ()) != null) {
                obj2 = mapLJIIIZ.get("track_common_info");
            } else {
                obj2 = null;
            }
            if ((obj2 instanceof Map) && (map = (Map) obj2) != null) {
                obj3 = map.get("bcm_event_track");
            }
            if ((obj3 instanceof String) && (str = (String) obj3) != null) {
                BtmSDK.INSTANCE.setBcmPageParams(PageFinder.via((Fragment) this.LIZ), BcmParams.Companion.fromJSON(str), true);
            }
        }
    }

    @Override // X.C0E7B
    public final void LJIIL(C357800Dtf requestModel, C352290Dkm result) throws JSONException {
        String strLIZ;
        Object obj;
        C349910Dgw c349910Dgw;
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(result, "result");
        SkuCommonLog.LIZJ("SkuYataProgressCallback", "onRequestEnd(request原子能力请求结束)");
        if (!result.LIZ) {
            C357790Dte c357790Dte = result.LIZIZ;
            Object obj2 = null;
            if (c357790Dte != null) {
                strLIZ = c357790Dte.LIZ();
            } else {
                strLIZ = null;
            }
            Map<String, Object> map = result.LIZJ;
            if (map != null) {
                obj = map.get("status_code");
            } else {
                obj = null;
            }
            String strValueOf = String.valueOf(obj);
            Map<String, Object> map2 = result.LIZJ;
            if (map2 != null) {
                obj2 = map2.get("status_msg");
            }
            String strValueOf2 = String.valueOf(obj2);
            C349920Dgx c349920DgxYk1 = this.LIZ.getViewModel().Yk1();
            if (c349920DgxYk1 != null && (c349910Dgw = c349920DgxYk1.LIZLLL) != null) {
                SkuErrorMonitorType skuErrorMonitorType = SkuErrorMonitorType.YATA_REQUEST_ERROR;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("code:");
                sb.append(strValueOf);
                sb.append("  msg:");
                sb.append(strValueOf2);
                String strRelease = StringBuilderCache.release(sb);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("error_code", strValueOf);
                jSONObject.put("error_msg", strValueOf2);
                jSONObject.put("trigger", requestModel.LIZ);
                jSONObject.put("log_id", strLIZ);
                c349910Dgw.LIZ(skuErrorMonitorType, strRelease, jSONObject);
            }
        }
    }

    @Override // X.C0E6N
    public final void LIZIZ(C0E6Y root, IPopupConfig config, Map<String, ? extends View> containerMap) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
        this.LIZ.onPopupShow(root, config, containerMap);
    }

    @Override // X.C0E6N
    public final void LIZJ(C0E6Y root, IPopupConfig config, Map<String, ? extends View> containerMap) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
        this.LIZ.onPopupDismiss(root, config, containerMap);
    }

    @Override // X.C0E6N
    public final void LJFF(C0E6Y root, IPopupConfig config, Map<String, ? extends View> containerMap) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
        this.LIZ.onMaskClick(root, config, containerMap);
    }

    @Override // X.C0E6N
    public final void LJIIIIZZ(C0E6Y root, IPopupConfig config, Map<String, ? extends View> containerMap) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
        this.LIZ.onPopupWillDismiss(root, config, containerMap);
    }

    @Override // X.InterfaceC363150E5m
    public final void LJIILL(Strategy source, Object obj, C358600Dux model, C363140E5l c363140E5l, C352370Dku responseInfo, C353200DmF c353200DmF) {
        Object obj2;
        DownLinkDataResponse response;
        UplinkFailedException uplinkFailedException;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(responseInfo, "responseInfo");
        Lazy lazy = SkuCommonLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFetchEnd(结束Uplink请求)  source:");
        sb.append(source.getMode());
        SkuCommonLog.LIZJ("SkuYataProgressCallback", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(source, C0E6E.LIZIZ)) {
            C351390DjK c351390DjKLIZIZ = null;
            if (Result.m1872isFailureimpl(obj)) {
                obj2 = null;
            } else {
                obj2 = obj;
            }
            if (!(obj2 instanceof DownLinkDataResponse) || (response = (DownLinkDataResponse) obj2) == null) {
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
                if ((thM1869exceptionOrNullimpl instanceof UplinkFailedException) && (uplinkFailedException = (UplinkFailedException) thM1869exceptionOrNullimpl) != null) {
                    response = uplinkFailedException.getResponse();
                } else {
                    response = null;
                }
                if (!(response instanceof DownLinkDataResponse)) {
                    response = null;
                }
            }
            SkuYataFragment skuYataFragment = this.LIZ;
            if (response != null) {
                c351390DjKLIZIZ = C352310Dko.LIZIZ(response);
            }
            skuYataFragment.onUplinkEnd(c351390DjKLIZIZ, model, c353200DmF);
        }
    }
}
