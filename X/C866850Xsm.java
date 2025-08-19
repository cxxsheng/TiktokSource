package X;

import Y.AObserverS251S0100000_21;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.root.StaggerCardVideoRootModule;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.vh.SearchStaggerBaseStaggerQuickViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.MpClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.MpShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Xsm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C866850Xsm extends SearchStaggerBaseStaggerQuickViewHolder {
    public static final /* synthetic */ int B = 0;
    public String A;

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.vh.SearchStaggerBaseStaggerQuickViewHolder
    public final void l2() throws JSONException {
        this.f9474t.unbind(StaggerCardVideoRootModule.class);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.vh.SearchStaggerBaseStaggerQuickViewHolder
    public final void k2() {
        QUIManager qUIManager = this.f9474t;
        qUIManager.setFragment(this.h);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        StaggerCardVideoRootModule staggerCardVideoRootModule = new StaggerCardVideoRootModule(itemView, (C863560XnT) this.z.getValue());
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(staggerCardVideoRootModule, context, C866890Xsq.LIZIZ);
        this.s.add(qUIManager);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.vh.SearchStaggerBaseStaggerQuickViewHolder
    public final void j2(SearchCardStaggerModel qModel) {
        Intrinsics.checkNotNullParameter(qModel, "qModel");
        if (qModel instanceof SearchCardStaggerModel) {
            qModel.p1 = new InterfaceC865710Xqw() { // from class: X.0Xso
                @Override // X.InterfaceC865710Xqw
                public final void LIZ(Aweme aweme) {
                    C866850Xsm c866850Xsm = this.LIZ;
                    String str = c866850Xsm.A;
                    if (str != null) {
                        C0YRM.LJ(c866850Xsm.getContext(), str, C0YRM.LJI());
                        c866850Xsm.m2("search_result_click", "click_user");
                    }
                }
            };
            qModel.u1 = new InterfaceC863250Xmy() { // from class: X.0Xsp
                @Override // X.InterfaceC863250Xmy
                public final void LIZ(Aweme aweme) {
                    C866850Xsm c866850Xsm = this.LIZ;
                    String str = c866850Xsm.A;
                    if (str != null) {
                        C0YRM.LJ(c866850Xsm.getContext(), str, C0YRM.LJI());
                        c866850Xsm.m2("search_result_click", "click_user");
                    }
                }
            };
        }
        this.f9474t.bind(StaggerCardVideoRootModule.class, qModel);
    }

    public final void m2(String eventName, String aladinButtonType) {
        String authorUid;
        String authorUid2;
        String aid;
        String aid2;
        String authorUid3;
        String aid3;
        Map<String, String> mapLJ;
        String aid4;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(aladinButtonType, "aladinButtonType");
        Aweme aweme = this.q;
        String aid5 = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        String strLIZ = C866840Xsl.LIZ(authorUid, C1184410gom.LIZ(itemView).LJFF);
        if (TextUtils.equals("search_result_click", eventName)) {
            SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(LJJJIL());
            searchResultClickMobEventLIZIZ.LJZ("xigua_mp");
            searchResultClickMobEventLIZIZ.LJLLI("0");
            searchResultClickMobEventLIZIZ.LJJLIIJ(Integer.valueOf(getAdapterPosition()));
            Aweme aweme2 = this.q;
            if (aweme2 != null) {
                authorUid3 = aweme2.getAuthorUid();
            } else {
                authorUid3 = null;
            }
            searchResultClickMobEventLIZIZ.LJJIFFI(authorUid3);
            Aweme aweme3 = this.q;
            if (aweme3 != null) {
                aid3 = aweme3.getAid();
            } else {
                aid3 = null;
            }
            searchResultClickMobEventLIZIZ.LJJIJIL(aid3);
            searchResultClickMobEventLIZIZ.LJJI("button_type", aladinButtonType);
            Aweme aweme4 = this.q;
            if (aweme4 != null) {
                mapLJ = C0YR2.LJ(aweme4, "search_result_click", LJJJIL().LJII, LJJJIL());
            } else {
                mapLJ = null;
            }
            searchResultClickMobEventLIZIZ.appendExtraParams(mapLJ);
            searchResultClickMobEventLIZIZ.post();
            MpClickMobEvent mpClickMobEvent = new MpClickMobEvent();
            mpClickMobEvent.LJJI("mp_id", BdpApiUtils.getAppId(strLIZ));
            Aweme aweme5 = this.q;
            if (aweme5 != null) {
                aid4 = aweme5.getAid();
            } else {
                aid4 = null;
            }
            mpClickMobEvent.LJJIJIL(aid4);
            mpClickMobEvent.LJJI(Scene.SCENE_SERVICE, MicroConstants.Scene.IXIGUA_FULL_SCREEN_PLAYER);
            mpClickMobEvent.LJJIJIIJI("general_search");
            mpClickMobEvent.LJJLIIJ(Integer.valueOf(getPosition()));
            mpClickMobEvent.LJJLL(LJJJIL().LJIIL);
            mpClickMobEvent.LJJZ(LJJJIL().LJFF);
            Aweme aweme6 = this.q;
            if (aweme6 != null) {
                aid5 = aweme6.getAid();
            }
            mpClickMobEvent.LJLI(aid5);
            mpClickMobEvent.LJJI("position", "head");
            mpClickMobEvent.LJJIIZI("dual");
            mpClickMobEvent.post();
            return;
        }
        if (!TextUtils.equals("search_result_show", eventName)) {
            return;
        }
        SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(LJJJIL());
        searchResultShowMobEventLIZJ.LJZ("xigua_mp");
        searchResultShowMobEventLIZJ.LJLLI("0");
        searchResultShowMobEventLIZJ.LJJLIIJ(Integer.valueOf(getAdapterPosition()));
        Aweme aweme7 = this.q;
        if (aweme7 != null) {
            authorUid2 = aweme7.getAuthorUid();
        } else {
            authorUid2 = null;
        }
        searchResultShowMobEventLIZJ.LJJIFFI(authorUid2);
        Aweme aweme8 = this.q;
        if (aweme8 != null) {
            aid = aweme8.getAid();
        } else {
            aid = null;
        }
        searchResultShowMobEventLIZJ.LJJIJIL(aid);
        searchResultShowMobEventLIZJ.appendExtraParams(C0YR2.LJ(this.q, "search_result_show", LJJJIL().LJII, LJJJIL()));
        searchResultShowMobEventLIZJ.post();
        MpShowMobEvent mpShowMobEvent = new MpShowMobEvent("mp_show");
        mpShowMobEvent.LJJI("mp_id", BdpApiUtils.getAppId(strLIZ));
        Aweme aweme9 = this.q;
        if (aweme9 != null) {
            aid2 = aweme9.getAid();
        } else {
            aid2 = null;
        }
        mpShowMobEvent.LJJIJIL(aid2);
        mpShowMobEvent.LJJI(Scene.SCENE_SERVICE, MicroConstants.Scene.IXIGUA_FULL_SCREEN_PLAYER);
        mpShowMobEvent.LJJIJIIJI("general_search");
        mpShowMobEvent.LJJLIIJ(Integer.valueOf(getPosition()));
        mpShowMobEvent.LJJLL(LJJJIL().LJIIL);
        mpShowMobEvent.LJJZ(LJJJIL().LJFF);
        Aweme aweme10 = this.q;
        if (aweme10 != null) {
            aid5 = aweme10.getAid();
        }
        mpShowMobEvent.LJLI(aid5);
        mpShowMobEvent.LJJI("position", "head");
        mpShowMobEvent.LJJIIZI("dual");
        mpShowMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.vh.SearchStaggerBaseStaggerQuickViewHolder
    public final void i2(Aweme aweme, InterfaceC868510XvS interfaceC868510XvS, SearchResultParam searchResultParam, int i) {
        String aid;
        String xiguaAuthorUid;
        String authorUid;
        String aid2;
        QLiveData<Boolean> qLiveData;
        super.i2(aweme, interfaceC868510XvS, searchResultParam, i);
        AwemeService.LJIJI().LLIIIZ(aweme);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ItemMobParam itemMobParamLIZ = C1184410gom.LIZ(itemView);
        String str = itemMobParamLIZ.LJIIL;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        boolean zLJI = C0YRM.LJI();
        if (aweme != null) {
            xiguaAuthorUid = aweme.getXiguaAuthorUid();
            authorUid = aweme.getAuthorUid();
        } else {
            xiguaAuthorUid = null;
            authorUid = null;
        }
        String str2 = itemMobParamLIZ.LJFF;
        String str3 = itemMobParamLIZ.LJII;
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        String strLIZIZ = C0YRM.LIZIZ(str, aid, zLJI, xiguaAuthorUid, authorUid, str2, str3, aid2, null);
        this.A = strLIZIZ;
        Uri.Builder builderBuildUpon = Uri.parse(strLIZIZ).buildUpon();
        builderBuildUpon.appendQueryParameter(Scene.SCENE_SERVICE, MicroConstants.Scene.IXIGUA_FULL_SCREEN_PLAYER);
        builderBuildUpon.appendQueryParameter("launch_from", "ixigua_full_screen_player");
        builderBuildUpon.appendQueryParameter("location", "head");
        String string = builderBuildUpon.toString();
        if (!TextUtils.isEmpty(string)) {
            BdpApiUtils.isAppBrandSchema(string);
            MiniAppServiceProxy.inst().getService().preloadMiniApp(string);
        }
        C862600Xlv c862600Xlv = (C862600Xlv) this.w.getValue();
        if (c862600Xlv != null && (qLiveData = c862600Xlv.c) != null) {
            qLiveData.observe(this.h, new AObserverS251S0100000_21(this, 9));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C866850Xsm(View itemView, Fragment fragment, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, C1074360dxH c1074360dxH, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, String eventType) {
        super(itemView, fragment, searchRecomWordModel, c0zhl, c1074360dxH, interfaceC872300Y3t, c0y11, a0Var, eventType);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
    }
}
