package X;

import android.view.View;
import android.view.Window;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.chain.event.EventState;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.biz.callback.YataRequestEventParams;
import com.bytedance.android.ec.yata.common.popup.IPopupConfig;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.android.ec.yata.store.node.RenderNode;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0E65, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E65 implements InterfaceC363500E6v {
    public final Map<String, Object> LIZ = new LinkedHashMap();
    public final IYaTaInstance LIZIZ;
    public final InterfaceC282440AvP LIZJ;

    @Override // X.C0E70
    public final void LIZ() {
    }

    @Override // X.C0E70
    @Deprecated(message = "老版的临时过渡的接口方法，SDK不再深度维护，最好不要使用")
    public final void LIZLLL(RenderNode renderNode) {
    }

    @Override // X.C0E6N
    public final void LJFF(C0E6Y c0e6y, IPopupConfig iPopupConfig, Map<String, ? extends View> map) {
    }

    @Override // X.InterfaceC363500E6v
    public final void onDestroy() {
        LJIJ("onDestroy", null);
    }

    @Override // X.InterfaceC363150E5m
    public final void LJIILIIL(C358600Dux c358600Dux) {
        LJIJ("onFetchBegin", MapsKt__MapsKt.emptyMap());
    }

    @Override // X.C0E7F
    public final void LJII(YataStoreData yataStoreData) {
        LJIJ("onProtocolDispatchEnd", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("protocol", this.LIZIZ.LJIJJ().LIZIZ())));
    }

    @Override // X.C1F1Y
    public final void LJ(C0E68 c0e68) {
        LJIJ("onTriggerStart", MapsKt__MapsKt.mapOf(TuplesKt.to("node_key", c0e68.LIZIZ.LIZJ), TuplesKt.to("trigger_type", c0e68.LIZIZ.LIZLLL), TuplesKt.to("trigger_id", c0e68.LIZ)));
    }

    @Override // X.C1F1Y
    public final void LJIIJ(C0E68 c0e68) {
        LJIJ("onTriggerIntercepted", MapsKt__MapsKt.mapOf(TuplesKt.to("node_key", c0e68.LIZIZ.LIZJ), TuplesKt.to("trigger_type", c0e68.LIZIZ.LIZLLL)));
    }

    public static DownLinkData LJIIZILJ(Object obj) {
        String protocolStr;
        if (obj != null) {
            try {
                if (obj instanceof String) {
                    protocolStr = (String) obj;
                } else {
                    protocolStr = C363130E5k.LIZ().toJson(obj);
                }
                Intrinsics.checkExpressionValueIsNotNull(protocolStr, "protocolStr");
                if (!StringsKt__StringsJVMKt.startsWith$default(protocolStr, "{", false, 2, null)) {
                    protocolStr = C444240HNj.LIZ(protocolStr);
                }
                if (new JSONObject(protocolStr).opt("yata_data") != null) {
                    return ((DownLinkDataResponse) C363130E5k.LIZ().fromJson(protocolStr, DownLinkDataResponse.class)).getYataData();
                }
                return (DownLinkData) C363130E5k.LIZ().fromJson(protocolStr, DownLinkData.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.y.com.deb.YataInstanceDebugChannel", "getDataToDownLinkData", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    @Override // X.C0E7B
    public final void LJI(C357800Dtf c357800Dtf) {
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("api", c357800Dtf.LIZIZ.LIZLLL);
        Map<String, Object> map = c357800Dtf.LIZIZ.LJFF;
        Object obj = null;
        if (map != null) {
            obj = map.get("method");
        }
        if (!(obj instanceof String) || obj == null) {
            obj = FetchV3Method.METHOD_GET;
        }
        pairArr[1] = TuplesKt.to("method", obj);
        Lazy lazy = c357800Dtf.LIZIZ.LIZIZ;
        KProperty[] kPropertyArr = YataRequestEventParams.LJIIIIZZ;
        pairArr[2] = TuplesKt.to("data_format", lazy.getValue());
        pairArr[3] = TuplesKt.to("header", c357800Dtf.LIZIZ.LJ);
        pairArr[4] = TuplesKt.to("query", c357800Dtf.LIZIZ.LJI);
        pairArr[5] = TuplesKt.to("body", c357800Dtf.LIZIZ.LJII);
        LJIJ("onRequestBegin", MapsKt__MapsKt.mapOf(pairArr));
    }

    @Override // X.InterfaceC363500E6v, X.C1F1Y
    public void onEventStart(C0E62 c0e62) {
        this.LIZ.put(c0e62.LJFF(), C0E3W.LIZIZ(1, c0e62.LJ()));
        LJIJ("onEventStart", MapsKt__MapsKt.mapOf(TuplesKt.to("node_key", c0e62.LJIJJ()), TuplesKt.to("trigger_type", c0e62.LJIJ()), TuplesKt.to("trigger_id", c0e62.LJII()), TuplesKt.to("event_type", c0e62.LJJIII()), TuplesKt.to("event_id", c0e62.LJFF())));
    }

    @Override // X.InterfaceC363500E6v, X.C1F1Y
    public void onEventFinish(C0E62 c0e62) {
        Map<String, Object> mapLIZ;
        String key;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        String str;
        Map<String, Object> map;
        EventState eventState;
        C0E66 c0e66LJIIL = c0e62.LJIIL();
        Object objRemove = this.LIZ.remove(c0e62.LJFF());
        Pair[] pairArr = new Pair[16];
        pairArr[0] = TuplesKt.to("node_key", c0e62.LJIJJ());
        pairArr[1] = TuplesKt.to("trigger_type", c0e62.LJIJ());
        pairArr[2] = TuplesKt.to("trigger_id", c0e62.LJII());
        pairArr[3] = TuplesKt.to("event_type", c0e62.LJJIII());
        pairArr[4] = TuplesKt.to("event_id", c0e62.LJFF());
        pairArr[5] = TuplesKt.to("pre_event_id", c0e62.LJI());
        C363060E5d c363060E5dLJJI = c0e62.LJJI();
        Map<String, Object> map2 = null;
        if (c363060E5dLJJI != null) {
            mapLIZ = c363060E5dLJJI.LIZ();
        } else {
            mapLIZ = null;
        }
        pairArr[6] = TuplesKt.to("fields", mapLIZ);
        pairArr[7] = TuplesKt.to("computed_fields", c0e62.LJJII());
        pairArr[8] = TuplesKt.to("trigger_params", objRemove);
        Pair[] pairArr2 = new Pair[6];
        if (c0e66LJIIL != null && (eventState = c0e66LJIIL.LIZ) != null) {
            key = eventState.getKey();
        } else {
            key = null;
        }
        pairArr2[0] = TuplesKt.to("state", key);
        if (c0e66LJIIL != null) {
            boolValueOf = Boolean.valueOf(c0e66LJIIL.LIZIZ);
        } else {
            boolValueOf = null;
        }
        pairArr2[1] = TuplesKt.to("is_break_next", boolValueOf);
        if (c0e66LJIIL != null) {
            boolValueOf2 = Boolean.valueOf(c0e66LJIIL.LIZJ);
        } else {
            boolValueOf2 = null;
        }
        pairArr2[2] = TuplesKt.to("is_ignore_error", boolValueOf2);
        if (c0e66LJIIL != null) {
            str = c0e66LJIIL.LIZLLL;
        } else {
            str = null;
        }
        pairArr2[3] = TuplesKt.to("error_msg", str);
        if (c0e66LJIIL != null) {
            map = c0e66LJIIL.LJFF;
        } else {
            map = null;
        }
        pairArr2[4] = TuplesKt.to("response", map);
        if (c0e66LJIIL != null) {
            map2 = c0e66LJIIL.LJI;
        }
        pairArr2[5] = TuplesKt.to("debug", map2);
        pairArr[9] = TuplesKt.to("event_result", MapsKt__MapsKt.mapOf(pairArr2));
        pairArr[10] = TuplesKt.to("event_control_flow", c0e62.LJIIJ("event_control_flow"));
        pairArr[11] = TuplesKt.to("uplink_event_request", c0e62.LJIIJ("uplink_event_request"));
        pairArr[12] = TuplesKt.to("uplink_event_response", c0e62.LJIIJ("uplink_event_response"));
        pairArr[13] = TuplesKt.to("request_event_request", c0e62.LJIIJ("request_event_request"));
        pairArr[14] = TuplesKt.to("request_event_response", c0e62.LJIIJ("request_event_response"));
        pairArr[15] = TuplesKt.to("tracker_event_params", c0e62.LJIIJ("tracker_event_params"));
        LJIJ("onEventFinish", MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    public final void LJIJ(String str, Map<String, ? extends Object> map) {
        InterfaceC282440AvP interfaceC282440AvP = this.LIZJ;
        if (interfaceC282440AvP != null) {
            interfaceC282440AvP.LIZ(str, map);
        }
    }

    public C0E65(YaTaInstance yaTaInstance, C282430AvO c282430AvO) {
        this.LIZIZ = yaTaInstance;
        this.LIZJ = c282430AvO;
    }

    @Override // X.C0E6N
    public final void LJIIJJI(C0E6Y c0e6y, IPopupConfig iPopupConfig) {
        LJIJ("onPopupWillShow", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("popup_code", iPopupConfig.LIZLLL())));
    }

    @Override // X.C0E7B
    public final void LJIIL(C357800Dtf c357800Dtf, C352290Dkm c352290Dkm) {
        LJIJ("onRequestEnd", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("response", c352290Dkm.LIZJ)));
    }

    @Override // X.InterfaceC363500E6v
    public final void LJIILJJIL(Window window, RecyclerView recyclerView) {
        LJIJ("onInit", MapsKt__MapsKt.mapOf(TuplesKt.to("biz_code", this.LIZIZ.getBizCode()), TuplesKt.to("body_recyclerview", recyclerView), TuplesKt.to("shot_screen_window", window)));
    }

    @Override // X.C0E7F
    public final void LJIIIZ(YataStoreData yataStoreData, Object obj) {
        String str;
        String str2;
        String str3;
        Pair[] pairArr = new Pair[4];
        C0E6A c0e6a = yataStoreData.LJII;
        String str4 = null;
        if (c0e6a != null) {
            str = c0e6a.LIZLLL;
        } else {
            str = null;
        }
        pairArr[0] = TuplesKt.to("render_type", str);
        C0E6A c0e6a2 = yataStoreData.LJII;
        if (c0e6a2 != null) {
            str2 = c0e6a2.LIZJ;
        } else {
            str2 = null;
        }
        pairArr[1] = TuplesKt.to(Scene.SCENE_SERVICE, str2);
        C0E6A c0e6a3 = yataStoreData.LJII;
        if (c0e6a3 != null) {
            str3 = c0e6a3.LIZ;
        } else {
            str3 = null;
        }
        pairArr[2] = TuplesKt.to("trigger_id", str3);
        C0E6A c0e6a4 = yataStoreData.LJII;
        if (c0e6a4 != null) {
            str4 = c0e6a4.LIZIZ;
        }
        pairArr[3] = TuplesKt.to("event_id", str4);
        LJIJ("onProtocolReloadEnd", MapsKt__MapsKt.mapOf(pairArr));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0094 A[PHI: r8
      0x0094: PHI (r8v5 java.lang.String) = (r8v4 java.lang.String), (r8v8 java.lang.String) binds: [B:33:0x0091, B:27:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ac  */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILLIIL(java.lang.String r17, java.util.Map<java.lang.String, ? extends java.lang.Object> r18) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 762
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0E65.LJIILLIIL(java.lang.String, java.util.Map):java.lang.Object");
    }

    @Override // X.C0E6N
    public final void LIZIZ(C0E6Y c0e6y, IPopupConfig iPopupConfig, Map<String, ? extends View> map) {
        LJIJ("onPopupDidShow", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("popup_code", iPopupConfig.LIZLLL())));
    }

    @Override // X.C0E6N
    public final void LIZJ(C0E6Y c0e6y, IPopupConfig iPopupConfig, Map<String, ? extends View> map) {
        LJIJ("onPopupDidDismiss", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("popup_code", iPopupConfig.LIZLLL())));
    }

    @Override // X.C0E6N
    public final void LJIIIIZZ(C0E6Y c0e6y, IPopupConfig iPopupConfig, Map<String, ? extends View> map) {
        LJIJ("onPopupWillDismiss", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("popup_code", iPopupConfig.LIZLLL())));
    }

    @Override // X.InterfaceC363150E5m
    public final void LJIILL(Strategy strategy, Object obj, C358600Dux c358600Dux, C363140E5l c363140E5l, C352370Dku c352370Dku, C353200DmF c353200DmF) {
        Map<String, Object> map;
        Pair[] pairArr = new Pair[2];
        String str = null;
        if (c363140E5l != null) {
            map = c363140E5l.LIZJ;
        } else {
            map = null;
        }
        pairArr[0] = TuplesKt.to("request_body", map);
        C357790Dte c357790Dte = c352370Dku.LIZ;
        if (c357790Dte != null) {
            str = c357790Dte.LIZJ;
        }
        pairArr[1] = TuplesKt.to("response_string", str);
        LJIJ("onFetchEnd", MapsKt__MapsKt.mapOf(pairArr));
    }
}
