package X;

import Y.ACListenerS42S0100000_4;
import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.user.common.SearchCommodityUserViewHolder;
import com.ss.android.ugc.aweme.discover.model.EcomInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.widget.ImageListView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* renamed from: X.0YGg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875550YGg {
    public static final /* synthetic */ int LJIJJ = 0;
    public final View LIZ;
    public final RecyclerView.ViewHolder LIZIZ;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> LIZJ;
    public final C875500YGb LIZLLL;
    public final View LJ;
    public final DuxTextView LJFF;
    public final DuxTextView LJI;
    public final ImageListView LJII;
    public final DuxTextView LJIIIIZZ;
    public final DuxTextView LJIIIZ;
    public final FrameLayout LJIIJ;
    public SearchUser LJIIJJI;
    public final C0YGL LJIIL;
    public SearchAggregateCommodity LJIILIIL;
    public final C19442610vF LJIILJJIL;
    public final Lazy LJIILL;
    public final int LJIILLIIL;
    public final int LJIIZILJ;
    public final int LJIJ;
    public final int LJIJI;

    public final JSONObject LIZ() {
        String uid;
        User user;
        new JSONObject();
        String str = LJJJIL().LJIIL;
        SearchUser searchUser = this.LJIIJJI;
        if (searchUser == null || (user = searchUser.getUser()) == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        return C0YJS.LIZ(null, str, null, uid, null, C0YNF.LIZLLL(this.LIZ.getContext()), ProfileManager.VERSION, null, null, null, 1941);
    }

    public final JSONObject LIZIZ() {
        String uid;
        User user;
        new JSONObject();
        String str = LJJJIL().LJIIL;
        SearchUser searchUser = this.LJIIJJI;
        if (searchUser == null || (user = searchUser.getUser()) == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        return C0YJS.LIZ(null, str, null, uid, null, null, null, null, null, null, 2037);
    }

    public final void LIZJ(User user) {
        String uid;
        User user2;
        C615610NyW.LIZIZ(this.LIZ, LIZ(), null, null, null, null, null, null, "c0.d0", null, null, true);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ.getContext(), "//user/profile");
        smartRouteBuildRoute.withParam("uid", user.getUid());
        smartRouteBuildRoute.withParam("sec_user_id", user.getSecUid());
        smartRouteBuildRoute.withParam("enter_from", "search_for_you_list");
        smartRouteBuildRoute.withParam("profile_enterprise_type", user.getCommerceUserLevel());
        smartRouteBuildRoute.withParam("extra_previous_page_position", "main_head");
        smartRouteBuildRoute.withParam("silent_param", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0YFS.LIZIZ(C0YNF.LIZLLL(this.LIZ.getContext()))));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZIZ());
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        smartRouteBuildRoute.withParam("event_map_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0YFS.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)));
        smartRouteBuildRoute.open();
        LJ("click_info").post();
        String str = LJJJIL().LJFF;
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
            SearchUser searchUser = this.LJIIJJI;
            if (searchUser != null && (user2 = searchUser.getUser()) != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            c0yrf.LIZJ(view, adapterPosition, str, requestId, uid2, strLIZ, adapterPosition2, uid);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0YGb] */
    public C875550YGg(final View itemView, SearchCommodityUserViewHolder viewHolder, C875680YGt c875680YGt, Integer num) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.LIZ = itemView;
        this.LIZIZ = viewHolder;
        this.LIZJ = c875680YGt;
        this.LIZLLL = new C875490YGa(itemView) { // from class: X.0YGb
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
            }

            @Override // X.C875490YGa
            public final void LIZJ(BaseSearchResultMobEvent<?> event) {
                EcomInfo eComInfo;
                Intrinsics.checkNotNullParameter(event, "event");
                super.LIZJ(event);
                SearchUser searchUser = this.e;
                int i = 1;
                if (searchUser != null && (eComInfo = searchUser.getEComInfo()) != null && eComInfo.getShopType() != 1) {
                    i = 0;
                }
                event.LJJI("is_strong_style", String.valueOf(i));
                Intrinsics.checkNotNull(event, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
            }
        };
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.osw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJFF = duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x9k);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DuxTextView duxTextView2 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJI = duxTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zz1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ImageListView imageListView = (ImageListView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.LJII = imageListView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hrr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        DuxTextView duxTextView3 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.LJIIIIZZ = duxTextView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u4_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        DuxTextView duxTextView4 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.LJIIIZ = duxTextView4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jbq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar_container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.LJIIJ = frameLayout;
        C0YGL c0ygl = new C0YGL(frameLayout);
        c0ygl.LIZJ(R.id.avatar);
        c0ygl.LIZIZ(R.id.llx);
        this.LJIIL = c0ygl;
        this.LJIILJJIL = new C19442610vF((InterfaceC1382030lxW) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, (InterfaceC19442910vI) new C19321610bj() { // from class: X.0YGh
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZ() {
                return 14;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterFrom() {
                return LJJJIL().LJII;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterMethod() {
                return LJJJIL().LJIIIIZZ;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final void LJ(int i, User user) {
                LJ("click_follow_button").post();
                FollowStatus followStatus = new FollowStatus();
                followStatus.setFollowStatus(i);
                String uid = user.getUid();
                String str = "";
                if (uid == null) {
                    uid = "";
                }
                followStatus.setUserId(uid);
                String secUid = user.getSecUid();
                if (secUid != null) {
                    str = secUid;
                }
                followStatus.setSecUserId(str);
                EventBusWrapper.post(followStatus);
            }
        }, false);
        this.LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(193));
        this.LJIILLIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f060156);
        this.LJIIZILJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1FFE2C55");
        this.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f060198);
        this.LJIJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f060040);
        if (num != null) {
            int iIntValue = num.intValue();
            Context context = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            duxTextView.setTextColor(C1184560gp1.LIZIZ(context, R.color.TextPrimary, iIntValue, false));
            Context context2 = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            duxTextView2.setTextColor(C1184560gp1.LIZIZ(context2, R.color.__res_0x7f060198, iIntValue, false));
            Context context3 = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            duxTextView4.setTextColor(C1184560gp1.LIZIZ(context3, R.color.__res_0x7f060156, iIntValue, false));
            Context context4 = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            duxTextView3.setTextColor(C1184560gp1.LIZIZ(context4, R.color.ConstTextInverse, iIntValue, true));
        }
        c0ygl.LIZLLL(new ACListenerS58S0100000_21(this, 115));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView3, new ACListenerS58S0100000_21(this, 116));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS42S0100000_4(this, 628));
        C0YN2.LJIIJ(duxTextView4, 2, true, true, true, true);
        imageListView.setGap(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }
}
