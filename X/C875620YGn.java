package X;

import Y.ACListenerS42S0100000_4;
import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.user.shop.SearchShopViewHolder;
import com.ss.android.ugc.aweme.discover.model.EcomInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.search.mob.ClickStoreEntranceMobEvent;
import com.ss.android.ugc.aweme.widget.ImageListView;
import com.ss.android.ugc.aweme.widget.SearchFiveStarsView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* renamed from: X.0YGn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875620YGn {
    public static final /* synthetic */ int LJIIZILJ = 0;
    public final View LIZ;
    public final RecyclerView.ViewHolder LIZIZ;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> LIZJ;
    public final SmartImageView LIZLLL;
    public final DuxTextView LJ;
    public final ImageListView LJFF;
    public final DuxTextView LJI;
    public final SearchFiveStarsView LJII;
    public final DuxTextView LJIIIIZZ;
    public final DuxTextView LJIIIZ;
    public final DuxTextView LJIIJ;
    public final ViewGroup LJIIJJI;
    public final DuxTextView LJIIL;
    public final View LJIILIIL;
    public final Lazy LJIILJJIL;
    public SearchUser LJIILL;
    public final C875520YGd LJIILLIIL;

    public final JSONObject LIZ() {
        String shopId;
        EcomInfo eComInfo;
        String str = this.LJIILLIIL.LJJJIL().LJIIL;
        SearchUser searchUser = this.LJIILL;
        if (searchUser == null || (eComInfo = searchUser.getEComInfo()) == null || (shopId = eComInfo.getShopId()) == null) {
            shopId = "";
        }
        return C0YJS.LIZ(null, str, null, shopId, null, C0YNF.LJIIJJI(this.LIZ.getContext()), ProfileManager.VERSION, null, null, null, 1941);
    }

    public final JSONObject LIZIZ() {
        String shopId;
        EcomInfo eComInfo;
        String str = this.LJIILLIIL.LJJJIL().LJIIL;
        SearchUser searchUser = this.LJIILL;
        if (searchUser == null || (eComInfo = searchUser.getEComInfo()) == null || (shopId = eComInfo.getShopId()) == null) {
            shopId = "";
        }
        return C0YJS.LIZ(null, str, null, shopId, null, null, null, null, null, null, 2037);
    }

    public final void LIZJ(SearchUser searchUser, String str) {
        EcomInfo eComInfo;
        String schema;
        if (searchUser != null && (eComInfo = searchUser.getEComInfo()) != null && (schema = eComInfo.getSchema()) != null) {
            C615610NyW.LIZIZ(this.LIZ, LIZ(), null, null, null, null, null, null, "c0.d0", null, null, true);
            Context context = this.LIZ.getContext();
            C1B0H c1b0h = new C1B0H(schema);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJIILLIIL.LJJJIL().LJII);
            sb.append('_');
            sb.append(this.LJIILLIIL.LJJJIL().LJJIIZI);
            c1b0h.LIZIZ("entrance_location", StringBuilderCache.release(sb));
            c1b0h.LIZIZ("previous_page", C0YNF.LJIIJJI(this.LIZ.getContext()));
            c1b0h.LIZIZ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZIZ()));
            c1b0h.LIZIZ("store_source_page", this.LJIILLIIL.LJJJIL().LJII);
            SmartRouter.buildRoute(context, c1b0h.LIZJ()).open();
            this.LJIILLIIL.LJI(str).post();
            ClickStoreEntranceMobEvent clickStoreEntranceMobEventLJFF = this.LJIILLIIL.LJFF();
            clickStoreEntranceMobEventLJFF.LJJJJJL("shop");
            clickStoreEntranceMobEventLJFF.LJJJJJ(this.LJIILLIIL.LJJJIL().LJII);
            clickStoreEntranceMobEventLJFF.post();
        }
    }

    public C875620YGn(View itemView, SearchShopViewHolder viewHolder, C875670YGs c875670YGs) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.LIZ = itemView;
        this.LIZIZ = viewHolder;
        this.LIZJ = c875670YGs;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZLLL = smartImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x9k);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zz1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ImageListView imageListView = (ImageListView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJFF = imageListView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJI = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJII = (SearchFiveStarsView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r_d_res_0x7f0a78af);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.LJIIIIZZ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x8c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJIIIZ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hrr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.LJIIJ = duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vu__res_0x7f0a8f25);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.LJIIJJI = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vu_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.LJIIL = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fkv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.LJIILIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(194));
        this.LJIILLIIL = new C875520YGd(itemView);
        C0YN2.LJIIJ(smartImageView, 6, true, true, true, true);
        C0YN2.LJIIJ(duxTextView, 6, true, true, true, true);
        C0YN2.LJIIJ(viewGroup, 6, true, true, true, true);
        imageListView.setGap(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS42S0100000_4(this, 221));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS42S0100000_4(this, 222));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS58S0100000_21(this, 26));
    }
}
