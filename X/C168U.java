package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.poi.anchor.IEvent;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import org.json.JSONObject;

/* renamed from: X.168U, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C168U extends IEvent {
    public abstract void LIZLLL();

    public abstract void LJ(JSONObject jSONObject);

    public abstract void LJFF();

    public static void LIZJ(C168X c168x, C207711169q c207711169q) {
        JSONObject jSONObjectLIZLLL;
        PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = c207711169q.l;
        if (poiTradeGoodsLifeComment != null) {
            c168x.put("mp_id", poiTradeGoodsLifeComment.getMicroAppId());
            c168x.put("product_id", poiTradeGoodsLifeComment.getSpuId());
            c168x.put("spu_id", poiTradeGoodsLifeComment.getSpuId());
        }
        JSONObject jSONObject = c207711169q.c;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        c168x.put("life_extra_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        c168x.put("impr_id", c207711169q.b);
        InterfaceC878110YQc interfaceC878110YQcLLZZJLIL = C1IUN.LIZJ.LLZZJLIL();
        if (interfaceC878110YQcLLZZJLIL != null && (jSONObjectLIZLLL = interfaceC878110YQcLLZZJLIL.LIZLLL(AppMonitor.INSTANCE.getCurrentActivity(), c207711169q.d)) != null) {
            c168x.put("search_id", jSONObjectLIZLLL.optString("search_id"));
            c168x.put("search_result_id", jSONObjectLIZLLL.optString("search_result_id"));
        }
    }
}
