package X;

import Y.ACListenerS42S0100000_4;
import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.user.common.SearchCommodityUserViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.widget.AvatarImageWithVerifyAndLive2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate;
import com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService;
import com.ss.android.ugc.aweme.widget.SearchFiveStarsView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YGf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875540YGf {
    public static final /* synthetic */ int LJIILJJIL = 0;
    public final View LIZ;
    public final RecyclerView.ViewHolder LIZIZ;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> LIZJ;
    public SearchUser LIZLLL;
    public final Lazy LJ;
    public final AvatarImageWithVerifyAndLive2 LJFF;
    public SearchAggregateCommodity LJI;
    public final C0YGL LJII;
    public final C875490YGa LJIIIIZZ;
    public final TextView LJIIIZ;
    public final DmtTextView LJIIJ;
    public final DmtTextView LJIIJJI;
    public final SearchFiveStarsView LJIIL;
    public final DmtTextView LJIILIIL;

    public final JSONObject LIZ() {
        String uid;
        User user;
        String str = this.LJIIIIZZ.LJJJIL().LJIIL;
        SearchUser searchUser = this.LIZLLL;
        if (searchUser == null || (user = searchUser.getUser()) == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        return C0YJS.LIZ(null, str, null, uid, null, C0YNF.LIZLLL(this.LIZ.getContext()), ProfileManager.VERSION, null, null, null, 1941);
    }

    public final String LIZIZ(JSONObject jSONObject) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(this.LIZ);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("search_params", jSONObject);
        SearchBcmService searchBcmServiceLIZJ = SearchBcmServiceDelegate.LIZJ();
        if (searchBcmServiceLIZJ != null) {
            searchBcmServiceLIZJ.appendStandardBcmParams(bcmParams, jSONObject);
        }
        return btmSDK.createJumpSourceBtmToken("c0.d0", pageFinderVia, bcmParams);
    }

    public final void LIZJ(User user) {
        String uid;
        User user2;
        JSONObject jSONObjectLIZ = LIZ();
        String strLIZIZ = LIZIZ(jSONObjectLIZ);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ.getContext(), "//user/profile");
        smartRouteBuildRoute.withParam("uid", user.getUid());
        smartRouteBuildRoute.withParam("sec_user_id", user.getSecUid());
        smartRouteBuildRoute.withParam("enter_from", "search_for_you_list");
        smartRouteBuildRoute.withParam("profile_enterprise_type", user.getCommerceUserLevel());
        smartRouteBuildRoute.withParam("extra_previous_page_position", "main_head");
        smartRouteBuildRoute.withParam("silent_param", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0YFS.LIZIZ(C0YNF.LIZLLL(this.LIZ.getContext()))));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        smartRouteBuildRoute.withParam("event_map_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0YFS.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)));
        smartRouteBuildRoute.withParam("source_btm_token", strLIZIZ);
        smartRouteBuildRoute.open();
        this.LJIIIIZZ.LJ("click_info").post();
        String str = this.LJIIIIZZ.LJJJIL().LJFF;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            iSearchBusinessServiceLIZIZ.LJIIIZ();
            C0YRF c0yrf = C0YRF.LIZ;
            View view = this.LIZ;
            int adapterPosition = this.LIZIZ.getAdapterPosition();
            String requestId = user.getRequestId();
            String uid2 = user.getUid();
            String strLIZ = c0yrf.LIZ(str);
            int adapterPosition2 = this.LIZIZ.getAdapterPosition();
            SearchUser searchUser = this.LIZLLL;
            if (searchUser != null && (user2 = searchUser.getUser()) != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            c0yrf.LIZJ(view, adapterPosition, str, requestId, uid2, strLIZ, adapterPosition2, uid);
        }
    }

    public final void LIZLLL(String refer, boolean z) {
        Aweme liveInfo;
        Intrinsics.checkNotNullParameter(refer, "refer");
        SearchUser searchUser = this.LIZLLL;
        if (searchUser != null) {
            liveInfo = searchUser.getLiveInfo();
        } else {
            liveInfo = null;
        }
        C0YG4.LJIIJ(liveInfo, "click", refer, z, 0L, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("doc_type_nature", "window_card")), 80);
    }

    public C875540YGf(View itemView, SearchCommodityUserViewHolder viewHolder, C875680YGt c875680YGt, Integer num) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.LIZ = itemView;
        this.LIZIZ = viewHolder;
        this.LIZJ = c875680YGt;
        this.LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS323S0000000_25.get$arr$(196));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJFF = (AvatarImageWithVerifyAndLive2) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar_container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        C0YGL c0ygl = new C0YGL((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        c0ygl.LIZJ(R.id.avatar);
        c0ygl.LIZIZ(R.id.llx);
        this.LJII = c0ygl;
        this.LJIIIIZZ = new C875490YGa(itemView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hrv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJIIIZ = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.osw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.LJIIJ = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        AvatarImageWithVerifyAndLive2 avatarImageWithVerifyAndLive2 = (AvatarImageWithVerifyAndLive2) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u4__res_0x7f0a8a6b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        DmtTextView dmtTextView2 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.LJIIJJI = dmtTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        SearchFiveStarsView searchFiveStarsView = (SearchFiveStarsView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.LJIIL = searchFiveStarsView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        DmtTextView dmtTextView3 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.LJIILIIL = dmtTextView3;
        if (num != null) {
            int iIntValue = num.intValue();
            Context context = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            dmtTextView.setTextColor(C1184560gp1.LIZIZ(context, R.color.TextPrimary, iIntValue, false));
            Context context2 = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            dmtTextView2.setTextColor(C1184560gp1.LIZIZ(context2, R.color.__res_0x7f060198, iIntValue, false));
            searchFiveStarsView.LIZIZ(R.drawable.__res_0x7f0854a1, R.drawable.__res_0x7f0854a2);
            Context context3 = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            int iLIZIZ = C1184560gp1.LIZIZ(context3, R.color.__res_0x7f060198, iIntValue, false);
            Context context4 = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            int iLIZIZ2 = C1184560gp1.LIZIZ(context4, R.color.__res_0x7f0600f3, iIntValue, false);
            searchFiveStarsView.b = iLIZIZ;
            searchFiveStarsView.c = iLIZIZ2;
            searchFiveStarsView.LIZ(searchFiveStarsView.h);
            Context context5 = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            dmtTextView3.setTextColor(C1184560gp1.LIZIZ(context5, R.color.__res_0x7f060198, iIntValue, false));
            Context context6 = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            textView.setTextColor(C1184560gp1.LIZIZ(context6, R.color.ConstTextInverse, iIntValue, true));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS58S0100000_21(this, 117));
        c0ygl.LIZLLL(new ACListenerS58S0100000_21(this, 118));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS42S0100000_4(this, 638));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS42S0100000_4(this, 639));
        avatarImageWithVerifyAndLive2.LJIIIIZZ(C938603ev.LIZ(40), C938603ev.LIZ(40));
    }
}
