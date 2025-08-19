package Y;

import X.C0XNL;
import X.C146D;
import X.C1554350qRS;
import X.C1673720tXz;
import X.C1678560tfn;
import X.C19592211eH;
import X.C196S;
import X.C196U;
import X.C196Y;
import X.C21394218hF;
import X.C21400218iD;
import X.C21615119bm;
import X.C877410YNk;
import X.C877950YPm;
import X.C951690alQ;
import X.InterfaceC215275196o;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ad.splash.utils.ScreenUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.bottomsheet.dialogfragment.AbsBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.commercialize.bottomsheet.BottomSheetWebPageServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IBottomSheetWebPageService;
import com.ss.android.ugc.aweme.commercialize.utils.AdDataUtilsServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ACListenerS25S0400000_44 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS25S0400000_44 aCListenerS25S0400000_44, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS25S0400000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0400000_44.class.getName());
            LIZ$0(aCListenerS25S0400000_44, view);
        }
    }

    public static final void onClick$1(ACListenerS25S0400000_44 aCListenerS25S0400000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS25S0400000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0400000_44.class.getName());
            LIZ$1(aCListenerS25S0400000_44, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS25S0400000_44 r16, android.view.View r17) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS25S0400000_44.LIZ$1(Y.ACListenerS25S0400000_44, android.view.View):void");
    }

    public static void LIZ$0(ACListenerS25S0400000_44 aCListenerS25S0400000_44, View view) throws JSONException {
        boolean z;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        String type;
        Aweme aweme2;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        AwemeRawAd awemeRawAdLIZIZ5;
        AwemeRawAd awemeRawAdLIZIZ6;
        String openUrl;
        String openUrl2;
        AwemeRawAd awemeRawAdLIZIZ7;
        String searchKeyWord;
        VideoItemParams value;
        QLiveData<VideoItemParams> qLiveData;
        AwemeRawAd awemeRawAdLIZIZ8;
        C1673720tXz c1673720tXz;
        QArchLiveData<Pair<String, JSONObject>> qArchLiveData;
        Bundle bundleLJIILL;
        C196S c196s = (C196S) aCListenerS25S0400000_44.l0;
        boolean zLJJJLIIL = CommonAdDataBaseUtils.LJJJLIIL(c196s.d);
        if (!AdDataUtilsServiceImpl.LJJ().LIZ(c196s.d) && zLJJJLIIL) {
            z = true;
            DmtToast.makeNegativeToast(c196s.a.getContext(), R.string.__res_0x7f110287).show();
        } else {
            z = false;
        }
        String simpleName = null;
        if (!z && (aweme = ((C146D) aCListenerS25S0400000_44.l1).getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            String str = "";
            if (awemeRawAdLIZIZ.getAdStyleType() == 25 && !TextUtils.isEmpty(awemeRawAdLIZIZ.getWebUrl())) {
                FeedRawAdLogServiceImpl.LJLLI().LJIJJ(((C146D) aCListenerS25S0400000_44.l1).getContext(), ((C196S) aCListenerS25S0400000_44.l0).d, "button");
                String str2 = ScreenUtils.LIZ;
                double dLIZJ = ScreenUtils.LIZJ(((C146D) aCListenerS25S0400000_44.l1).getContext()) * 0.26836581709145424d;
                C196Y c196y = C196Y.LIZIZ;
                if (c196y.LJIILL(((C146D) aCListenerS25S0400000_44.l1).getContext(), ((C196S) aCListenerS25S0400000_44.l0).d) == null) {
                    bundleLJIILL = new Bundle();
                } else {
                    bundleLJIILL = c196y.LJIILL(((C146D) aCListenerS25S0400000_44.l1).getContext(), ((C196S) aCListenerS25S0400000_44.l0).d);
                    Intrinsics.checkNotNull(bundleLJIILL);
                }
                IBottomSheetWebPageService iBottomSheetWebPageServiceLIZLLL = BottomSheetWebPageServiceImpl.LIZLLL();
                int i = (int) dLIZJ;
                String webUrl = awemeRawAdLIZIZ.getWebUrl();
                if (webUrl == null) {
                    webUrl = "";
                }
                AbsBottomSheetDialogFragment absBottomSheetDialogFragmentLIZIZ = iBottomSheetWebPageServiceLIZLLL.LIZIZ(i, bundleLJIILL, webUrl);
                if (absBottomSheetDialogFragmentLIZIZ != null) {
                    Context context = ((C146D) aCListenerS25S0400000_44.l1).getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    absBottomSheetDialogFragmentLIZIZ.show(((FragmentActivity) context).getSupportFragmentManager(), "");
                    AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(((C196S) aCListenerS25S0400000_44.l0).d), "open_url_h5", null).LJIIIZ();
                }
            } else if ((!((C196U) aCListenerS25S0400000_44.l2).LJIIIZ || !TextUtils.equals(awemeRawAdLIZIZ.getType(), "dial")) && !TextUtils.equals(awemeRawAdLIZIZ.getType(), "counsel")) {
                if (((InterfaceC215275196o) aCListenerS25S0400000_44.l3).LJIILIIL() == 0) {
                    ((C19592211eH) C21400218iD.LJII()).LIZIZ(awemeRawAdLIZIZ, ((InterfaceC215275196o) aCListenerS25S0400000_44.l3).getTitleText(), "draw_ad");
                }
                IAdOpenUtilsService iAdOpenUtilsServiceLIZ = AdOpenUtilsService.LIZ();
                iAdOpenUtilsServiceLIZ.LJIJI(awemeRawAdLIZIZ, awemeRawAdLIZIZ.getOpenUrl());
                iAdOpenUtilsServiceLIZ.LJIIIIZZ(((C196S) aCListenerS25S0400000_44.l0).d, ((C146D) aCListenerS25S0400000_44.l1).getEventType());
                BaseAdFeedComponent baseAdFeedComponentLJI = ((C146D) aCListenerS25S0400000_44.l1).LJI(AdFeedComponentEnum.SummerCharge);
                if (baseAdFeedComponentLJI instanceof C21394218hF) {
                    View rootView = ((C146D) aCListenerS25S0400000_44.l1).getRootView();
                    Aweme aweme3 = ((C196S) aCListenerS25S0400000_44.l0).d;
                    baseAdFeedComponentLJI.getClass();
                    C21394218hF.LJJLIIIJJIZ(rootView, aweme3);
                }
                Aweme aweme4 = ((C196S) aCListenerS25S0400000_44.l0).d;
                if (aweme4 != null && (awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(aweme4)) != null && Intrinsics.areEqual(awemeRawAdLIZIZ8.getPrefillCard(), Boolean.TRUE)) {
                    ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(((C146D) aCListenerS25S0400000_44.l1).getFragment(), null, true);
                    if (viewModelProviderLIZ != null && (c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class)) != null && (qArchLiveData = c1673720tXz.c) != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(Scene.SCENE_SERVICE, "clue_prefilled_card");
                        qArchLiveData.setValue(new Pair<>("show_loki_component", jSONObject));
                    }
                } else {
                    if (((C196U) aCListenerS25S0400000_44.l2).LJIIIZ) {
                        C877950YPm c877950YPm = C877950YPm.LIZ;
                        Aweme aweme5 = ((C196S) aCListenerS25S0400000_44.l0).d;
                        if (aweme5 != null && (awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(aweme5)) != null && (searchKeyWord = awemeRawAdLIZIZ7.getSearchKeyWord()) != null) {
                            str = searchKeyWord;
                        }
                        String strLJIIIIZZ = C877410YNk.LJIIIIZZ(((C196S) aCListenerS25S0400000_44.l0).d);
                        c877950YPm.getClass();
                        C877950YPm.LIZJ(str, 1, aweme5, strLJIIIIZZ);
                    }
                    C196S c196s2 = (C196S) aCListenerS25S0400000_44.l0;
                    AwemeRawAd awemeRawAdLIZIZ9 = AwemeRawAdExtensions.LIZIZ(c196s2.d);
                    if (awemeRawAdLIZIZ9 != null) {
                        type = awemeRawAdLIZIZ9.getType();
                    } else {
                        type = null;
                    }
                    if (Intrinsics.areEqual(type, "web") && (aweme2 = c196s2.d) != null && ((((awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && awemeRawAdLIZIZ2.getRit() == 40016) || (((awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(c196s2.d)) != null && awemeRawAdLIZIZ3.getRit() == 40110) || ((awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(c196s2.d)) != null && awemeRawAdLIZIZ4.getRit() == 28016))) && (((awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(c196s2.d)) != null && (openUrl2 = awemeRawAdLIZIZ5.getOpenUrl()) != null && StringsKt__StringsJVMKt.startsWith$default(openUrl2, "aweme://lynxview_popup", false, 2, null)) || ((awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(c196s2.d)) != null && (openUrl = awemeRawAdLIZIZ6.getOpenUrl()) != null && StringsKt__StringsJVMKt.startsWith$default(openUrl, "aweme://webview_popup", false, 2, null))))) {
                        FeedRawAdLogServiceImpl.LJLLI().LJIJJ(((C146D) aCListenerS25S0400000_44.l1).getContext(), ((C196S) aCListenerS25S0400000_44.l0).d, "button");
                    }
                    Context context2 = ((C146D) aCListenerS25S0400000_44.l1).getContext();
                    Aweme aweme6 = ((C196S) aCListenerS25S0400000_44.l0).d;
                    C21615119bm c21615119bmLIZLLL = ((C146D) aCListenerS25S0400000_44.l1).LIZLLL();
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    PageFinder pageFinderVia = PageFinder.via(((C196S) aCListenerS25S0400000_44.l0).e);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    iAdOpenUtilsServiceLIZ.LJJ(context2, aweme6, c21615119bmLIZLLL, 2, btmSDK.createJumpSourceBtmToken("c70244.d06770", pageFinderVia, CommonAdUtilsKt.LJ(((C196S) aCListenerS25S0400000_44.l0).d)), ((C146D) aCListenerS25S0400000_44.l1).LJ());
                }
                Aweme aweme7 = ((C196S) aCListenerS25S0400000_44.l0).d;
                String eventType = ((C146D) aCListenerS25S0400000_44.l1).getEventType();
                FeedItemFragmentVM feedItemFragmentVM = ((C196S) aCListenerS25S0400000_44.l0).j;
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.H0) != null) {
                    value = qLiveData.getValue();
                } else {
                    value = null;
                }
                C1678560tfn.LIZ("mp_click", aweme7, eventType, value);
            } else {
                Aweme aweme8 = ((C196S) aCListenerS25S0400000_44.l0).d;
                if (aweme8 != null) {
                    C146D c146d = (C146D) aCListenerS25S0400000_44.l1;
                    CommercializeServiceImpl.LJIIL().LJII();
                    CommercializeGlueService.LJJIFFI().LIZLLL(C1554350qRS.LIZ.LIZ(aweme8, "button", "draw_ad"), c146d.getContext()).execute();
                    if (TextUtils.equals(awemeRawAdLIZIZ.getType(), "dial") || TextUtils.equals(awemeRawAdLIZIZ.getType(), "counsel")) {
                        FeedRawAdLogServiceImpl.LJLLI().LJIJJ(c146d.getContext(), aweme8, "button");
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
                sb.append(aCListenerS25S0400000_44.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.but.newbuttonlabel.controllers.CommonButtonController$onClickListener$1", "com_ss_android_ugc_aweme_commercialize_button_newbuttonlabel_controllers_CommonButtonController$onClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS25S0400000_44(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
