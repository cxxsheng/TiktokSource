package X;

import Y.AFunctionS475S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS204S0200000_43;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.recharge.panel.RechargeBizScene;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdkapi.depend.model.IQueryPrePayCashierData;
import com.bytedance.android.livesdkapi.depend.model.OneStepRequestBody;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.Single;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONObject;

/* renamed from: X.17iI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21145917iI implements C07VH, InterfaceC21145517iE {
    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        List<InterfaceC21144417i3> list = C21144017hz.LIZ;
        C21144017hz.LIZ(new InterfaceC21144417i3() { // from class: X.17iJ
            @Override // X.InterfaceC21144417i3
            public final void LIZ(C21144217i1 requestParams) {
                int i;
                Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                if (C1427630n94.LIZ()) {
                    i = 212;
                } else {
                    i = 1;
                }
                ((HashMap) requestParams.LIZLLL).put("type", String.valueOf(i));
            }
        });
    }

    @Override // X.InterfaceC21145517iE
    public final Single<InterfaceC1649800svP> LJJJJZ(C21144217i1 requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Single<InterfaceC1649800svP> map = C21144017hz.LIZLLL(requestParams).map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(21), 5));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Deprecated(message = "Use DealRepository instead")
    public final Single<InterfaceC21156717k2> LJJLIIIJLLLLLLLZ(C21144217i1 requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Single<InterfaceC21156717k2> map = C21144017hz.LIZLLL(requestParams).map(new AFunctionS475S0100000_43((Object) new AObjectS204S0200000_43(requestParams, this, 8), 6)).map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(22), 8));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static Single LJJLIIJ(final RechargeBizScene bizScene, final String chargeScene, final String couponInfo, final List priceList, final Map map, final Map map2) {
        Intrinsics.checkNotNullParameter(priceList, "priceList");
        Intrinsics.checkNotNullParameter(chargeScene, "chargeScene");
        Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
        Intrinsics.checkNotNullParameter(bizScene, "bizScene");
        Single singleDefer = Single.defer(new Callable() { // from class: X.17iN
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                C17G4 roomContext;
                InterfaceC1162204Zt<IRoom> room;
                IRoom value;
                String anchorId;
                String str = chargeScene;
                RechargeBizScene rechargeBizScene = bizScene;
                List list = priceList;
                String str2 = couponInfo;
                Map map3 = map;
                Map map4 = map2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String bioType = C21160317kc.LIZIZ(C21163017l3.LIZIZ()).getBioType();
                String str3 = "";
                if (bioType == null) {
                    bioType = "";
                }
                linkedHashMap.put("bio_type", bioType);
                JSONObject jSONObjectLJIILIIL = C21160317kc.LJI(C21163017l3.LIZIZ()).LJIILIIL();
                if (jSONObjectLJIILIIL == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIILIIL)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                linkedHashMap.put("caijing_pay_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                String strLJJJJZI = C21160317kc.LIZIZ(C21163017l3.LIZIZ()).LJJJJZI();
                if (strLJJJJZI == null) {
                    strLJJJJZI = "";
                }
                linkedHashMap.put("cj_sdk_version", strLJJJJZI);
                InterfaceC15980067j.LJJLIL.getClass();
                InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
                if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null && (anchorId = value.getAnchorId()) != null) {
                    str3 = anchorId;
                }
                linkedHashMap.put("anchor_id", str3);
                linkedHashMap.put("charge_scene", str);
                linkedHashMap.put("room_type", String.valueOf(C21046517Ho.LIZIZ()));
                linkedHashMap.put("pay_scene", C21046517Ho.LIZ().toString());
                if (((Boolean) C21146817iR.LJIIJ.getValue(null, C21146817iR.LIZ[9])).booleanValue()) {
                    linkedHashMap.put("cashier_show_scene", "style_8");
                }
                linkedHashMap.put("biz_scene", String.valueOf(rechargeBizScene.getScene()));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C784530UjI.LIZJ(linkedHashMap));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                OneStepRequestBody oneStepRequestBody = new OneStepRequestBody(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, list, str2, map3, map4);
                C17HY c17hy = C17HY.LIZ;
                C1643170ski c1643170ski = new C1643170ski();
                c17hy.getClass();
                C1643170ski.LIZJ(c1643170ski, oneStepRequestBody);
                new C1635670sYc(c1643170ski.LIZIZ).LIZ("source", "0");
                return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/wallet_api/query_pre_pay_cashier_info/", TypesJVMKt.getJavaType(Reflection.typeOf(IQueryPrePayCashierData.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI).map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(23), 9)).singleOrError();
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDefer, "defer(...)");
        return singleDefer;
    }
}
