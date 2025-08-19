package X;

import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.discover.model.HotSearchAdData;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.search.mob.HotSearchIconMobEvent;
import com.ss.android.ugc.aweme.search.mob.HotSearchKeywordMobEvent;
import com.ss.android.ugc.aweme.widget.flowlayout.TagFlowLayout;
import java.util.List;

/* renamed from: X.0kMv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320900kMv extends AbstractC1186270grm<HotSearchItem> {
    public static final /* synthetic */ int i = 0;
    public final String g;
    public final InterfaceC1320880kMt h;

    @Override // X.AbstractC1186270grm
    public final void h2() {
        HotSearchIconMobEvent hotSearchIconMobEvent = new HotSearchIconMobEvent();
        hotSearchIconMobEvent.LJJJJI("show");
        hotSearchIconMobEvent.post();
        super.h2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j2(List<HotSearchItem> list) {
        ViewUtils.LJIILIIL(this.c, 0);
        ViewUtils.LJIILIIL(this.b, 8);
        this.f = list;
        TagFlowLayout tagFlowLayout = this.c;
        if (tagFlowLayout != null) {
            tagFlowLayout.setAdapter(new C08W3(this, list));
        }
    }

    public final boolean k2(List<HotSearchItem> list) {
        if (!list.equals(C1320810kMm.LIZ)) {
            return false;
        }
        ViewUtils.LJIILIIL(this.b, 0);
        ViewUtils.LJIILIIL(this.c, 8);
        return true;
    }

    @Override // X.AbstractC1186270grm
    public final void i2(int i2, Object obj) {
        String str;
        String str2;
        HotSearchItem hotSearchItem = (HotSearchItem) obj;
        if (!hotSearchItem.getHasSentMob()) {
            hotSearchItem.setHasSentMob(true);
            HotSearchKeywordMobEvent hotSearchKeywordMobEvent = new HotSearchKeywordMobEvent();
            hotSearchKeywordMobEvent.LJJJJI("show");
            hotSearchKeywordMobEvent.LJJIJIIJI(this.g);
            hotSearchKeywordMobEvent.LJJI("key_word", hotSearchItem.getWord());
            if (hotSearchItem.getType() == 1) {
                str = "tag";
            } else {
                str = "general_word";
            }
            hotSearchKeywordMobEvent.LJJI("key_word_type", str);
            hotSearchKeywordMobEvent.LJJLIIIJLJLI(Integer.valueOf(i2 + 1));
            hotSearchKeywordMobEvent.post();
            if (TextUtils.equals(this.g, "hot_search_section_search")) {
                str2 = "hot_search_keyword_show";
            } else {
                str2 = "hot_search_keyword_show_detail";
            }
            if (hotSearchItem.isAd()) {
                HotSearchAdData adData = hotSearchItem.getAdData();
                FeedRawAdLogServiceImpl.LJLLI().LJIILL("show", adData.getTrackUrl(), Long.valueOf(adData.getCreativeId()), adData.getLogExtra());
                C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
                c19810812WhLIZ.LIZ = "result_ad";
                c19810812WhLIZ.LIZIZ = str2;
                c19810812WhLIZ.LJIIIZ(this.g);
                c19810812WhLIZ.LJIIIIZZ(hotSearchItem.getAdData().getLogExtra());
                c19810812WhLIZ.LIZJ(Long.valueOf(hotSearchItem.getAdData().getCreativeId()));
                c19810812WhLIZ.LJIIJ(this.itemView.getContext());
                C19810812Wh c19810812WhLIZ2 = C19810912Wi.LIZ();
                c19810812WhLIZ2.LIZ = "result_ad";
                c19810812WhLIZ2.LIZIZ = "show";
                c19810812WhLIZ2.LJIIIIZZ(hotSearchItem.getAdData().getLogExtra());
                c19810812WhLIZ2.LIZJ(Long.valueOf(hotSearchItem.getAdData().getCreativeId()));
                c19810812WhLIZ2.LJIIJ(this.itemView.getContext());
            }
        }
    }

    public C1320900kMv(View view, String str, InterfaceC1320880kMt interfaceC1320880kMt) {
        super(view);
        this.g = str;
        this.h = interfaceC1320880kMt;
        boolean z = true;
        this.a.getPaint().setFakeBoldText(true);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.d, new AbstractC1070060dqL() { // from class: X.0kMw
            @Override // X.AbstractC1070060dqL
            public final void LIZLLL(MotionEvent motionEvent, View view2) {
                HotSearchIconMobEvent hotSearchIconMobEvent = new HotSearchIconMobEvent();
                hotSearchIconMobEvent.LJJJJI("click");
                hotSearchIconMobEvent.post();
                if (!NetworkStateManager.getInstance().LIZ()) {
                    DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), this.b.itemView.getResources().getString(R.string.network_unavailable)).show();
                }
                SmartRouter.buildRoute(this.b.itemView.getContext(), "//search/trending").open();
                this.b.getClass();
                if (SharePrefCache.inst().getIsShowRankingIndicator().getCache().booleanValue() && SharePrefCache.inst().getIsHotSearchAwemeBillboardEnable().getCache().booleanValue() && ABManager.getInstance().getBooleanValue(true, "enable_hotsearch_aweme_billboard", 31744, false)) {
                    SharePrefCache.inst().getIsShowRankingIndicator().LIZLLL(Boolean.FALSE, false);
                }
            }
        });
        if (!TextUtils.equals(str, "hot_search_general_search") && !TextUtils.equals(str, "hot_search_video_search")) {
            z = false;
        }
        if (z) {
            this.a.setText(R.string.__res_0x7f11396e);
            this.d.setVisibility(8);
        } else {
            this.d.setVisibility(0);
        }
        if (TextUtils.equals(str, "hot_search_section_discovery")) {
            ViewUtils.LJIILIIL(this.e, 0);
        } else {
            ViewUtils.LJIILIIL(this.e, 8);
        }
    }
}
