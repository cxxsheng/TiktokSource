package Y;

import X.C1486800ogV;
import X.C1621630sBy;
import X.C1635670sYc;
import X.C1643180skj;
import X.C17HY;
import X.C17NM;
import X.C17NN;
import X.C17OY;
import X.C17RQ;
import X.C17RU;
import X.C17W6;
import X.C17ZX;
import X.C19913212ox;
import X.C20912616ll;
import X.C20940816qJ;
import X.C20993716yq;
import X.C21068417Pz;
import X.C21164617lJ;
import X.C21198317qk;
import X.C21223317um;
import X.C466901l2;
import X.C658270Pl8;
import X.InterfaceC20871816fB;
import X.InterfaceC20901816k1;
import X.InterfaceC20923716nY;
import X.InterfaceC20989816yD;
import X.InterfaceC406280Fpf;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleDataContext;
import com.bytedance.android.live.revlink.impl.multianchor.dynamic.FormatType;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkFeedbackDialog;
import com.bytedance.android.live.revlink.link.infra.rtcbiz.RTCAdvanceManagerService;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.android.livesdkapi.depend.model.IChargeDeal;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class AObjectS67S1200000_43 implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    public static final Object invoke$1(AObjectS67S1200000_43 aObjectS67S1200000_43, Object obj) {
        return PkFeedbackDialog.submit$lambda$32((PkFeedbackDialog) aObjectS67S1200000_43.l1, (Ref.BooleanRef) aObjectS67S1200000_43.l2, aObjectS67S1200000_43.s0, (ExtraResponse) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$4(AObjectS67S1200000_43 aObjectS67S1200000_43, Object obj) {
        C17W6 c17w6 = (C17W6) aObjectS67S1200000_43.l1;
        c17w6.a.EI(aObjectS67S1200000_43.s0, obj, (Type) aObjectS67S1200000_43.l2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS67S1200000_43 aObjectS67S1200000_43, Object obj) {
        IAnchorLinkUserList iAnchorLinkUserList;
        long battleId;
        IAnchorLinkUserList iAnchorLinkUserList2;
        IBattleStatsMeta battleStatsMeta;
        C20912616ll c20912616llD;
        PkDoubleAudienceDataContext pkDoubleAudienceDataContext = (PkDoubleAudienceDataContext) aObjectS67S1200000_43.l1;
        String str = aObjectS67S1200000_43.s0;
        Function1 function1 = (Function1) aObjectS67S1200000_43.l2;
        ExtraResponse<IAnchorLinkUserList, Extra> extraResponse = (ExtraResponse) obj;
        InterfaceC20901816k1 interfaceC20901816k1 = pkDoubleAudienceDataContext.f;
        if (interfaceC20901816k1 != null && (c20912616llD = interfaceC20901816k1.D()) != null) {
            c20912616llD.LJIILJJIL(1, pkDoubleAudienceDataContext.b, extraResponse, str, "pkSeiCheck", null);
        }
        if (function1 != null) {
            if (extraResponse != null && (iAnchorLinkUserList2 = extraResponse.LIZJ) != null && (battleStatsMeta = iAnchorLinkUserList2.getBattleStatsMeta()) != null) {
                battleId = battleStatsMeta.getBattleId();
            } else {
                battleId = 0;
            }
            function1.invoke(Long.valueOf(battleId));
        }
        if (extraResponse != null && (iAnchorLinkUserList = extraResponse.LIZJ) != null && iAnchorLinkUserList.getBattleStatsMeta() != null) {
            PkDoubleDataContext pkDoubleDataContext = pkDoubleAudienceDataContext.i;
            pkDoubleDataContext.U = 1;
            pkDoubleDataContext.l.dS(extraResponse.LIZJ, false);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS67S1200000_43 aObjectS67S1200000_43, Object obj) throws JSONException {
        String tag = aObjectS67S1200000_43.s0;
        FormatType formatType = (FormatType) aObjectS67S1200000_43.l1;
        MediatorLiveData mediatorLiveData = (MediatorLiveData) aObjectS67S1200000_43.l2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", tag);
        if (formatType == FormatType.NEW) {
            if (obj != null) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(tag, obj);
                obj = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            } else {
                obj = null;
            }
        } else if (!(obj instanceof String) && !(obj instanceof JSONObject)) {
            obj = GsonProtectorUtils.toJson(Json.getGson(), obj);
            Intrinsics.checkNotNullExpressionValue(obj, "gson.toJson(obj)");
        }
        jSONObject.put("data", obj);
        mediatorLiveData.setValue(new Pair(tag, jSONObject));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$0(AObjectS67S1200000_43 aObjectS67S1200000_43, Object obj) {
        Ref.LongRef longRef = (Ref.LongRef) aObjectS67S1200000_43.l1;
        C17OY c17oy = (C17OY) aObjectS67S1200000_43.l2;
        String str = aObjectS67S1200000_43.s0;
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C19913212ox c19913212ox = (C19913212ox) it.LIZJ;
        if (c19913212ox.LIZ == 0) {
            Long money = c19913212ox.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(money, "money");
            long jLongValue = money.longValue();
            longRef.element = jLongValue;
            c17oy.getClass();
            C17HY c17hy = C17HY.LIZ;
            C1643180skj c1643180skj = new C1643180skj();
            c17hy.getClass();
            C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
            Integer num = 15;
            c1635670sYc.LIZ("entrance", num.toString());
            c1635670sYc.LIZ("need_recharge_price", Long.valueOf(jLongValue).toString());
            c1635670sYc.LIZ("fetch_diamond_list_from", "");
            c1635670sYc.LIZ("marketing_rank_ctx", "");
            c1635670sYc.LIZ(MiPushMessage.KEY_EXTRA, "");
            C21068417Pz.LIZ(c1643180skj, false);
            return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/diamond/?type=1", TypesJVMKt.getJavaType(Reflection.typeOf(List.class, KTypeProjection.Companion.invariant(Reflection.typeOf(IChargeDeal.class)))), C21164617lJ.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
        }
        C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f11a9ad), 0);
        ALogger.e("ShowPayCancelChargePanelEvent", str);
        return Observable.error(new Exception(C1621630sBy.LJJIII(R.string.__res_0x7f11a9ad)));
    }

    public static final Object invoke$3(AObjectS67S1200000_43 aObjectS67S1200000_43, Object obj) throws JSONException {
        C20993716yq liveCore;
        InterfaceC20989816yD interfaceC20989816yD;
        JSONObject jSONObject = (JSONObject) aObjectS67S1200000_43.l1;
        RTCAdvanceManagerService rTCAdvanceManagerService = (RTCAdvanceManagerService) aObjectS67S1200000_43.l2;
        String str = aObjectS67S1200000_43.s0;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("pk_rts_key", jSONObject);
        InterfaceC20923716nY interfaceC20923716nY = rTCAdvanceManagerService.b;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        long jLLFII = interfaceC20923716nY.LLFII(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (jLLFII > rTCAdvanceManagerService.i) {
            rTCAdvanceManagerService.i = jLLFII;
        }
        if (C20940816qJ.LIZ.LIZIZ() && (liveCore = rTCAdvanceManagerService.b.getLiveCore()) != null) {
            Object obj2 = liveCore.LIZ;
            if (obj2 instanceof InterfaceC406280Fpf) {
                if (!(obj2 instanceof InterfaceC20989816yD)) {
                    obj2 = null;
                }
                interfaceC20989816yD = (InterfaceC20989816yD) obj2;
            } else {
                Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(InterfaceC20989816yD.class), liveCore.LIZIZ);
                if (!(objLJ instanceof InterfaceC20989816yD)) {
                    objLJ = null;
                }
                interfaceC20989816yD = (InterfaceC20989816yD) objLJ;
            }
            if (interfaceC20989816yD != null) {
                interfaceC20989816yD.addSeiField("pk_rtc_sei_key", jSONObject, 1, false, false);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendUserMessageOutsideRoom ");
        sb.append(jSONObject);
        C21223317um.LIZJ(4, "RTCAdvanceManagerService", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v4 */
    public static final Object invoke$6(AObjectS67S1200000_43 aObjectS67S1200000_43, Object obj) {
        Map linkedHashMap;
        C17NM c17nm = (C17NM) aObjectS67S1200000_43.l1;
        C17ZX c17zx = (C17ZX) aObjectS67S1200000_43.l2;
        String str = aObjectS67S1200000_43.s0;
        C17RU sharer = (C17RU) obj;
        Intrinsics.checkNotNullParameter(sharer, "sharer");
        C17NN c17nn = c17nm.LIZJ;
        if (c17nn != null) {
            c17nn.LIZJ(sharer);
        }
        c17zx.getClass();
        Pair[] pairArr = new Pair[4];
        int i = 0;
        pairArr[0] = TuplesKt.to("id", str);
        int i2 = 1;
        pairArr[1] = TuplesKt.to("url", c17nm.LIZ.toString());
        Map<String, Object> map = c17nm.LIZIZ;
        if (map == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        String queryParameter = c17nm.LIZ.getQueryParameter("initialProps");
        int i3 = 2;
        Object obj2 = null;
        if (queryParameter != null) {
            Gson gson = new Gson();
            JsonObject jsonObject = new JsonObject();
            JsonArray jsonArray = (JsonArray) GsonProtectorUtils.fromJson(gson, queryParameter, JsonArray.class);
            Intrinsics.checkNotNull(jsonArray);
            Iterator<JsonElement> it = jsonArray.iterator();
            while (it.hasNext()) {
                String asString = it.next().getAsString();
                Intrinsics.checkNotNull(asString);
                if (StringsKt__StringsJVMKt.startsWith$default(asString, "setting:", i, i3, obj2)) {
                    JsonObject jsonObject2 = new JsonObject();
                    String strSubstring = asString.substring(8);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    char[] cArr = new char[i2];
                    cArr[i] = ':';
                    Iterator it2 = ((ArrayList) C466901l2.LIZIZ(StringsKt__StringsKt.split$default((CharSequence) strSubstring, cArr, (boolean) i, i, 6, (Object) null))).iterator();
                    while (it2.hasNext()) {
                        Pair pair = (Pair) it2.next();
                        jsonObject2.add((String) pair.getFirst(), (JsonElement) pair.getSecond());
                    }
                    jsonObject.add("setting", jsonObject2);
                    obj2 = null;
                } else {
                    obj2 = null;
                    if (StringsKt__StringsJVMKt.startsWith$default(asString, "storage:", i, 2, null)) {
                        JsonObject jsonObject3 = new JsonObject();
                        String strSubstring2 = asString.substring(8);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        char[] cArr2 = new char[1];
                        cArr2[i] = ':';
                        for (String str2 : StringsKt__StringsKt.split$default((CharSequence) strSubstring2, cArr2, (boolean) i, i, 6, (Object) null)) {
                            jsonObject3.add(str2, GsonProtectorUtils.toJsonTree(gson, ((C17RQ) c17zx.f.getValue()).ig(str2, Object.class)));
                        }
                        jsonObject.add("storage", jsonObject3);
                    }
                }
                i = 0;
                i2 = 1;
                i3 = 2;
            }
            linkedHashMap.put("initialProps", jsonObject);
        }
        pairArr[i3] = TuplesKt.to("initData", linkedHashMap);
        pairArr[3] = TuplesKt.to("startTime", Double.valueOf(c17nm.LJ));
        sharer.LIZ("share-view-load", MapsKt__MapsKt.mapOf(pairArr));
        return sharer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x01cd, code lost:
    
        if (r7 == null) goto L108;
     */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$2(Y.AObjectS67S1200000_43 r31, java.lang.Object r32) {
        /*
            Method dump skipped, instructions count: 823
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS67S1200000_43.invoke$2(Y.AObjectS67S1200000_43, java.lang.Object):java.lang.Object");
    }

    public AObjectS67S1200000_43(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}
