package X;

import com.bytedance.android.ec.model.promotion.ECUIAskExplainInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* renamed from: X.0OKm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC621850OKm implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ECUIPromotion a;
    public final /* synthetic */ C0OV6 b;
    public final /* synthetic */ Map<String, String> c;
    public final /* synthetic */ Map<String, Map<String, String>> d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC621850OKm(ECUIPromotion eCUIPromotion, C0OV6 c0ov6, Map<String, String> map, Map<String, ? extends Map<String, String>> map2, String str, String str2) {
        this.a = eCUIPromotion;
        this.b = c0ov6;
        this.c = map;
        this.d = map2;
        this.e = str;
        this.f = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final ECUIPromotion eCUIPromotion = this.a;
        final C0OV6 c0ov6 = this.b;
        AbstractC621950OKw abstractC621950OKw = new AbstractC621950OKw(eCUIPromotion, c0ov6) { // from class: X.0OKk
            {
                String str;
                super(c0ov6, "livesdk_show_product_info");
                String strLJIIJ = C622130OLo.LJIIJ(c0ov6, "room_id");
                String strLJIIJJI = C622130OLo.LJIIJJI("room_unique_key");
                LIZLLL("enter_method", C622130OLo.LJIIJ(c0ov6, "enter_method"));
                LIZLLL("anchor_id", C622130OLo.LJIIJ(c0ov6, "anchor_id"));
                LIZLLL("room_id", strLJIIJ);
                LIZLLL("action_type", C622130OLo.LJIIJ(c0ov6, "action_type"));
                LIZLLL("request_id", C622130OLo.LJIIJ(c0ov6, "request_id"));
                LIZLLL("enter_from_merge", C622130OLo.LJIIJ(c0ov6, "enter_from_merge"));
                LIZLLL("follow_status", C622130OLo.LJIIJ(c0ov6, "follow_status"));
                LIZLLL("screen_type", C622130OLo.LJIILJJIL(strLJIIJ, strLJIIJJI));
                LIZLLL("group_id", C622130OLo.LJIIJ(c0ov6, "group_id"));
                LIZLLL("ecom_group_type", C622130OLo.LJIIJ(c0ov6, "group_type"));
                LIZLLL("enter_from", "live");
                LIZLLL("EVENT_ORIGIN_FEATURE", "TEMAI");
                LIZLLL("click_method", C622130OLo.LJIIJ(c0ov6, "click_method"));
                if (eCUIPromotion != null) {
                    LJ(eCUIPromotion.getEventParams());
                    LIZLLL("product_id", eCUIPromotion.getProductId());
                    if (eCUIPromotion.isOnExplain()) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    LIZLLL("is_explaining", str);
                    LIZIZ(!eCUIPromotion.getSingleSku() ? 1 : 0, "with_sku");
                    LIZIZ(eCUIPromotion.getLocalNum(), "local_num");
                    ECUIAskExplainInfo askExplainInfo = eCUIPromotion.getAskExplainInfo();
                    LIZIZ((askExplainInfo == null || !askExplainInfo.isAsked()) ? 0 : 1, "is_explain_apply");
                }
                C622160OLr c622160OLr = this.LIZJ;
                if (c622160OLr != null && !c622160OLr.LJI("source_page").booleanValue()) {
                    String strLJFF = c622160OLr.LJFF("enter_from_merge");
                    String strLJFF2 = c622160OLr.LJFF("enter_method");
                    if (strLJFF != null && strLJFF2 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strLJFF);
                        sb.append("_temai_");
                        sb.append(strLJFF2);
                        LIZLLL("source_page", StringBuilderCache.release(sb));
                    }
                }
            }
        };
        abstractC621950OKw.LJ(this.c);
        abstractC621950OKw.LIZJ.LIZJ("is_preview", String.valueOf(this.b.LJIL()));
        abstractC621950OKw.LJIIIZ(this.d);
        abstractC621950OKw.LJIIIIZZ(this.e, this.f);
    }
}
