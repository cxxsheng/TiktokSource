package X;

import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1Gh9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343201Gh9 extends RecyclerView.ViewHolder {
    public final LiveGoodsShelvesViewModel a;
    public final LinearLayout b;
    public final DmtTextView c;
    public final DmtTextView d;
    public FragmentActivity e;
    public C1GS9 f;

    public final String h2(LiveGoodsShelvesCard liveGoodsShelvesCard) throws JSONException {
        String str;
        String component_id;
        String request_id;
        String cli_extra;
        String str2;
        List<String> listFl1;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.a;
        if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
            str = "";
        }
        String str3 = null;
        HashMap mapLIZIZ = C2340441Gch.LIZIZ(str, null);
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
        C2343121Gh1.LIZJ(str2, liveGoodsShelvesCard, mapLIZIZ, this.f, 2, ProfileManager.VERSION, null);
        C2343121Gh1.LJII(liveGoodsShelvesCard, mapLIZIZ);
        C1GS9 c1gs9 = this.f;
        if (c1gs9 != null) {
            str3 = c1gs9.LIZ;
        }
        C2343121Gh1.LIZ(liveGoodsShelvesCard, mapLIZIZ, str3, true);
        String strLIZ = C2340441Gch.LIZ(mapLIZIZ);
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel3 = this.a;
        if (liveGoodsShelvesViewModel3 != null && (listFl1 = liveGoodsShelvesViewModel3.fl1()) != null) {
            listFl1.add(strLIZ);
        }
        return strLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2343201Gh9(View itemView, LiveGoodsShelvesViewModel liveGoodsShelvesViewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = liveGoodsShelvesViewModel;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.h3r), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.h3s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pzh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c54);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }
}
