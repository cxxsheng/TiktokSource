package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.api.IPitayaCommodityCard;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YoY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C889710YoY extends AbstractC892640YtH implements IPitayaCommodityCard {
    public SearchAggregateCommodity c;

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "EcomPitayaAbility";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.api.IPitayaCommodityCard
    public final void showSimilarProductEntrance(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("pitaya_trace_id");
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("pitaya_message", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                jSONObject2.put("pitaya_trace_id", strOptString);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.dy.abi.eco1.eco43", "ssim2pro5ent", "java/lang/Exception", ProfileManager.VERSION);
            }
            InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
            if (interfaceC889820YojLJIIJ != null) {
                interfaceC889820YojLJIIJ.sendEvent("ecom_search_event_goods_detail_return_pitaya", jSONObject);
            }
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJ(C893960YvP cardData) {
        DynamicDocument dynamicDocument;
        C893390YuU c893390YuU;
        Fragment fragment;
        Object objLIZJ;
        RecyclerView.ViewHolder viewHolder;
        C901840ZJj c901840ZJjLIZ;
        Object objLIZJ2;
        RecyclerView.ViewHolder viewHolder2;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.b = cardData;
        this.c = C889660YoT.LIZLLL(cardData);
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        View view = null;
        if (dynamicCardContextLJIIJJI != null && (dynamicDocument = dynamicCardContextLJIIJJI.c) != null && (c893390YuU = dynamicDocument.c) != null && (fragment = c893390YuU.LJIIIZ) != null && C888150Ym2.LIZIZ(fragment)) {
            InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
            if (interfaceC889820YojLJIIJ != null) {
                objLIZJ = interfaceC889820YojLJIIJ.LIZJ();
            } else {
                objLIZJ = null;
            }
            if ((objLIZJ instanceof AbsSearchViewHolder) && (viewHolder = (RecyclerView.ViewHolder) objLIZJ) != null && viewHolder.itemView != null && (c901840ZJjLIZ = C0YT3.LIZ(fragment, Boolean.FALSE)) != null) {
                SearchAggregateCommodity searchAggregateCommodity = this.c;
                InterfaceC889820Yoj interfaceC889820YojLJIIJ2 = LJIIJ();
                if (interfaceC889820YojLJIIJ2 != null) {
                    objLIZJ2 = interfaceC889820YojLJIIJ2.LIZJ();
                } else {
                    objLIZJ2 = null;
                }
                if ((objLIZJ2 instanceof AbsSearchViewHolder) && (viewHolder2 = (RecyclerView.ViewHolder) objLIZJ2) != null) {
                    view = viewHolder2.itemView;
                }
                Intrinsics.checkNotNull(view);
                c901840ZJjLIZ.bl1(searchAggregateCommodity, view);
            }
        }
    }
}
