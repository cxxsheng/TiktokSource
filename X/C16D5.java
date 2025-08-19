package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedResStruct;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.16D5, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16D5 extends RelativeLayout {
    public Map<Integer, View> a;
    public boolean b;
    public Aweme c;
    public Function0<Unit> d;
    public PoiFeedParam e;
    public C16DD f;
    public String g;

    public final Function0<Unit> getClickFuc() {
        return this.d;
    }

    public final String getEnterFrom() {
        return this.g;
    }

    public final Aweme getMCurAweme() {
        return this.c;
    }

    public final PoiFeedParam getPoiFeedParam() {
        return this.e;
    }

    public final C16DD getPoiInnerListConfig() {
        return this.f;
    }

    public final Map<String, String> getMobDouDiscountParams() {
        PoiRankFeedResStruct poiRankFeedResStruct;
        String aid;
        String authorUid;
        String str;
        String code;
        Integer mTradeRelatedFoodTextId;
        String city;
        String str2;
        String awemeId;
        String str3;
        String rankTab;
        String rankGenre;
        String detailRank;
        Integer numValueOf;
        String ipName;
        PoiStruct poiStruct;
        PoiStruct poiStruct2;
        PoiBackendType poiBackendType;
        PoiStruct poiStruct3;
        C16DD c16dd = this.f;
        String ipTheme = null;
        if (c16dd != null) {
            poiRankFeedResStruct = c16dd.LJ;
        } else {
            poiRankFeedResStruct = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.g);
        Aweme aweme = this.c;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.c;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", authorUid);
        Aweme aweme3 = this.c;
        if (aweme3 != null && (poiStruct3 = aweme3.getPoiStruct()) != null) {
            str = poiStruct3.poiId;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str);
        Aweme aweme4 = this.c;
        if (aweme4 == null || (poiStruct2 = aweme4.getPoiStruct()) == null || (poiBackendType = poiStruct2.poiBackendType) == null || (code = poiBackendType.getCode()) == null) {
            code = "";
        }
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", code);
        PoiFeedParam poiFeedParam = this.e;
        if (poiFeedParam != null) {
            mTradeRelatedFoodTextId = poiFeedParam.getMTradeRelatedFoodTextId();
        } else {
            mTradeRelatedFoodTextId = null;
        }
        eventMapBuilderNewBuilder.appendParam("text_id", mTradeRelatedFoodTextId);
        Aweme aweme5 = this.c;
        if (aweme5 != null && (poiStruct = aweme5.getPoiStruct()) != null) {
            city = poiStruct.getCity();
        } else {
            city = null;
        }
        if (StringsKt__StringsJVMKt.equals(city, C1006140cBF.LIZJ(), true)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str2);
        PoiFeedParam poiFeedParam2 = this.e;
        if (poiFeedParam2 != null) {
            awemeId = poiFeedParam2.getAwemeId();
        } else {
            awemeId = null;
        }
        eventMapBuilderNewBuilder.appendParam("outer_group_id", awemeId);
        C16DD c16dd2 = this.f;
        if (c16dd2 != null) {
            str3 = c16dd2.LIZLLL;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("rank_code", str3);
        if (poiRankFeedResStruct != null) {
            rankTab = poiRankFeedResStruct.getRankTab();
        } else {
            rankTab = null;
        }
        eventMapBuilderNewBuilder.appendParam("tab", rankTab);
        if (poiRankFeedResStruct != null) {
            rankGenre = poiRankFeedResStruct.getRankGenre();
        } else {
            rankGenre = null;
        }
        eventMapBuilderNewBuilder.appendParam("genre", rankGenre);
        if (poiRankFeedResStruct != null) {
            detailRank = poiRankFeedResStruct.getDetailRank();
        } else {
            detailRank = null;
        }
        eventMapBuilderNewBuilder.appendParam("detail_rank", detailRank);
        C16D0 c16d0 = PoiRankFeedResStruct.Companion;
        if (poiRankFeedResStruct != null) {
            numValueOf = Integer.valueOf(poiRankFeedResStruct.getRankType());
        } else {
            numValueOf = null;
        }
        c16d0.getClass();
        eventMapBuilderNewBuilder.appendParam("leaderboard_type", C16D0.LIZ(numValueOf));
        if (poiRankFeedResStruct != null) {
            ipName = poiRankFeedResStruct.getIpName();
        } else {
            ipName = null;
        }
        eventMapBuilderNewBuilder.appendParam("ip_name", ipName);
        if (poiRankFeedResStruct != null) {
            ipTheme = poiRankFeedResStruct.getIpTheme();
        }
        eventMapBuilderNewBuilder.appendParam("ip_theme", ipTheme);
        eventMapBuilderNewBuilder.appendParam("bar_name", "life_leaderboard");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    public final void setClickFuc(Function0<Unit> function0) {
        this.d = function0;
    }

    public final void setMCurAweme(Aweme aweme) {
        this.c = aweme;
    }

    public final void setPoiFeedParam(PoiFeedParam poiFeedParam) {
        this.e = poiFeedParam;
    }

    public final void setPoiInnerListConfig(C16DD c16dd) {
        this.f = c16dd;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.g = str;
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.con4.ra.ui.bot.BottomPoiRankDouWidget", "com_ss_android_ugc_aweme_poi_content_rank_ui_bottom_BottomPoiRankDouWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(C16DD poiInnerListConfig) {
        UrlModel rankBarIconUrl;
        Intrinsics.checkNotNullParameter(poiInnerListConfig, "poiInnerListConfig");
        this.f = poiInnerListConfig;
        if (this.b && C041T.LIZ(poiInnerListConfig.LIZLLL)) {
            C1002310c54.LIZJ("bottom_bar_show", getMobDouDiscountParams());
            this.b = false;
        }
        ((TextView) LIZ(R.id.vda)).setText(poiInnerListConfig.LIZJ);
        PoiRankFeedResStruct poiRankFeedResStruct = poiInnerListConfig.LJ;
        SmartImageView smartImageView = (SmartImageView) LIZ(R.id.vc6);
        if (smartImageView != null && poiRankFeedResStruct != null && (rankBarIconUrl = poiRankFeedResStruct.getRankBarIconUrl()) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(rankBarIconUrl));
            lightenImageRequestBuilderLoad.callerId("BottomPoiRankDouWidget");
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
            ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
            layoutParams.width = DimensUtilKt.getDp(Integer.valueOf(poiRankFeedResStruct.getRankBarIconWidth()));
            layoutParams.height = DimensUtilKt.getDp(Integer.valueOf(poiRankFeedResStruct.getRankBarIconHeight()));
            smartImageView.requestLayout();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16D5(Context context, FeedParam feedParam) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = true;
        this.e = feedParam != null ? feedParam.getPoiFeedParam() : null;
        this.g = "poi_video";
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d28f2, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new DebounceOnClickListener() { // from class: X.16DA
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                C1002310c54.LIZJ("bottom_bar_click", this.a.getMobDouDiscountParams());
                Function0<Unit> clickFuc = this.a.getClickFuc();
                if (clickFuc != null) {
                    clickFuc.invoke();
                }
            }
        });
    }
}
