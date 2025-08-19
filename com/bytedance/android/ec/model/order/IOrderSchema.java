package com.bytedance.android.ec.model.order;

import X.C350400Dhj;
import X.InterfaceC349760Dgh;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface IOrderSchema extends IBuyNowQuery, InterfaceC349760Dgh {
    JSONObject LIZ();

    boolean LIZIZ();

    void LIZJ(JSONObject jSONObject);

    void LIZLLL();

    void LJ();

    @Deprecated(message = "pass_through下线")
    void LJFF(int i, String str, String str2);

    @Deprecated(message = "pass_through下线")
    void LJI(String str, List list);

    @Deprecated(message = "pass_through下线")
    String LJII();

    void LJIIIIZZ(C350400Dhj c350400Dhj);

    JSONObject LJIIIZ();

    JSONObject LJIIJ();

    JSONObject adInfoInMega();

    boolean containsQueryName(String str);

    IEntranceInfo entranceInfoInMega();

    IEntranceInfo entranceInfoInUrl();

    /* synthetic */ String formatToUrl();

    EntranceInfoScene getEntranceInfoSceneOnly();

    String getHost();

    String getMegaObjectInStringWithFilter(Set<String> set);

    String getOriginSchemaUrl();

    UltimateBuySingleSkuParams getUltimateBuySingleSkuParams();

    Object getValueInMegaObject(String str);

    boolean hasMegaObject();

    boolean isH5BuyNow();

    boolean isNativeBuyNow();

    boolean isYataBuyNow();

    void markInBuyNowSide();

    void putValueInMegaObject(String str, Object obj);

    /* synthetic */ void removeParam(String str);

    @Override // com.bytedance.android.ec.model.order.IBuyNowQuery
    /* synthetic */ void replaceOrAppendParam(String str, String str2);

    void reportEntranceInfoDiff(Function0<Unit> function0);

    void setUltimateBuySingleSkuParams(UltimateBuySingleSkuParams ultimateBuySingleSkuParams);

    void updateMegaObject(JSONObject jSONObject);
}
