package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.setting.model.WebShareMode;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.trade.goods.entity.ImExtraParams;
import com.ss.android.ugc.aweme.trade.goods.entity.QrCodeShareInfo;
import com.ss.android.ugc.aweme.trade.goods.share.PoiGoodsShareHandle;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonProvider;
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
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15uV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20712015uV extends AbstractC20711715uS {
    public final String LIZ(InterfaceC20712315uY interfaceC20712315uY) {
        Object obj = interfaceC20712315uY.getImExtra().get("groupbuy_track_params");
        if (obj == null) {
            obj = "{}";
        }
        return FormatExtensionKtKt.toJSONObject(obj).optString("product_id");
    }

    public final void LIZJ(InterfaceC20712515ua interfaceC20712515ua) {
        interfaceC20712515ua.setCode(0);
        interfaceC20712515ua.setButton("");
        InterfaceC20711915uU interfaceC20711915uU = (InterfaceC20711915uU) XBridgeKTXKt.createXModel(InterfaceC20711915uU.class);
        interfaceC20711915uU.setMsg("cancel");
        interfaceC20712515ua.setData(interfaceC20711915uU);
    }

    public final Object LIZIZ(Class cls, Map map) {
        Object objCreateFailure;
        try {
            objCreateFailure = GsonProvider.CC.get().getGson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)), cls);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.xb.xpo9", "gvasaf1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            return null;
        }
        return objCreateFailure;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) throws JSONException {
        String strOptString;
        LinkedHashMap linkedHashMap;
        InterfaceC20712315uY params = (InterfaceC20712315uY) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (C1491220ond.LIZ()) {
            new C20712115uW().handle(bridgeContext, params, callback);
            return;
        }
        bridgeContext.getOwnerActivity();
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity == null) {
            return;
        }
        String traceSessionId = params.getTraceSessionId();
        JSONObject jSONObjectLJ = C167H.LJ(traceSessionId);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(params.getCommandShareParams()));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        ImExtraParams imExtraParams = (ImExtraParams) LIZIZ(ImExtraParams.class, params.getImExtra());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String strLIZ = LIZ(params);
        if (jSONObjectLJ != null) {
            strOptString = jSONObjectLJ.optString("enterprise_tab_extra");
        } else {
            strOptString = null;
        }
        if (C041T.LIZ(strLIZ)) {
            linkedHashMap2.put("activity_id", strLIZ);
        }
        if (strOptString != null && strOptString.length() != 0) {
            linkedHashMap2.put("enterprise_tab_extra", strOptString);
        }
        List<String> list = C028L.LIZ;
        C20687115qU c20687115qU = new C20687115qU(params.getImage(), C028L.LIZ(params.getInnerUrl(), linkedHashMap2, null, 12), CollectionsKt__CollectionsJVMKt.listOf("qzone"), CollectionsKt__CollectionsJVMKt.listOf("copylink"), params.getTitle(), C028L.LIZ(params.getUrl(), linkedHashMap2, null, 12), "share_native", params.getDesc(), CollectionsKt__CollectionsKt.listOf((Object[]) new WebShareMode[]{new WebShareMode("chat_merge", "", 1, null), new WebShareMode("weixin_moments", "", 5, null), new WebShareMode("weixin", "", 5, null), new WebShareMode("qq", "", 5, null), new WebShareMode("weibo", "", 5, null)}));
        QrCodeShareInfo qrCodeShareInfo = (QrCodeShareInfo) LIZIZ(QrCodeShareInfo.class, params.getQrcodeShareInfo());
        String aweType = params.getAweType();
        if (aweType == null) {
            aweType = "2604";
        }
        C20687315qW c20687315qW = new C20687315qW(c20687115qU, qrCodeShareInfo, aweType, params.getReportUrl(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, imExtraParams, new InterfaceC1093650eSO() { // from class: X.15uX
            public final InterfaceC20712515ua LIZ;

            {
                InterfaceC20712515ua interfaceC20712515ua = (InterfaceC20712515ua) XBridgeKTXKt.createXModel(InterfaceC20712515ua.class);
                interfaceC20712515ua.setCode(-1);
                interfaceC20712515ua.setButton("");
                this.LIZ = interfaceC20712515ua;
            }

            @Override // X.InterfaceC1093650eSO
            public final void LIZ(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                this.LIZIZ.LIZJ(this.LIZ);
            }

            @Override // X.InterfaceC1093650eSO
            public final void LIZIZ(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                this.LIZIZ.getClass();
                if (Intrinsics.areEqual((Object) this.LIZ.getCode(), (Object) (-1))) {
                    this.LIZIZ.LIZJ(this.LIZ);
                }
                callback.onRawSuccess(this.LIZ);
            }

            @Override // X.InterfaceC1093650eSO
            public final void LIZLLL(SheetAction action, SharePackage sharePackage, Context context) {
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                if (TextUtils.equals(action.key(), "copy")) {
                    C20712015uV c20712015uV = this.LIZIZ;
                    InterfaceC20712515ua interfaceC20712515ua = this.LIZ;
                    c20712015uV.getClass();
                    interfaceC20712515ua.setCode(1);
                    interfaceC20712515ua.setButton("copy");
                }
            }

            @Override // X.InterfaceC1093660eSP
            public final void LIZJ(InterfaceC1094210eTI channel, boolean z, SharePackage sharePackage, Context context) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                Intrinsics.checkNotNullParameter(context, "context");
                String str = "";
                if (z) {
                    C20712015uV c20712015uV = this.LIZIZ;
                    InterfaceC20712515ua interfaceC20712515ua = this.LIZ;
                    String strKey = channel.key();
                    c20712015uV.getClass();
                    interfaceC20712515ua.setCode(1);
                    if (strKey != null) {
                        str = strKey;
                    }
                    interfaceC20712515ua.setButton(str);
                    return;
                }
                C20712015uV c20712015uV2 = this.LIZIZ;
                InterfaceC20712515ua interfaceC20712515ua2 = this.LIZ;
                String strKey2 = channel.key();
                c20712015uV2.getClass();
                interfaceC20712515ua2.setCode(0);
                if (strKey2 != null) {
                    str = strKey2;
                }
                interfaceC20712515ua2.setButton(str);
                InterfaceC20711915uU interfaceC20711915uU = (InterfaceC20711915uU) XBridgeKTXKt.createXModel(InterfaceC20711915uU.class);
                interfaceC20711915uU.setMsg("unknown");
                interfaceC20712515ua2.setData(interfaceC20711915uU);
            }
        });
        if (jSONObjectLJ != null) {
            Map<String, Object> mapLIZ = C396601Zh.LIZ(jSONObjectLJ);
            String strOptString2 = jSONObjectLJ.optString("product_id");
            if (!C041T.LIZ(strOptString2) || strOptString2 == null) {
                strOptString2 = LIZ(params);
            }
            mapLIZ.put("product_id", strOptString2);
            linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZ.size()));
            for (Map.Entry entry : ((LinkedHashMap) mapLIZ).entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (!(value instanceof String)) {
                    value = FormatExtensionKtKt.toJSONString(value);
                }
                linkedHashMap.put(key, value);
            }
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        String strLIZ2 = LIZ(params);
        Map<String, Object> extraData = params.getExtraData();
        if (extraData == null) {
            extraData = MapsKt__MapsKt.emptyMap();
        }
        PoiGoodsShareHandle.LIZ(ownerActivity, c20687315qW, linkedHashMap, strLIZ2, traceSessionId, null, new JSONObject(MapsKt__MapsKt.plus(extraData, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("share_type", 2)))));
    }
}
