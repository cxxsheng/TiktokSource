package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS2S0000100_32;
import Y.AObjectS521S0100000_43;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdkapi.depend.model.IChargeDeal;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17hz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21144017hz {
    public static final List<InterfaceC21144417i3> LIZ = new ArrayList();

    static {
        LIZ(new InterfaceC21144417i3() { // from class: X.17i0
            @Override // X.InterfaceC21144417i3
            public final void LIZ(C21144217i1 requestParams) {
                Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                HashMap map = (HashMap) requestParams.LIZLLL;
                map.put("entrance", String.valueOf(requestParams.LIZIZ.getValue()));
                map.put("need_recharge_price", String.valueOf(requestParams.LIZ));
                map.put("fetch_diamond_list_from", String.valueOf(requestParams.LIZJ.getValue()));
            }
        });
        LIZ(new InterfaceC21144417i3() { // from class: X.17iM
            @Override // X.InterfaceC21144417i3
            public final void LIZ(C21144217i1 requestParams) {
                Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                HashMap map = (HashMap) requestParams.LJ;
                map.put("room_type", String.valueOf(C21046517Ho.LIZIZ()));
                String string = C21046517Ho.LIZ().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                map.put("pay_scene", string);
                String strLJJJJZI = C21160317kc.LIZIZ(C21163017l3.LIZIZ()).LJJJJZI();
                String str = "";
                if (strLJJJJZI == null) {
                    strLJJJJZI = "";
                }
                map.put("cj_sdk_version", strLJJJJZI);
                String bioType = C21160317kc.LIZIZ(C21163017l3.LIZIZ()).getBioType();
                if (bioType != null) {
                    str = bioType;
                }
                map.put("bio_type", str);
                if (((Boolean) C21146817iR.LJIIJ.getValue(null, C21146817iR.LIZ[9])).booleanValue()) {
                    map.put("cashier_show_scene", "style_8");
                }
            }
        });
        LIZ(new InterfaceC21144417i3() { // from class: X.17i2
            @Override // X.InterfaceC21144417i3
            public final void LIZ(C21144217i1 requestParams) {
                Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                Map<String, String> map = requestParams.LIZLLL;
                if (C1641000shD.LIZIZ()) {
                    ((HashMap) map).put("use_ug_deduction", String.valueOf(C17Q7.LIZ()));
                }
            }
        });
    }

    public static void LIZ(InterfaceC21144417i3 processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        LIZ.add(processor);
    }

    public static String LIZIZ(C21144217i1 c21144217i1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lackingMoney = ");
        sb.append(c21144217i1.LIZ);
        sb.append(", entrance = ");
        sb.append(c21144217i1.LIZIZ);
        sb.append(", fetchFrom = ");
        sb.append(c21144217i1.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public static Single LIZLLL(C21144217i1 requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestDealSetRawData, ");
        sb.append(LIZIZ(requestParams));
        C21223317um.LIZ("Recharge/DealSetApiDataSource", StringBuilderCache.release(sb));
        return LJ(new AObjectS521S0100000_43(requestParams, 1));
    }

    public static Single LJ(Function0 function0) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single single = (Single) function0.invoke();
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        Single singleDoOnError = single.observeOn(schedulerMainThread).doOnSuccess(new AConsumerS130S0100000_43((Object) new AObjectS2S0000100_32(jCurrentTimeMillis, 0), 39)).doOnError(new AConsumerS130S0100000_43((Object) new AObjectS2S0000100_32(jCurrentTimeMillis, 1), 40));
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "doOnError(...)");
        return singleDoOnError;
    }

    public static Single LIZJ(Map map, Map map2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : ((HashMap) map2).entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        for (Map.Entry entry2 : ((HashMap) map).entrySet()) {
            c1643180skj.LIZIZ((String) entry2.getKey(), (String) entry2.getValue());
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        c1643180skj.LIZIZ(MiPushMessage.KEY_EXTRA, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        C21068417Pz.LIZ(c1643180skj, false);
        c1643180skj.LIZ(new AbstractC21067417Pp() { // from class: X.17Pm
            @Override // X.AbstractC21067417Pp
            public final C21067617Pr LJIILIIL(String path, C21067617Pr originalRequest) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(path, "path");
                Intrinsics.checkNotNullParameter(originalRequest, "originalRequest");
                if (!C21067517Pq.LIZ()) {
                    return originalRequest;
                }
                Map<String, String> map3 = originalRequest.LIZJ;
                try {
                    Intrinsics.checkNotNullParameter(map3, "<this>");
                    objCreateFailure = new JSONObject(map3);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.rec5.pla.che.DiamondListApiCallChecker", "interceptRequest", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                JSONObject jSONObject2 = new JSONObject();
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = jSONObject2;
                }
                C1642870skE.LIZ("ttlive_recharge_api_check_diamond_list_request", (JSONObject) objCreateFailure, new JSONObject());
                return originalRequest;
            }

            @Override // X.AbstractC21067417Pp
            public final void LJIILL(String path, C21067617Pr request, C12M6 response) throws JSONException {
                Intrinsics.checkNotNullParameter(path, "path");
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                if (!C21067517Pq.LIZ()) {
                    return;
                }
                DATA data = response.LIZJ;
                EXTRA extra = response.LIZLLL;
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                C946760adT.LIZIZ(jSONObject3, "data", data);
                C946760adT.LIZIZ(jSONObject3, MiPushMessage.KEY_EXTRA, extra);
                if (!(data instanceof List) || ((List) data).size() <= 0) {
                    C946760adT.LIZIZ(jSONObject2, "data_error", 0);
                }
                if (!(extra instanceof C21164617lJ)) {
                    C946760adT.LIZIZ(jSONObject2, "extra_error", 0);
                }
                Intrinsics.checkNotNull(extra, "null cannot be cast to non-null type com.bytedance.android.live.recharge.model.diamond.DealSetExtra");
                if (((C21164617lJ) extra).f.isEmpty()) {
                    C946760adT.LIZIZ(jSONObject2, "customized_diamonds_size", 0);
                }
                C1642870skE.LIZ("ttlive_recharge_api_check_diamond_list_response", jSONObject2, jSONObject3);
            }
        });
        Single singleSingleOrError = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/diamond/", TypesJVMKt.getJavaType(Reflection.typeOf(List.class, KTypeProjection.Companion.invariant(Reflection.typeOf(IChargeDeal.class)))), C21164617lJ.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).singleOrError();
        Intrinsics.checkNotNullExpressionValue(singleSingleOrError, "singleOrError(...)");
        return singleSingleOrError;
    }
}
