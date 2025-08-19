package X;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.StaggerVideoBottomBlock;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xsj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C866820Xsj extends C867130XtE {
    public static final C866860Xsn Z = new InterfaceC866970Xsy() { // from class: X.0Xsn
        @Override // X.InterfaceC866970Xsy
        @JvmStatic
        public final RecyclerView.ViewHolder LIZ(View view, Fragment fragment, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, C1074360dxH c1074360dxH, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, String eventType) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            if (C866890Xsq.LIZ) {
                int i = C866850Xsm.B;
                return new C866850Xsm(view, fragment, searchRecomWordModel, c0zhl, c1074360dxH, interfaceC872300Y3t, c0y11, a0Var, eventType);
            }
            return new C866820Xsj(view, fragment, searchRecomWordModel, c1074360dxH, interfaceC872300Y3t, c0y11, a0Var, eventType);
        }
    };

    /* renamed from: Y, reason: collision with root package name */
    public final boolean f2476Y;

    @Override // X.C867130XtE, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final boolean p2() {
        return this.f2476Y;
    }

    @Override // X.C867130XtE, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final StaggerVideoBottomBlock o2() {
        return new StaggerVideoBottomBlock(this.i);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final void t2() {
        K2("search_result_click", "click_video");
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final void i2() {
        z2();
        K2("search_result_click", "click_video");
    }

    public final void K2(String eventName, String aladinButtonType) {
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
        Aweme aweme = this.z;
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
            searchResultClickMobEventLIZIZ.LJJLIIJ(Integer.valueOf(h2()));
            Aweme aweme2 = this.z;
            if (aweme2 != null) {
                authorUid3 = aweme2.getAuthorUid();
            } else {
                authorUid3 = null;
            }
            searchResultClickMobEventLIZIZ.LJJIFFI(authorUid3);
            Aweme aweme3 = this.z;
            if (aweme3 != null) {
                aid3 = aweme3.getAid();
            } else {
                aid3 = null;
            }
            searchResultClickMobEventLIZIZ.LJJIJIL(aid3);
            searchResultClickMobEventLIZIZ.LJJI("button_type", aladinButtonType);
            Aweme aweme4 = this.z;
            if (aweme4 != null) {
                mapLJ = C0YR2.LJ(aweme4, "search_result_click", LJJJIL().LJII, LJJJIL());
            } else {
                mapLJ = null;
            }
            searchResultClickMobEventLIZIZ.appendExtraParams(mapLJ);
            searchResultClickMobEventLIZIZ.post();
            MpClickMobEvent mpClickMobEvent = new MpClickMobEvent();
            mpClickMobEvent.LJJI("mp_id", BdpApiUtils.getAppId(strLIZ));
            Aweme aweme5 = this.z;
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
            Aweme aweme6 = this.z;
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
        searchResultShowMobEventLIZJ.LJJLIIJ(Integer.valueOf(h2()));
        Aweme aweme7 = this.z;
        if (aweme7 != null) {
            authorUid2 = aweme7.getAuthorUid();
        } else {
            authorUid2 = null;
        }
        searchResultShowMobEventLIZJ.LJJIFFI(authorUid2);
        Aweme aweme8 = this.z;
        if (aweme8 != null) {
            aid = aweme8.getAid();
        } else {
            aid = null;
        }
        searchResultShowMobEventLIZJ.LJJIJIL(aid);
        searchResultShowMobEventLIZJ.appendExtraParams(C0YR2.LJ(this.z, "search_result_show", LJJJIL().LJII, LJJJIL()));
        searchResultShowMobEventLIZJ.post();
        MpShowMobEvent mpShowMobEvent = new MpShowMobEvent("mp_show");
        mpShowMobEvent.LJJI("mp_id", BdpApiUtils.getAppId(strLIZ));
        Aweme aweme9 = this.z;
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
        Aweme aweme10 = this.z;
        if (aweme10 != null) {
            aid5 = aweme10.getAid();
        }
        mpShowMobEvent.LJLI(aid5);
        mpShowMobEvent.LJJI("position", "head");
        mpShowMobEvent.LJJIIZI("dual");
        mpShowMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final void j2(Aweme aweme, InterfaceC868510XvS interfaceC868510XvS, SearchResultParam searchResultParam, int i) {
        String aid;
        String xiguaAuthorUid;
        String authorUid;
        String aid2;
        super.j2(aweme, interfaceC868510XvS, searchResultParam, i);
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
        final String strLIZIZ = C0YRM.LIZIZ(str, aid, zLJI, xiguaAuthorUid, authorUid, str2, str3, aid2, null);
        Uri.Builder builderBuildUpon = Uri.parse(strLIZIZ).buildUpon();
        builderBuildUpon.appendQueryParameter(Scene.SCENE_SERVICE, MicroConstants.Scene.IXIGUA_FULL_SCREEN_PLAYER);
        builderBuildUpon.appendQueryParameter("launch_from", "ixigua_full_screen_player");
        builderBuildUpon.appendQueryParameter("location", "head");
        String string = builderBuildUpon.toString();
        if (!TextUtils.isEmpty(string)) {
            BdpApiUtils.isAppBrandSchema(string);
            MiniAppServiceProxy.inst().getService().preloadMiniApp(string);
        }
        StaggerVideoBottomBlock staggerVideoBottomBlock = this.D;
        if (staggerVideoBottomBlock != null) {
            staggerVideoBottomBlock.LJFF = new InterfaceC866220Xrl() { // from class: X.0Xsk
                @Override // X.InterfaceC866220Xrl
                public final void LIZ(View view, Aweme aweme2) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    C866820Xsj c866820Xsj = this.LIZ;
                    String schema = strLIZIZ;
                    c866820Xsj.getClass();
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    C0YRM.LJ(c866820Xsj.getContext(), schema, C0YRM.LJI());
                    c866820Xsj.K2("search_result_click", "click_user");
                }
            };
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C866820Xsj(View itemView, Fragment fragment, SearchRecomWordModel searchRecomWordModel, C1074360dxH c1074360dxH, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, String eventType) {
        super(itemView, fragment, searchRecomWordModel, c1074360dxH, interfaceC872300Y3t, c0y11, a0Var, eventType);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.f2476Y = true;
    }
}
