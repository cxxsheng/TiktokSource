package Y;

import X.AnonymousClass0946;
import X.C0XNL;
import X.C1689110two;
import X.C1689120twp;
import X.C1691380u0T;
import X.C1691440u0Z;
import X.C1692800u2l;
import X.C1694470u5S;
import X.C1694610u5g;
import X.C1695730u7U;
import X.C16EO;
import X.C1972707hK;
import X.C2384121IEl;
import X.C850490XHw;
import X.C882420Ycn;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.LandscapeClickPaymentReturnFeedData;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.EpisodePanelPayPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.ml.video.panel.model.AlbumQModel;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.PayBtnPresenter;
import com.ss.android.ugc.aweme.payment.IsShowLimitedFreeNotice;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.PreviewConfig;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class ACListenerS1S0600000_33 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS1S0600000_33 aCListenerS1S0600000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS1S0600000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0600000_33.class.getName());
            LIZ$0(aCListenerS1S0600000_33, view);
        }
    }

    public static final void onClick$1(ACListenerS1S0600000_33 aCListenerS1S0600000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS1S0600000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0600000_33.class.getName());
            LIZ$1(aCListenerS1S0600000_33, view);
        }
    }

    public static void LIZ$0(ACListenerS1S0600000_33 aCListenerS1S0600000_33, View view) {
        String str;
        String aid;
        Integer numValueOf;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        String playletFromGroupId;
        String playSlideMethod;
        String aid2;
        Aweme aweme4;
        Aweme aweme5;
        Aweme aweme6;
        Aweme aweme7;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0600000_33.l0)) {
            if (((AnonymousClass0946) aCListenerS1S0600000_33.l1) != null) {
                C1689120twp.LIZIZ(((EpisodePanelPayPresenter) aCListenerS1S0600000_33.l3).LLLIILIL().g1, (Aweme) aCListenerS1S0600000_33.l4, (HashMap) aCListenerS1S0600000_33.l2);
                String str2 = ((AnonymousClass0946) aCListenerS1S0600000_33.l1).LIZLLL;
                if (StringUtilsKt.isNonNullOrEmpty(str2)) {
                    LandscapeActivityVM landscapeActivityVMLLJZ = ((EpisodePanelPayPresenter) aCListenerS1S0600000_33.l3).LLJZ();
                    LandscapeClickPaymentReturnFeedData landscapeClickPaymentReturnFeedData = new LandscapeClickPaymentReturnFeedData();
                    landscapeClickPaymentReturnFeedData.setLandscapeClickLongVideoVipReturnFeed(true);
                    landscapeClickPaymentReturnFeedData.setLongVideoVipSchema(str2);
                    LandscapeFeedItem landscapeFeedItem = ((EpisodePanelPayPresenter) aCListenerS1S0600000_33.l3).l;
                    if (landscapeFeedItem != null) {
                        aweme3 = landscapeFeedItem.getAweme();
                    } else {
                        aweme3 = null;
                    }
                    String str3 = ((EpisodePanelPayPresenter) aCListenerS1S0600000_33.l3).LLJZ().g1;
                    String str4 = ((EpisodePanelPayPresenter) aCListenerS1S0600000_33.l3).LLJZ().p1;
                    LandscapeFeedItem landscapeFeedItem2 = ((EpisodePanelPayPresenter) aCListenerS1S0600000_33.l3).l;
                    String strLJIIZILJ = "";
                    if ((landscapeFeedItem2 == null || (aweme7 = landscapeFeedItem2.getAweme()) == null || (playletFromGroupId = aweme7.getPlayletFromGroupId()) == null) && (playletFromGroupId = ((EpisodePanelPayPresenter) aCListenerS1S0600000_33.l3).LLJZ().L) == null) {
                        playletFromGroupId = "";
                    }
                    LandscapeFeedItem landscapeFeedItem3 = ((EpisodePanelPayPresenter) aCListenerS1S0600000_33.l3).l;
                    if (landscapeFeedItem3 == null || (aweme6 = landscapeFeedItem3.getAweme()) == null || (playSlideMethod = aweme6.getPlaySlideMethod()) == null) {
                        playSlideMethod = "";
                    }
                    Map<String, String> mapLIZIZ = C1691380u0T.LJI(aweme3, null, true, "LandscapeAdsPaymentBlockPresenter", new C1689110two(str3, str4, playletFromGroupId, playSlideMethod), 2).LIZIZ();
                    mapLIZIZ.put("ce_paid_entrance", CePaidEntrance.TRY_END_BUTTON.getValue());
                    LandscapeFeedItem landscapeFeedItem4 = ((EpisodePanelPayPresenter) aCListenerS1S0600000_33.l3).l;
                    if (landscapeFeedItem4 == null || (aweme5 = landscapeFeedItem4.getAweme()) == null || (aid2 = aweme5.getAid()) == null) {
                        aid2 = "";
                    }
                    mapLIZIZ.put("a_id", aid2);
                    LandscapeFeedItem landscapeFeedItem5 = ((EpisodePanelPayPresenter) aCListenerS1S0600000_33.l3).l;
                    if (landscapeFeedItem5 != null && (aweme4 = landscapeFeedItem5.getAweme()) != null) {
                        strLJIIZILJ = C1695730u7U.LJIIZILJ(aweme4);
                    }
                    mapLIZIZ.put("content_id", strLJIIZILJ);
                    mapLIZIZ.put("video_type", String.valueOf(VideoType.LONG_VIDEO.getType()));
                    landscapeClickPaymentReturnFeedData.setMobMap(mapLIZIZ);
                    landscapeActivityVMLLJZ.K = landscapeClickPaymentReturnFeedData;
                }
            } else {
                C1689120twp.LIZ(((EpisodePanelPayPresenter) aCListenerS1S0600000_33.l3).LLLIILIL().g1, (Aweme) aCListenerS1S0600000_33.l4, (HashMap) aCListenerS1S0600000_33.l2);
                EntertainmentProductStruct entertainmentProductStruct = ((AlbumInfoStruct) aCListenerS1S0600000_33.l5).productInfo;
                if (entertainmentProductStruct != null) {
                    str = entertainmentProductStruct.buySchema;
                } else {
                    str = null;
                }
                if (StringUtilsKt.isNonNullOrEmpty(str)) {
                    LandscapeActivityVM landscapeActivityVMLLLIILIL = ((EpisodePanelPayPresenter) aCListenerS1S0600000_33.l3).LLLIILIL();
                    LandscapeFeedItem landscapeFeedItem6 = ((EpisodePanelPayPresenter) aCListenerS1S0600000_33.l3).l;
                    if (landscapeFeedItem6 != null && (aweme2 = landscapeFeedItem6.getAweme()) != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    landscapeActivityVMLLLIILIL.H = aid;
                    LandscapeActivityVM landscapeActivityVMLLLIILIL2 = ((EpisodePanelPayPresenter) aCListenerS1S0600000_33.l3).LLLIILIL();
                    LandscapeClickPaymentReturnFeedData landscapeClickPaymentReturnFeedData2 = new LandscapeClickPaymentReturnFeedData();
                    landscapeClickPaymentReturnFeedData2.setLandscapeClickPaymentReturnFeed(true);
                    landscapeClickPaymentReturnFeedData2.setPaymentSchema(str);
                    landscapeClickPaymentReturnFeedData2.setClickEntrance(TicketEntrance.SELECTION_PANEL.getType());
                    landscapeClickPaymentReturnFeedData2.setLandscapeEnterFrom(((EpisodePanelPayPresenter) aCListenerS1S0600000_33.l3).LLJZ().g1);
                    landscapeClickPaymentReturnFeedData2.setLandscapePreviousPage(((EpisodePanelPayPresenter) aCListenerS1S0600000_33.l3).LLJZ().p1);
                    landscapeClickPaymentReturnFeedData2.setLandscapeFromGroupId(((EpisodePanelPayPresenter) aCListenerS1S0600000_33.l3).LLJZ().L);
                    EntertainmentProductStruct entertainmentProductStruct2 = ((Aweme) aCListenerS1S0600000_33.l4).entertainmentProductInfo;
                    if (entertainmentProductStruct2 != null && C1692800u2l.LIZIZ(entertainmentProductStruct2)) {
                        numValueOf = Integer.valueOf(IsShowLimitedFreeNotice.SHOW.getType());
                    } else {
                        numValueOf = Integer.valueOf(IsShowLimitedFreeNotice.NOT_SHOW.getType());
                    }
                    landscapeClickPaymentReturnFeedData2.setShowLimitedFreeNotice(numValueOf);
                    C882420Ycn c882420Ycn = C1972707hK.LIZ;
                    LandscapeFeedItem landscapeFeedItem7 = ((EpisodePanelPayPresenter) aCListenerS1S0600000_33.l3).l;
                    if (landscapeFeedItem7 != null) {
                        aweme = landscapeFeedItem7.getAweme();
                    } else {
                        aweme = null;
                    }
                    landscapeClickPaymentReturnFeedData2.setLogPb(c882420Ycn.LIZIZ(C16EO.LJJIJ(aweme)));
                    landscapeActivityVMLLLIILIL2.K = landscapeClickPaymentReturnFeedData2;
                }
            }
            FragmentActivity activity = ((EpisodePanelPayPresenter) aCListenerS1S0600000_33.l3).getFragment().getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0600000_33.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.pre.fra.EpisodePanelPayPresenter$init$1$invoke$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_presenter_fragment_EpisodePanelPayPresenter$init$1$invoke$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS1S0600000_33 aCListenerS1S0600000_33, View view) {
        String simpleName;
        String str;
        Long lValueOf;
        Long lValueOf2;
        String aid;
        PreviewConfig previewConfig;
        PreviewConfig previewConfig2;
        String str2;
        Long lValueOf3;
        Long lValueOf4;
        String aid2;
        PreviewConfig previewConfig3;
        PreviewConfig previewConfig4;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0600000_33.l0)) {
            if (!AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(((PayBtnPresenter) aCListenerS1S0600000_33.l1).getQContext().activity(), "long_video_episode_panel", "click_pay_btn");
            } else {
                Object obj = "";
                if (((AnonymousClass0946) aCListenerS1S0600000_33.l2) != null) {
                    Map map = (Map) aCListenerS1S0600000_33.l3;
                    String str3 = (String) map.get("enter_from");
                    if (str3 == null) {
                        str3 = "";
                    }
                    C1689120twp.LIZIZ(str3, ((PayBtnPresenter) aCListenerS1S0600000_33.l1).d, map);
                    AnonymousClass0946 anonymousClass0946 = (AnonymousClass0946) aCListenerS1S0600000_33.l2;
                    if (anonymousClass0946 != null && (str2 = anonymousClass0946.LIZLLL) != null) {
                        if (((AlbumQModel) ((QModel) aCListenerS1S0600000_33.l5)).d) {
                            C850490XHw.LJIIIZ((PayBtnPresenter) aCListenerS1S0600000_33.l1).i.postValue(str2);
                        } else {
                            C1694470u5S c1694470u5S = C1694470u5S.LIZIZ;
                            FragmentActivity fragmentActivityActivity = ((PayBtnPresenter) aCListenerS1S0600000_33.l1).getQContext().activity();
                            HashMap<String, String> map2 = new HashMap<>();
                            map2.putAll((Map) aCListenerS1S0600000_33.l3);
                            String str4 = ((C2384121IEl) aCListenerS1S0600000_33.l4).LIZ;
                            if (str4 == null) {
                                str4 = "";
                            }
                            map2.put("content_id", str4);
                            map2.put("video_type", String.valueOf(VideoType.LONG_VIDEO.getType()));
                            map2.put("ticket_entrance", TicketEntrance.SELECTION_PANEL.getType());
                            C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
                            ContentChargeStruct contentChargeStruct = ((C2384121IEl) aCListenerS1S0600000_33.l4).LJJIZ;
                            if (contentChargeStruct != null && (previewConfig4 = contentChargeStruct.previewConfig) != null) {
                                lValueOf3 = Long.valueOf(previewConfig4.startTime);
                            } else {
                                lValueOf3 = null;
                            }
                            ContentChargeStruct contentChargeStruct2 = ((C2384121IEl) aCListenerS1S0600000_33.l4).LJJIZ;
                            if (contentChargeStruct2 != null && (previewConfig3 = contentChargeStruct2.previewConfig) != null) {
                                lValueOf4 = Long.valueOf(previewConfig3.endTime);
                            } else {
                                lValueOf4 = null;
                            }
                            Aweme aweme = ((PayBtnPresenter) aCListenerS1S0600000_33.l1).d;
                            if (aweme == null || (aid2 = aweme.getPlayletFromGroupId()) == null) {
                                Aweme aweme2 = ((PayBtnPresenter) aCListenerS1S0600000_33.l1).d;
                                if (aweme2 != null) {
                                    aid2 = aweme2.getAid();
                                } else {
                                    aid2 = null;
                                }
                            }
                            JSONObject jSONObjectLIZJ = c1694610u5g.LIZJ(Boolean.FALSE, null, aid2, null, "click", lValueOf3, lValueOf4, false, null, null);
                            C1691440u0Z.LIZIZ(jSONObjectLIZJ, ((PayBtnPresenter) aCListenerS1S0600000_33.l1).d);
                            map2.put("track_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ));
                            c1694610u5g.LJIIZILJ(((PayBtnPresenter) aCListenerS1S0600000_33.l1).d, map2);
                            c1694610u5g.LJIL(((PayBtnPresenter) aCListenerS1S0600000_33.l1).d, map2);
                            Pair[] pairArr = new Pair[2];
                            Object obj2 = ((Map) aCListenerS1S0600000_33.l3).get("enter_from");
                            if (obj2 == null) {
                                obj2 = "";
                            }
                            pairArr[0] = TuplesKt.to("enter_from", obj2);
                            Object obj3 = ((Map) aCListenerS1S0600000_33.l3).get("log_pb");
                            if (obj3 != null) {
                                obj = obj3;
                            }
                            pairArr[1] = TuplesKt.to("logid", obj);
                            c1694470u5S.LIZ(fragmentActivityActivity, str2, map2, MapsKt__MapsKt.hashMapOf(pairArr), ((PayBtnPresenter) aCListenerS1S0600000_33.l1).d, null, null);
                        }
                    }
                } else {
                    Map map3 = (Map) aCListenerS1S0600000_33.l3;
                    String str5 = (String) map3.get("enter_from");
                    if (str5 == null) {
                        str5 = "";
                    }
                    C1689120twp.LIZ(str5, ((PayBtnPresenter) aCListenerS1S0600000_33.l1).d, map3);
                    EntertainmentProductStruct entertainmentProductStruct = ((C2384121IEl) aCListenerS1S0600000_33.l4).LJJJ;
                    if (entertainmentProductStruct != null && (str = entertainmentProductStruct.buySchema) != null) {
                        if (((AlbumQModel) ((QModel) aCListenerS1S0600000_33.l5)).d) {
                            C850490XHw.LJIIIZ((PayBtnPresenter) aCListenerS1S0600000_33.l1).i.postValue(str);
                        } else {
                            C1694470u5S c1694470u5S2 = C1694470u5S.LIZIZ;
                            FragmentActivity fragmentActivityActivity2 = ((PayBtnPresenter) aCListenerS1S0600000_33.l1).getQContext().activity();
                            HashMap<String, String> map4 = new HashMap<>();
                            map4.putAll((Map) aCListenerS1S0600000_33.l3);
                            map4.put("ticket_entrance", TicketEntrance.SELECTION_PANEL.getType());
                            C1694610u5g c1694610u5g2 = C1694610u5g.LIZIZ;
                            ContentChargeStruct contentChargeStruct3 = ((C2384121IEl) aCListenerS1S0600000_33.l4).LJJIZ;
                            if (contentChargeStruct3 != null && (previewConfig2 = contentChargeStruct3.previewConfig) != null) {
                                lValueOf = Long.valueOf(previewConfig2.startTime);
                            } else {
                                lValueOf = null;
                            }
                            ContentChargeStruct contentChargeStruct4 = ((C2384121IEl) aCListenerS1S0600000_33.l4).LJJIZ;
                            if (contentChargeStruct4 != null && (previewConfig = contentChargeStruct4.previewConfig) != null) {
                                lValueOf2 = Long.valueOf(previewConfig.endTime);
                            } else {
                                lValueOf2 = null;
                            }
                            Aweme aweme3 = ((PayBtnPresenter) aCListenerS1S0600000_33.l1).d;
                            if (aweme3 == null || (aid = aweme3.getPlayletFromGroupId()) == null) {
                                Aweme aweme4 = ((PayBtnPresenter) aCListenerS1S0600000_33.l1).d;
                                if (aweme4 != null) {
                                    aid = aweme4.getAid();
                                } else {
                                    aid = null;
                                }
                            }
                            JSONObject jSONObjectLIZJ2 = c1694610u5g2.LIZJ(Boolean.FALSE, null, aid, null, "click", lValueOf, lValueOf2, false, null, null);
                            C1691440u0Z.LIZIZ(jSONObjectLIZJ2, ((PayBtnPresenter) aCListenerS1S0600000_33.l1).d);
                            map4.put("track_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ2));
                            c1694610u5g2.LJIIZILJ(((PayBtnPresenter) aCListenerS1S0600000_33.l1).d, map4);
                            c1694610u5g2.LJIL(((PayBtnPresenter) aCListenerS1S0600000_33.l1).d, map4);
                            Pair[] pairArr2 = new Pair[2];
                            Object obj4 = ((Map) aCListenerS1S0600000_33.l3).get("enter_from");
                            if (obj4 == null) {
                                obj4 = "";
                            }
                            pairArr2[0] = TuplesKt.to("enter_from", obj4);
                            Object obj5 = ((Map) aCListenerS1S0600000_33.l3).get("log_pb");
                            if (obj5 != null) {
                                obj = obj5;
                            }
                            pairArr2[1] = TuplesKt.to("logid", obj);
                            c1694470u5S2.LIZ(fragmentActivityActivity2, str, map4, MapsKt__MapsKt.hashMapOf(pairArr2), ((PayBtnPresenter) aCListenerS1S0600000_33.l1).d, null, null);
                        }
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0600000_33.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.pa.pre.PayBtnPresenter$onBind$2$invoke$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_ml_video_panel_presenter_PayBtnPresenter$onBind$2$invoke$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS1S0600000_33(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.l4 = obj5;
        this.l5 = obj6;
    }
}
