package X;

import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gh8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343191Gh8 extends RecyclerView.ViewHolder {
    public final LiveGoodsShelvesViewModel a;
    public final LinearLayout b;
    public final DmtTextView c;
    public final DmtTextView d;
    public FragmentActivity e;
    public C1GSS f;

    public final String h2(LiveGoodsShelvesCard liveGoodsShelvesCard) {
        String str;
        String component_id;
        String request_id;
        String cli_extra;
        String str2;
        List<String> listDl1;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.a;
        if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
            str = "";
        }
        String str3 = null;
        HashMap mapLIZIZ = C2340451Gci.LIZIZ(str, null);
        if (liveGoodsShelvesCard == null || (component_id = liveGoodsShelvesCard.getComponent_id()) == null) {
            component_id = "";
        }
        mapLIZIZ.put("product_id", component_id);
        mapLIZIZ.put("detail_enter_page", "livebroadcasting");
        mapLIZIZ.put("detail_enter_method", "click_explain_bar");
        mapLIZIZ.put("is_recommend_product", "0");
        if (liveGoodsShelvesCard == null || (request_id = liveGoodsShelvesCard.getRequest_id()) == null) {
            request_id = "";
        }
        mapLIZIZ.put("spu_rec_req_id", request_id);
        if (liveGoodsShelvesCard == null || (cli_extra = liveGoodsShelvesCard.getCli_extra()) == null) {
            cli_extra = "";
        }
        mapLIZIZ.put("server_parameter", cli_extra);
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel2 = this.a;
        if (liveGoodsShelvesViewModel2 == null || (str2 = liveGoodsShelvesViewModel2.a) == null) {
            str2 = "";
        }
        C2343111Gh0.LIZJ(str2, liveGoodsShelvesCard, mapLIZIZ, this.f, 2, ProfileManager.VERSION, null);
        C2343111Gh0.LJII(liveGoodsShelvesCard, mapLIZIZ);
        C1GSS c1gss = this.f;
        if (c1gss != null) {
            str3 = c1gss.LIZ;
        }
        C2343111Gh0.LIZ(liveGoodsShelvesCard, mapLIZIZ, str3, true);
        String strLIZ = C2340451Gci.LIZ(mapLIZIZ);
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel3 = this.a;
        if (liveGoodsShelvesViewModel3 != null && (listDl1 = liveGoodsShelvesViewModel3.dl1()) != null) {
            listDl1.add(strLIZ);
        }
        return strLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2343191Gh8(View itemView, LiveGoodsShelvesViewModel liveGoodsShelvesViewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = liveGoodsShelvesViewModel;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.h3r), "itemView.findViewById(R.….explaining_strip_holder)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.h3s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "itemView.findViewById(R.….explaining_strip_layout)");
        this.b = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pzh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "itemView.findViewById(R.id.local_order)");
        this.c = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c54);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "itemView.findViewById(R.id.card_title_text)");
        this.d = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }
}
