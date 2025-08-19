package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.service.SendTrackServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.114o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194839114o implements InterfaceC19407610pb {
    public boolean a;
    public AwemeRawAd b;

    @Override // X.InterfaceC19407610pb
    public final /* synthetic */ boolean LJIIIIZZ() {
        return false;
    }

    @Override // X.InterfaceC19407610pb
    public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        Object objCreateFailure;
        JSONObject jSONObject;
        AwemeRawAd awemeRawAd;
        String strOptString;
        Integer numValueOf;
        String strOptString2 = null;
        if (iProfileCardEntryView == null) {
            return null;
        }
        final CardEntry cardEntry = c19408410pj.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(cardEntry, "getCardEntry(...)");
        String str = cardEntry.cardData;
        if (str != null) {
            try {
                objCreateFailure = new JSONObject(str);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.car1.sta73", "incarent1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            jSONObject = (JSONObject) objCreateFailure;
        } else {
            jSONObject = null;
        }
        String str2 = cardEntry.title;
        if (str2 != null && str2.length() != 0) {
            iProfileCardEntryView.LIZJ(c19408410pj);
            if (((TiktokSkinHelper.isNightMode() && cardEntry.iconDark == null) || (!TiktokSkinHelper.isNightMode() && cardEntry.iconLight == null)) && jSONObject != null && (numValueOf = Integer.valueOf(jSONObject.optInt("type", 1))) != null) {
                if (numValueOf.intValue() == 1) {
                    iProfileCardEntryView.setImageResource(R.drawable.__res_0x7f085082);
                } else if (numValueOf.intValue() == 2) {
                    iProfileCardEntryView.setImageResource(R.drawable.__res_0x7f085081);
                } else if (numValueOf.intValue() == 3) {
                    iProfileCardEntryView.setImageResource(R.drawable.__res_0x7f085080);
                }
            }
        } else {
            iProfileCardEntryView.setVisibility(8);
        }
        this.a = false;
        if (jSONObject != null && (strOptString = jSONObject.optString("raw_ad_data")) != null && strOptString.length() != 0) {
            Gson gson = new Gson();
            if (jSONObject != null) {
                strOptString2 = jSONObject.optString("raw_ad_data");
            }
            awemeRawAd = (AwemeRawAd) GsonProtectorUtils.fromJson(gson, strOptString2, AwemeRawAd.class);
        } else {
            awemeRawAd = new AwemeRawAd();
        }
        this.b = awemeRawAd;
        return new InterfaceC19408910po() { // from class: X.19A6
            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj2, CardReportEvent cardReportEvent) {
                return null;
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJ(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJI(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) {
            }

            @Override // X.InterfaceC19408910po
            public final void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
                C194839114o c194839114o = this;
                c194839114o.b = null;
                c194839114o.a = false;
            }

            @Override // X.InterfaceC19408910po
            public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                iProfileCardEntryView2.LIZJ(c19408410pj2);
            }

            @Override // X.InterfaceC19408910po
            public final void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z) {
                if (z && !this.a && iProfileCardEntryView2 != null && iProfileCardEntryView2.getVisibility() == 0) {
                    C194839114o c194839114o = this;
                    c194839114o.a = true;
                    AwemeRawAd awemeRawAd2 = c194839114o.b;
                    if (awemeRawAd2 != null && awemeRawAd2.getCreativeId() != null && 1 != 0) {
                        C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
                        c19810812WhLIZ.LIZ = "starpage_ad";
                        c19810812WhLIZ.LIZIZ = "show";
                        c19810812WhLIZ.LIZJ(awemeRawAd2.getCreativeId());
                        c19810812WhLIZ.LJIIIZ("title_link");
                        c19810812WhLIZ.LJIIIIZZ(awemeRawAd2.getLogExtra());
                        c19810812WhLIZ.LJIIJ(null);
                        ISendTrackService iSendTrackServiceLJIIIIZZ = C21400218iD.LJIIIIZZ();
                        UrlModel trackUrlList = awemeRawAd2.getTrackUrlList();
                        Long creativeId = awemeRawAd2.getCreativeId();
                        Intrinsics.checkNotNull(creativeId);
                        SendTrackServiceImpl sendTrackServiceImpl = (SendTrackServiceImpl) iSendTrackServiceLJIIIIZZ;
                        sendTrackServiceImpl.LJFF(trackUrlList, awemeRawAd2.getLogExtra(), creativeId.longValue());
                    }
                }
            }

            @Override // X.InterfaceC19408910po
            public final boolean LJFF(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, FragmentActivity fragmentActivity2) {
                if (c19408410pj2 == null || iProfileCardEntryView2 == null) {
                    return false;
                }
                C1554270qRK c1554270qRK = new C1554270qRK();
                c1554270qRK.LJIJ(cardEntry.gotoUrl);
                C1554520qRj c1554520qRj = c1554270qRK.LIZ;
                ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LJIIJJI(c1554520qRj, iProfileCardEntryView2.getContext()).execute();
                HashMap map = new HashMap(3);
                if (C10W6.LJIL(c19408410pj2.LIZJ)) {
                    map.put("enter_from", "personal_homepage");
                } else {
                    map.put("enter_from", "others_homepage");
                }
                map.put("link_type", "star_activity");
                String uid = c19408410pj2.LIZJ.getUid();
                if (uid == null) {
                    uid = "";
                }
                map.put("author_id", uid);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_link", map, "com.ss.android.ugc.aweme.profile.cardentry.StarActivityCardEntryService", "com.ss.android.ugc.aweme.profile.cardentry.StarActivityCardEntryService$initCardEntry$1", "onCardClick", "(Lcom/ss/android/ugc/aweme/profile/cardentry/ProfileCardEventParams;Lcom/ss/android/ugc/aweme/profile/cardentry/IProfileCardEntryView;Landroidx/fragment/app/FragmentActivity;)Z", "0");
                AwemeRawAd awemeRawAd2 = this.b;
                if (awemeRawAd2 != null && awemeRawAd2.getCreativeId() != null) {
                    C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
                    c19810812WhLIZ.LIZ = "starpage_ad";
                    c19810812WhLIZ.LIZIZ = "click";
                    c19810812WhLIZ.LIZJ(awemeRawAd2.getCreativeId());
                    c19810812WhLIZ.LJIIIZ("title_link");
                    c19810812WhLIZ.LJIIIIZZ(awemeRawAd2.getLogExtra());
                    c19810812WhLIZ.LJIIJ(iProfileCardEntryView2.getContext());
                    ISendTrackService iSendTrackServiceLJIIIIZZ = C21400218iD.LJIIIIZZ();
                    UrlModel trackUrlList = awemeRawAd2.getTrackUrlList();
                    Long creativeId = awemeRawAd2.getCreativeId();
                    Intrinsics.checkNotNull(creativeId);
                    SendTrackServiceImpl sendTrackServiceImpl = (SendTrackServiceImpl) iSendTrackServiceLJIIIIZZ;
                    sendTrackServiceImpl.LJ(trackUrlList, awemeRawAd2.getLogExtra(), creativeId.longValue());
                }
                return true;
            }
        };
    }
}
