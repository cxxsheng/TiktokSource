package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.poi.anchor.IEvent;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.168T, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C168T extends IEvent {
    public abstract void LIZJ(InterfaceC207680168l interfaceC207680168l);

    public abstract void LJ();

    public abstract void LJFF(JSONObject jSONObject);

    public abstract void LJI();

    public static void LIZLLL(C168X c168x, C207710169p c207710169p) throws JSONException {
        JSONObject jSONObjectLIZLLL;
        PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = c207710169p.l;
        if (poiTradeGoodsLifeComment != null) {
            c168x.put("mp_id", poiTradeGoodsLifeComment.getMicroAppId());
            c168x.put("product_id", poiTradeGoodsLifeComment.getSpuId());
            c168x.put("spu_id", poiTradeGoodsLifeComment.getSpuId());
        }
        JSONObject jSONObject = c207710169p.c;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        c168x.put("life_extra_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        c168x.put("impr_id", c207710169p.b);
        InterfaceC878110YQc interfaceC878110YQcLLZZJLIL = C1IUN.LIZJ.LLZZJLIL();
        if (interfaceC878110YQcLLZZJLIL != null && (jSONObjectLIZLLL = interfaceC878110YQcLLZZJLIL.LIZLLL(AppMonitor.INSTANCE.getCurrentActivity(), c207710169p.d)) != null) {
            c168x.put("search_id", jSONObjectLIZLLL.optString("search_id"));
            c168x.put("search_result_id", jSONObjectLIZLLL.optString("search_result_id"));
        }
    }
}
