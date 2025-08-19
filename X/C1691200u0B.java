package X;

import Y.AObjectS170S0100000_33;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUnitType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonClickType;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u0B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691200u0B extends AbstractC1691150u06 {
    public C1681230tk6 e;
    public final Set<InterfaceC1691210u0C> f;
    public final AObjectS170S0100000_33 g;

    public final void LJ() {
        NextLiveData<C1693640u47> nextLiveData;
        NextLiveData<C1693640u47> nextLiveData2;
        C1681230tk6 c1681230tk6 = this.e;
        if (c1681230tk6 != null && (nextLiveData2 = c1681230tk6.e) != null) {
            nextLiveData2.removeObserver(this.g);
        }
        C1681230tk6 c1681230tk62 = this.e;
        if (c1681230tk62 != null && (nextLiveData = c1681230tk62.d) != null) {
            nextLiveData.removeObserver(this.g);
        }
        this.e = null;
        this.f.clear();
        this.b = null;
        this.c = null;
        this.d = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1691200u0B(IFeedBottomBtnAbility feedBottomActionAbility) {
        super(feedBottomActionAbility);
        Intrinsics.checkNotNullParameter(feedBottomActionAbility, "feedBottomActionAbility");
        this.f = new LinkedHashSet();
        this.g = new AObjectS170S0100000_33(this, 316);
    }

    public final void LIZLLL(C1691350u0Q buttonInfo) {
        FeedParam feedParamLJJ;
        String eventType;
        String eventType2;
        FeedParam feedParamLJJ2;
        FeedParam feedParamLJJ3;
        Intrinsics.checkNotNullParameter(buttonInfo, "buttonInfo");
        Aweme aweme = this.b;
        VideoItemParams videoItemParams = this.c;
        String string = null;
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        C03O8 c03o8LJIIJ = C1691380u0T.LJIIJ(aweme, feedParamLJJ, false, buttonInfo, "SeriesVipBottomActionAbility", null, 32);
        VideoItemParams videoItemParams2 = this.c;
        if (videoItemParams2 != null && (feedParamLJJ3 = videoItemParams2.LJJ()) != null) {
            eventType = feedParamLJJ3.getEventType();
        } else {
            eventType = null;
        }
        C1697090u9g.LJIILJJIL(eventType, "ce_vmembercontent_button_show", c03o8LJIIJ.LIZIZ(), this.b, null);
        VideoItemParams videoItemParams3 = this.c;
        if (videoItemParams3 != null && (feedParamLJJ2 = videoItemParams3.LJJ()) != null) {
            eventType2 = feedParamLJJ2.getEventType();
        } else {
            eventType2 = null;
        }
        Map<String, String> mapLIZIZ = c03o8LJIIJ.LIZIZ();
        Aweme aweme2 = this.b;
        LifecycleOwner lifecycleOwnerLIZ = LIZ();
        if (lifecycleOwnerLIZ != null) {
            string = Integer.valueOf(lifecycleOwnerLIZ.hashCode()).toString();
        }
        C1690790tzW.LIZIZ(aweme2, eventType2, "ce_vmembercontent_button_show_once", string, mapLIZIZ);
    }

    public final void LIZJ(C1691350u0Q buttonInfo, BtnUnitType btnUnitType) {
        FeedParam feedParamLJJ;
        FeedParam feedParamLJJ2;
        String aid;
        FeedParam feedParamLJJ3;
        Intrinsics.checkNotNullParameter(buttonInfo, "buttonInfo");
        Intrinsics.checkNotNullParameter(btnUnitType, "btnUnitType");
        Aweme aweme = this.b;
        VideoItemParams videoItemParams = this.c;
        String eventType = null;
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        C03O8 c03o8LJIIJ = C1691380u0T.LJIIJ(aweme, feedParamLJJ, false, buttonInfo, "SeriesVipBottomActionAbility", null, 32);
        Aweme aweme2 = this.b;
        VideoItemParams videoItemParams2 = this.c;
        if (videoItemParams2 != null) {
            feedParamLJJ2 = videoItemParams2.LJJ();
        } else {
            feedParamLJJ2 = null;
        }
        C03O8 c03o8LIZIZ = C1691380u0T.LIZIZ(64, aweme2, feedParamLJJ2, CeButtonClickType.CLICK, buttonInfo, null, "SeriesVipBottomActionAbility", false);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(c03o8LIZIZ.LIZIZ());
        linkedHashMap.putAll(c03o8LJIIJ.LIZIZ());
        Aweme aweme3 = this.b;
        if (aweme3 == null || (aid = aweme3.getAid()) == null) {
            aid = "";
        }
        linkedHashMap.put("ce_item_id", aid);
        VideoItemParams videoItemParams3 = this.c;
        if (videoItemParams3 != null && (feedParamLJJ3 = videoItemParams3.LJJ()) != null) {
            eventType = feedParamLJJ3.getEventType();
        }
        C1697090u9g.LJIILJJIL(eventType, "ce_vmembercontent_button_click", c03o8LJIIJ.LIZIZ(), this.b, null);
        this.a.LIZJ(false, btnUnitType, linkedHashMap);
    }

    public final void LJIIIIZZ(String str, CePaidEntrance paidEntrance) {
        FeedParam feedParamLJJ;
        String str2;
        FragmentActivity fragmentActivityActivity;
        String eventType;
        FeedParam feedParamLJJ2;
        Intrinsics.checkNotNullParameter(paidEntrance, "paidEntrance");
        if (str != null) {
            Aweme aweme = this.b;
            VideoItemParams videoItemParams = this.c;
            if (videoItemParams != null) {
                feedParamLJJ = videoItemParams.LJJ();
            } else {
                feedParamLJJ = null;
            }
            Map<String, String> mapLIZIZ = C1691380u0T.LJI(aweme, feedParamLJJ, false, "SeriesVipBottomActionAbility", null, 16).LIZIZ();
            mapLIZIZ.put("ce_paid_entrance", paidEntrance.getValue());
            if (C1690800tzX.LIZ(this.b)) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            mapLIZIZ.put("has_ad_lock", str2);
            mapLIZIZ.remove("product_id");
            QContext qContext = this.d;
            if (qContext != null) {
                fragmentActivityActivity = qContext.activity();
            } else {
                fragmentActivityActivity = null;
            }
            HashMap map = new HashMap(mapLIZIZ);
            Pair[] pairArr = new Pair[2];
            VideoItemParams videoItemParams2 = this.c;
            String str3 = "";
            if (videoItemParams2 == null || (feedParamLJJ2 = videoItemParams2.LJJ()) == null || (eventType = feedParamLJJ2.getEventType()) == null) {
                eventType = "";
            }
            pairArr[0] = TuplesKt.to("enter_from", eventType);
            String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(this.b));
            if (strLIZIZ != null) {
                str3 = strLIZIZ;
            }
            pairArr[1] = TuplesKt.to("logid", str3);
            C1694440u5P.LIZJ(fragmentActivityActivity, str, map, MapsKt__MapsKt.hashMapOf(pairArr), this.b, null, null);
        }
    }

    @Override // X.AbstractC1691150u06
    public final void LIZIZ(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
        C1681230tk6 c1681230tk6;
        NextLiveData<C1693640u47> nextLiveData;
        NextLiveData<C1693640u47> nextLiveData2;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.LIZIZ(qContext, videoItemParams, aweme);
        if (Intrinsics.areEqual(videoItemParams.mFeedContext.getFeedParamP().getEventType(), "playlet")) {
            c1681230tk6 = (C1681230tk6) ViewModelProviders.of(qContext.activity()).get(C1691240u0F.class);
        } else if (Intrinsics.areEqual(videoItemParams.mFeedContext.getFeedParamP().getEventType(), "compilation_play")) {
            c1681230tk6 = (C1681230tk6) ViewModelProviders.of(qContext.activity()).get(C1691470u0c.class);
        } else {
            c1681230tk6 = (C1681230tk6) ViewModelProviders.of(qContext.activity()).get(C1681250tk8.class);
        }
        this.e = c1681230tk6;
        if (c1681230tk6 != null && (nextLiveData2 = c1681230tk6.d) != null) {
            nextLiveData2.observeForever(this.g, false);
        }
        C1681230tk6 c1681230tk62 = this.e;
        if (c1681230tk62 != null && (nextLiveData = c1681230tk62.e) != null) {
            nextLiveData.observeForever(this.g, false);
        }
        this.f.clear();
    }
}
