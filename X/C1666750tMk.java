package X;

import Y.AObjectS157S0300000_33;
import Y.AObjectS28S0000000_19;
import Y.AObjectS338S0200000_33;
import Y.AObjectS501S0100000_21;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.poi.PoiDouLandlordInfoStruct;
import com.ss.android.ugc.aweme.feed.play.FeedPlayCommercialPresenter_ViewBinding;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tMk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1666750tMk extends AbstractC1656950t6w {
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f3602m;
    public RunnableC1670410tSe n;
    public String o;
    public long p;

    @Override // X.AbstractC1656950t6w
    public final long Z() {
        return 66567L;
    }

    @Override // X.AbstractC1656950t6w, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.AbstractC1656950t6w, X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
    }

    @Override // X.AbstractC1656950t6w
    public final void d0() {
        new FeedPlayCommercialPresenter_ViewBinding(this, this.view);
        super.d0();
    }

    @Override // X.AbstractC1656950t6w, X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
    }

    public C1666750tMk(Fragment fragment) {
        super(fragment);
        this.o = "";
    }

    @Override // X.AbstractC1656950t6w
    public final void x0(VideoItemParams videoItemParams, FeedResumeParam feedResumeParam) {
        C978530bSi c978530bSi = C978530bSi.LIZ;
        AObjectS157S0300000_33 aObjectS157S0300000_33 = new AObjectS157S0300000_33(this, videoItemParams, feedResumeParam, 5);
        c978530bSi.getClass();
        C978530bSi.LIZJ(aObjectS157S0300000_33);
    }

    @Override // X.AbstractC1656950t6w
    public final void k0(FeedPlayCompletedParam feedPlayCompletedParam, VideoItemParams videoItemParams) {
        C978530bSi c978530bSi = C978530bSi.LIZ;
        AObjectS501S0100000_21 aObjectS501S0100000_21 = new AObjectS501S0100000_21(videoItemParams, 6);
        c978530bSi.getClass();
        C978530bSi.LIZJ(aObjectS501S0100000_21);
        if (C21621719cq.LJJII(videoItemParams.LJIILJJIL())) {
            C978530bSi.LIZJ(new AObjectS157S0300000_33(this, videoItemParams, feedPlayCompletedParam, 4));
            if (!feedPlayCompletedParam.LIZJ() && !feedPlayCompletedParam.LJIIIZ()) {
                C1666760tMl c1666760tMl = new C1666760tMl(this, videoItemParams, feedPlayCompletedParam.LIZLLL(), 2, false);
                c978530bSi.getClass();
                C978530bSi.LIZJ(c1666760tMl);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1656950t6w
    public final void w0(VideoItemParams videoItemParams, FeedResumePlayParam feedResumePlayParam) {
        if (C1670170tSG.LIZJ(this.qContext.activity(), feedResumePlayParam.getId(), C1654720t3L.LIZ((Boolean) this.e.u.getValue())) && videoItemParams.getAweme() != null) {
            C978530bSi c978530bSi = C978530bSi.LIZ;
            AObjectS338S0200000_33 aObjectS338S0200000_33 = new AObjectS338S0200000_33(videoItemParams, this, 9);
            c978530bSi.getClass();
            C978530bSi.LIZJ(aObjectS338S0200000_33);
            TextUtils.equals(videoItemParams.getEventType(), "general_search");
        }
        videoItemParams.getClass();
    }

    @Override // X.AbstractC1656950t6w
    public final void u0(VideoItemParams videoItemParams, FeedFirstFrameParam feedFirstFrameParam) {
        PoiStruct poiStruct;
        PoiDouLandlordInfoStruct douLandlordInfo;
        String str;
        super.u0(videoItemParams, feedFirstFrameParam);
        C978530bSi c978530bSi = C978530bSi.LIZ;
        AObjectS338S0200000_33 aObjectS338S0200000_33 = new AObjectS338S0200000_33(videoItemParams, this, 10);
        c978530bSi.getClass();
        C978530bSi.LIZJ(aObjectS338S0200000_33);
        if ("poi_page".equals(videoItemParams.getEventType())) {
            User curUser = AccountProxyService.userService().getCurUser();
            Aweme aweme = videoItemParams.getAweme();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.view, R.id.share_container);
            FragmentActivity fragmentActivityActivity = this.qContext.activity();
            if (curUser != null && aweme != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && fragmentActivityActivity != null && (poiStruct = aweme.getPoiStruct()) != null && (douLandlordInfo = poiStruct.getDouLandlordInfo()) != null && douLandlordInfo.isOpenDouPlusAward() && Intrinsics.areEqual(curUser.getSecUid(), aweme.getSecAuthorUid())) {
                String aid = aweme.getAid();
                C1666770tMm c1666770tMm = new Object() { // from class: X.0tMm
                };
                if (aid == null) {
                    str = "";
                } else {
                    str = aid;
                }
                c1666770tMm.getClass();
                Keva repo = Keva.getRepo("poi_dou_landlord_dou_plus_tips");
                Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
                long j = repo.getLong(str, 0L);
                if (j == 0) {
                    View view = LayoutInflater.from(fragmentActivityActivity).inflate(R.layout.__res_0x7f0d0996, (ViewGroup) null);
                    C1668590tPi c1668590tPi = new C1668590tPi(fragmentActivityActivity);
                    c1668590tPi.LJIIIIZZ = false;
                    Intrinsics.checkNotNull(view);
                    Intrinsics.checkNotNullParameter(view, "view");
                    c1668590tPi.LJIIIZ = view;
                    c1668590tPi.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityActivity, R.color.__res_0x7f0601d2);
                    c1668590tPi.LJII = 5000L;
                    c1668590tPi.LJI = (int) UIUtils.dip2Px(fragmentActivityActivity, 2.0f);
                    c1668590tPi.LJ = false;
                    c1668590tPi.LJIJI = true;
                    new C10XR(c1668590tPi).LJIILIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 3, true);
                    if (aid == null) {
                        aid = "";
                    }
                    Keva repo2 = Keva.getRepo("poi_dou_landlord_dou_plus_tips");
                    Intrinsics.checkNotNullExpressionValue(repo2, "getRepo(...)");
                    repo2.storeLong(aid, System.currentTimeMillis());
                    return;
                }
                if (System.currentTimeMillis() - j <= 604800000) {
                    return;
                }
                Keva repo3 = Keva.getRepo("poi_dou_landlord_dou_plus_tips");
                Intrinsics.checkNotNullExpressionValue(repo3, "getRepo(...)");
                repo3.erase(aid);
            }
        }
    }

    @Override // X.AbstractC1656950t6w
    public final void v0(VideoItemParams videoItemParams, FeedPlayReadyParam feedPlayReadyParam) {
        boolean z;
        String strOptString;
        int iIntValue;
        if (!C21621719cq.LJIL(videoItemParams.LJJJIL()) || AggregatedPlayerRefactorExperiment.LIZIZ(videoItemParams.LJJJIL())) {
            SplashAdServices.LJII().LIZ(this.qContext.context(), videoItemParams.getAweme());
            int i = 1;
            char c = 1;
            if (videoItemParams.getAweme() != null && videoItemParams.getAweme().isAd()) {
                z = true;
            } else {
                z = false;
            }
            C978530bSi c978530bSi = C978530bSi.LIZ;
            AObjectS28S0000000_19 aObjectS28S0000000_19 = new AObjectS28S0000000_19(z, 15);
            c978530bSi.getClass();
            C978530bSi.LIZJ(aObjectS28S0000000_19);
            if (!Y(videoItemParams) && isViewValid() && C21621719cq.LJJII(videoItemParams.LJIILJJIL())) {
                if (feedPlayReadyParam != null) {
                    if (feedPlayReadyParam.LIZJ() == null) {
                        iIntValue = 0;
                    } else {
                        iIntValue = feedPlayReadyParam.LIZJ().intValue();
                    }
                    C1666760tMl c1666760tMl = new C1666760tMl(this, videoItemParams, iIntValue, i, c == true ? 1 : 0);
                    c978530bSi.getClass();
                    C978530bSi.LIZJ(c1666760tMl);
                }
                if (videoItemParams.getAweme() != null && feedPlayReadyParam != null && videoItemParams.getAweme().isAd()) {
                    JSONObject jSONObjectLJFF = feedPlayReadyParam.LJFF();
                    String str = "";
                    if (jSONObjectLJFF == null) {
                        strOptString = "";
                    } else {
                        strOptString = jSONObjectLJFF.optString("request_id");
                    }
                    String aid = videoItemParams.getAweme().getAid();
                    if (aid != null) {
                        str = aid;
                    }
                    MobClick mobClickObtain = MobClick.obtain();
                    mobClickObtain.setEventName("ad_play");
                    mobClickObtain.setExtValueString(str);
                    EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
                    eventJsonBuilder.addValuePair("request_id", strOptString);
                    mobClickObtain.setJsonObject(eventJsonBuilder.build());
                    MobClickHelper.onEvent(mobClickObtain);
                }
                AObjectS338S0200000_33 aObjectS338S0200000_33 = new AObjectS338S0200000_33(videoItemParams, this, 9);
                c978530bSi.getClass();
                C978530bSi.LIZJ(aObjectS338S0200000_33);
            }
        }
    }
}
