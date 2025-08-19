package X;

import Y.ACListenerS39S0200000_26;
import Y.ARunnableS40S0201000_26;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.commodity.absettings.SearchHintIconControlSettings;
import com.ss.android.ugc.aweme.discover.commodity.helper.VideoInfoExtraHelper;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.GoodsType;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.SugGoodsKt;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.common.ECSearchViewModel;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.result.sug.ECSearchSugFragment;
import com.ss.android.ugc.aweme.search.common.result.sug.EcSugCompletionView;
import com.ss.android.ugc.aweme.search.common.result.sug.icon.ECSearchSugGuideRobotIcon;
import com.ss.android.ugc.aweme.search.mob.SearchGuideRobotClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.settings.newdesgin.SearchNewDesignEraAB;
import java.util.Iterator;
import t.TimonTransmit;

/* renamed from: X.0gJx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1165300gJx extends RecyclerView.ViewHolder implements InterfaceC1165160gJj {
    public static final /* synthetic */ int i = 0;
    public long a;
    public final TextView b;
    public final EcSugCompletionView c;
    public final InterfaceC1164620gIr d;
    public final Context e;
    public SearchSugEntity f;
    public final C1165320gJz g;
    public final SearchEnterParam h;

    public C1165300gJx(View view, InterfaceC1164620gIr interfaceC1164620gIr, Fragment fragment) {
        ECSearchParam eCSearchParam;
        super(view);
        this.e = view.getContext();
        this.d = interfaceC1164620gIr;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zii);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zh4);
        EcSugCompletionView ecSugCompletionView = (EcSugCompletionView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nm3);
        this.c = ecSugCompletionView;
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3cg_res_0x7f0abebc);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(ecSugCompletionView, new ACListenerS39S0200000_26(this, view, 31));
        ecSugCompletionView.setVisibility(0);
        UIUtils.updateLayout(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, UnitUtils.dp2px(17.0d), UnitUtils.dp2px(17.0d));
        UIUtils.updateLayout(view, -3, UnitUtils.dp2px(44.0d));
        UIUtils.updateLayout(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth(), UnitUtils.dp2px(17.0d));
        if (view.getContext() instanceof FragmentActivity) {
            Fragment parentFragment = null;
            if (!fragment.isDetached() && (fragment instanceof ECSearchSugFragment)) {
                parentFragment = fragment.getParentFragment();
            }
            ECSearchViewModel eCSearchViewModelLIZ = C0YJD.LIZ(parentFragment);
            if (eCSearchViewModelLIZ != null && (eCSearchParam = eCSearchViewModelLIZ.j) != null) {
                this.h = eCSearchParam.getSearchEnterParam();
            }
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3cg_res_0x7f0abebc)).setTextSize(2, 17.0f);
        this.g = new C1165320gJz(view);
    }

    @Override // X.InterfaceC1165160gJj
    public final void LLFZ(final int i2, final SearchSugEntity searchSugEntity, final String str, String str2) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        String content;
        int i3;
        float f;
        SugExtraInfo sugExtraInfoLJ;
        if (searchSugEntity == null) {
            return;
        }
        this.f = searchSugEntity;
        SearchNewDesignEraAB searchNewDesignEraAB = SearchNewDesignEraAB.INSTANCE;
        if (searchNewDesignEraAB.enable()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.e, R.color.__res_0x7f061837);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.e, R.color.__res_0x7f061836);
        }
        if (SearchHintIconControlSettings.LIZ() && (sugExtraInfoLJ = searchSugEntity.LJ()) != null && TextUtils.equals(sugExtraInfoLJ.getTagType(), "text") && sugExtraInfoLJ.getIconText() != null) {
            content = sugExtraInfoLJ.getIconText().getContent();
        } else {
            content = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(searchSugEntity.LIZ());
        sb.append(content);
        int i4 = 0;
        this.b.setText(C1345890l1E.LJ(0, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, StringBuilderCache.release(sb), searchSugEntity.LIZLLL()));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.itemView, new AbstractC2128308Fi() { // from class: X.0gJv
            public String b;

            @Override // X.AbstractViewOnTouchListenerC2128208Fh
            public final void LIZIZ(MotionEvent motionEvent, View view) {
                if (this.b != null) {
                    this.b = null;
                }
            }

            @Override // X.AbstractViewOnTouchListenerC2128208Fh
            public final void LIZJ(MotionEvent motionEvent, View view) {
                System.currentTimeMillis();
                if (this.f.d != null) {
                    String strLIZJ = C21579419Qn.LIZJ();
                    this.b = strLIZJ;
                    this.f.d.Dh(i2, searchSugEntity, str, strLIZJ);
                }
            }

            @Override // X.AbstractViewOnTouchListenerC2128208Fh
            public final void LIZ(boolean z, View view, MotionEvent motionEvent) {
                String id;
                String specialType;
                String tagText;
                String previousPage = null;
                if (!z) {
                    if (this.b != null) {
                        this.b = null;
                        return;
                    }
                    return;
                }
                System.currentTimeMillis();
                C1165300gJx c1165300gJx = this.f;
                SearchSugEntity searchSugEntity2 = searchSugEntity;
                String str3 = str;
                int i5 = i2;
                View view2 = c1165300gJx.itemView;
                if (System.currentTimeMillis() - c1165300gJx.a < 500) {
                    return;
                }
                c1165300gJx.a = System.currentTimeMillis();
                if (C1165310gJy.LJIIIIZZ(searchSugEntity2)) {
                    SearchGuideRobotClickMobEvent searchGuideRobotClickMobEvent = new SearchGuideRobotClickMobEvent();
                    searchGuideRobotClickMobEvent.LJJI("words_source", "sug");
                    searchGuideRobotClickMobEvent.LJJI("words_content", searchSugEntity2.LIZ());
                    searchGuideRobotClickMobEvent.LJJI("words_position", String.valueOf(Integer.valueOf(i5)));
                    searchGuideRobotClickMobEvent.LJJIJIIJI(c1165300gJx.h.getEnterSearchFrom());
                    searchGuideRobotClickMobEvent.LJJJLL(c1165300gJx.h.getEnterFromSecond());
                    searchGuideRobotClickMobEvent.LJJLIIIJL(C1165310gJy.LIZIZ(searchSugEntity2.LIZIZ()));
                    searchGuideRobotClickMobEvent.LJJLIIIJ(C1165310gJy.LIZ(searchSugEntity2.LIZIZ()));
                    searchGuideRobotClickMobEvent.LJJIIJ("a1128.b37436.c627258.d704348");
                    searchGuideRobotClickMobEvent.post();
                    C1165310gJy.LJIIIZ(c1165300gJx.e, searchSugEntity2, view2);
                    return;
                }
                Word wordLJI = searchSugEntity2.LJI();
                if (wordLJI != null) {
                    id = wordLJI.getId();
                } else {
                    id = "";
                }
                SugExtraInfo sugExtraInfoLJ2 = searchSugEntity2.LJ();
                if (sugExtraInfoLJ2 != null) {
                    specialType = sugExtraInfoLJ2.getSpecialType();
                } else {
                    specialType = null;
                }
                SugExtraInfo sugExtraInfoLJ3 = searchSugEntity2.LJ();
                if (sugExtraInfoLJ3 != null) {
                    tagText = sugExtraInfoLJ3.getTagText();
                } else {
                    tagText = null;
                }
                String str4 = C1176270gbe.LJIJ;
                TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
                trendingWordsClickMobEvent.LJJIJIL(id);
                trendingWordsClickMobEvent.LLIIL("sug");
                trendingWordsClickMobEvent.LLIIIZ(searchSugEntity2.LIZ());
                trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(i5));
                trendingWordsClickMobEvent.LLFZ(specialType);
                trendingWordsClickMobEvent.LLIIIL(tagText);
                trendingWordsClickMobEvent.LLF(SugGoodsKt.LIZLLL(searchSugEntity2));
                trendingWordsClickMobEvent.LL(GoodsType.LIZ(searchSugEntity2));
                trendingWordsClickMobEvent.LJLLLLLL(id);
                trendingWordsClickMobEvent.LJJLIIIJLLLLLLLZ(c1165300gJx.h.getPoiId());
                trendingWordsClickMobEvent.LJJL(searchSugEntity2.LIZJ());
                trendingWordsClickMobEvent.appendExtraParams(searchSugEntity2.LIZIZ());
                TrendingWordsClickMobEvent trendingWordsClickMobEvent2 = trendingWordsClickMobEvent;
                trendingWordsClickMobEvent2.LJJLJLI(C1165310gJy.LIZJ(searchSugEntity2));
                trendingWordsClickMobEvent2.LJJLIL(C1165310gJy.LIZLLL(searchSugEntity2));
                trendingWordsClickMobEvent2.LJJLJ(C1165310gJy.LJ(searchSugEntity2));
                trendingWordsClickMobEvent2.LJLJL(VideoInfoExtraHelper.LIZ(c1165300gJx.h));
                trendingWordsClickMobEvent2.LLD(3);
                trendingWordsClickMobEvent2.LJLLL(str4);
                SearchEnterParam searchEnterParam = c1165300gJx.h;
                if (searchEnterParam != null) {
                    previousPage = searchEnterParam.getPreviousPage();
                }
                trendingWordsClickMobEvent2.LJJJ(previousPage);
                trendingWordsClickMobEvent2.LLIIIJ("0");
                C1IUN c1iun = C1IUN.LIZJ;
                trendingWordsClickMobEvent2.LJLLI(c1iun.LLLLZI().getGoldTypeMobParam("search"));
                trendingWordsClickMobEvent2.LJLJLLL();
                trendingWordsClickMobEvent2.LLIFFJFJJ(C1165310gJy.LJI(searchSugEntity2, c1165300gJx.h));
                trendingWordsClickMobEvent2.LJLZ(C1165310gJy.LJFF(searchSugEntity2));
                trendingWordsClickMobEvent2.LLII(C1165310gJy.LJII(searchSugEntity2));
                String searchSessionId = c1iun.getSearchSessionId();
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                trendingWordsClickMobEvent2.LJ("search_session_id", searchSessionId, c8398039t);
                trendingWordsClickMobEvent2.LJ("session_id", C1166260gLV.LIZ(), c8398039t);
                trendingWordsClickMobEvent2.post();
                InterfaceC1164620gIr interfaceC1164620gIr = c1165300gJx.d;
                if (interfaceC1164620gIr == null) {
                    return;
                }
                interfaceC1164620gIr.qK(i5, searchSugEntity2, str3);
            }
        });
        TimonTransmit.android_view_View_post(this.itemView, new ARunnableS40S0201000_26(i2, this, searchSugEntity, 2));
        if (this.c.getVisibility() != 0) {
            this.c.setVisibility(0);
        }
        C1165320gJz c1165320gJz = this.g;
        c1165320gJz.getClass();
        if (searchNewDesignEraAB.enable()) {
            c1165320gJz.LIZIZ.setImageResource(R.drawable.__res_0x7f085655);
        } else {
            c1165320gJz.LIZIZ.setImageResource(R.drawable.__res_0x7f0854ba);
        }
        Iterator<AbstractC1165810gKm> it = c1165320gJz.LJ.iterator();
        while (it.hasNext()) {
            it.next().LIZ.setVisibility(8);
        }
        c1165320gJz.LJFF.LIZ.setVisibility(8);
        Iterator<AbstractC1165810gKm> it2 = c1165320gJz.LJ.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            AbstractC1165810gKm next = it2.next();
            if (next.LIZIZ(searchSugEntity)) {
                next.LIZJ(searchSugEntity);
                break;
            }
        }
        ECSearchSugGuideRobotIcon eCSearchSugGuideRobotIcon = c1165320gJz.LJFF;
        if (eCSearchSugGuideRobotIcon.LIZIZ(searchSugEntity)) {
            eCSearchSugGuideRobotIcon.LIZJ(searchSugEntity);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a7l);
        SearchNewDesignEraAB searchNewDesignEraAB2 = SearchNewDesignEraAB.INSTANCE;
        if (searchNewDesignEraAB2.enable() && !C208000kN.LIZ()) {
            i3 = 8;
        } else {
            i3 = 0;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i3);
        if (searchNewDesignEraAB2.enable() && C208000kN.LIZ()) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            int iDip2Px = (int) UIUtils.dip2Px(this.itemView.getContext(), 20.0f);
            marginLayoutParams.setMarginStart(iDip2Px);
            marginLayoutParams.setMarginEnd(iDip2Px);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F1F1F2"));
        }
        EcSugCompletionView ecSugCompletionView = this.c;
        if (searchNewDesignEraAB2.enable()) {
            i4 = 8;
        }
        ecSugCompletionView.setVisibility(i4);
        TextView textView = this.b;
        if (searchNewDesignEraAB2.enable()) {
            f = 15.0f;
        } else {
            f = 16.0f;
        }
        textView.setTextSize(2, f);
    }
}
