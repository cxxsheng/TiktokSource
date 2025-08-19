package X;

import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.host.share.ImExtraParams;
import com.bytedance.locallife.host.share.QrCodeShareInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.google.gson.Gson;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15uW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20712115uW extends AbstractC20711715uS {
    public final String LIZ(InterfaceC20712315uY interfaceC20712315uY) {
        Object obj = interfaceC20712315uY.getImExtra().get("groupbuy_track_params");
        if (obj == null) {
            obj = "{}";
        }
        return C1910160zhL.LJI(obj).optString("product_id");
    }

    public final void LIZLLL(InterfaceC20712515ua interfaceC20712515ua) {
        interfaceC20712515ua.setCode(0);
        interfaceC20712515ua.setButton("");
        InterfaceC20711915uU interfaceC20711915uU = (InterfaceC20711915uU) XBridgeKTXKt.createXModel(InterfaceC20711915uU.class);
        interfaceC20711915uU.setMsg("cancel");
        interfaceC20712515ua.setData(interfaceC20711915uU);
    }

    public final Object LIZIZ(Class cls, Map map) {
        Object objCreateFailure;
        try {
            Gson gson = HostServiceUtilsKt.LJJLI().getGson();
            if (gson != null) {
                objCreateFailure = gson.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)), cls);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.br.com.met.xpo9", "gvasaf1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            return null;
        }
        return objCreateFailure;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final void handle(IBDXBridgeContext bridgeContext, InterfaceC20712315uY params, final CompletionBlock<InterfaceC20712515ua> callback) {
        String strOptString;
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        bridgeContext.getOwnerActivity();
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity == null) {
            return;
        }
        String traceSessionId = params.getTraceSessionId();
        JSONObject jSONObjectLIZJ = HostServiceUtilsKt.LJJJJL().LIZJ(traceSessionId);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(params.getCommandShareParams()));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject(params.commandShareParams).toString()");
        ImExtraParams imExtraParams = (ImExtraParams) LIZIZ(ImExtraParams.class, params.getImExtra());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String activityId = LIZ(params);
        if (jSONObjectLIZJ != null) {
            strOptString = jSONObjectLIZJ.optString("enterprise_tab_extra");
        } else {
            strOptString = null;
        }
        if (C028N.LIZ(activityId)) {
            Intrinsics.checkNotNullExpressionValue(activityId, "activityId");
            linkedHashMap2.put("activity_id", activityId);
        }
        if (strOptString != null && strOptString.length() != 0) {
            linkedHashMap2.put("enterprise_tab_extra", strOptString);
        }
        List<String> list = C028M.LIZ;
        C20687215qV c20687215qV = new C20687215qV(params.getImage(), C028M.LIZ(params.getInnerUrl(), linkedHashMap2), CollectionsKt__CollectionsJVMKt.listOf("qzone"), CollectionsKt__CollectionsJVMKt.listOf("copylink"), params.getTitle(), C028M.LIZ(params.getUrl(), linkedHashMap2), "share_native", params.getDesc(), CollectionsKt__CollectionsKt.listOf((Object[]) new C14PZ[]{new C14PZ("chat_merge", "", 1, null), new C14PZ("weixin_moments", "", 5, null), new C14PZ("weixin", "", 5, null), new C14PZ("qq", "", 5, null), new C14PZ("weibo", "", 5, null)}));
        QrCodeShareInfo qrCodeShareInfo = (QrCodeShareInfo) LIZIZ(QrCodeShareInfo.class, params.getQrcodeShareInfo());
        String aweType = params.getAweType();
        if (aweType == null) {
            aweType = "2604";
        }
        C20687415qX c20687415qX = new C20687415qX(c20687215qV, qrCodeShareInfo, aweType, params.getReportUrl(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, imExtraParams, new InterfaceC20687815qb() { // from class: X.15uZ
            public final InterfaceC20712515ua LIZ;

            @Override // X.InterfaceC20687815qb
            public final void LIZ() {
                this.LIZIZ.LIZLLL(this.LIZ);
            }

            @Override // X.InterfaceC20687815qb
            public final void onDismiss() {
                this.LIZIZ.getClass();
                if (Intrinsics.areEqual((Object) this.LIZ.getCode(), (Object) (-1))) {
                    this.LIZIZ.LIZLLL(this.LIZ);
                }
                callback.onRawSuccess(this.LIZ);
            }

            @Override // X.InterfaceC20687815qb
            public final void LIZJ(String actionKey) {
                Intrinsics.checkNotNullParameter(actionKey, "actionKey");
                if (TextUtils.equals(actionKey, "copy")) {
                    C20712115uW c20712115uW = this.LIZIZ;
                    InterfaceC20712515ua interfaceC20712515ua = this.LIZ;
                    c20712115uW.getClass();
                    interfaceC20712515ua.setCode(1);
                    interfaceC20712515ua.setButton("copy");
                }
            }

            {
                InterfaceC20712515ua interfaceC20712515ua = (InterfaceC20712515ua) XBridgeKTXKt.createXModel(InterfaceC20712515ua.class);
                interfaceC20712515ua.setCode(-1);
                interfaceC20712515ua.setButton("");
                this.LIZ = interfaceC20712515ua;
            }

            @Override // X.InterfaceC20687815qb
            public final void LIZIZ(String channelKey, boolean z) {
                Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                if (z) {
                    C20712115uW c20712115uW = this.LIZIZ;
                    InterfaceC20712515ua interfaceC20712515ua = this.LIZ;
                    c20712115uW.getClass();
                    interfaceC20712515ua.setCode(1);
                    interfaceC20712515ua.setButton(channelKey);
                    return;
                }
                C20712115uW c20712115uW2 = this.LIZIZ;
                InterfaceC20712515ua interfaceC20712515ua2 = this.LIZ;
                c20712115uW2.getClass();
                interfaceC20712515ua2.setCode(0);
                interfaceC20712515ua2.setButton(channelKey);
                InterfaceC20711915uU interfaceC20711915uU = (InterfaceC20711915uU) XBridgeKTXKt.createXModel(InterfaceC20711915uU.class);
                interfaceC20711915uU.setMsg("unknown");
                interfaceC20712515ua2.setData(interfaceC20711915uU);
            }
        });
        if (jSONObjectLIZJ != null) {
            Map<String, Object> mapLJ = C02A7.LJ(jSONObjectLIZJ);
            String strOptString2 = jSONObjectLIZJ.optString("product_id");
            if (!C028N.LIZ(strOptString2) || strOptString2 == null) {
                strOptString2 = LIZ(params);
            }
            Intrinsics.checkNotNullExpressionValue(strOptString2, "sessionInfo.optString(\"p…  ?: getProductId(params)");
            mapLJ.put("product_id", strOptString2);
            linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLJ.size()));
            for (Map.Entry entry : ((LinkedHashMap) mapLJ).entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (!(value instanceof String)) {
                    value = C02A7.LIZIZ(value);
                }
                linkedHashMap.put(key, value);
            }
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        String strLIZ = LIZ(params);
        Map<String, Object> extraData = params.getExtraData();
        if (extraData == null) {
            extraData = MapsKt__MapsKt.emptyMap();
        }
        HostServiceUtilsKt.LJJJJLL().LJJIZ(ownerActivity, c20687415qX, linkedHashMap, strLIZ, traceSessionId, null, new JSONObject(MapsKt__MapsKt.plus(extraData, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("share_type", 2)))));
    }
}
