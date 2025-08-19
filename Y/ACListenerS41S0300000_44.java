package Y;

import X.C0LKR;
import X.C0XNL;
import X.C1693080u3D;
import X.C19I4;
import X.C19I5;
import X.C19IA;
import X.C19IJ;
import X.C19IM;
import X.C21493618xH;
import X.C21494318xO;
import X.C21503518ys;
import X.C21505318zA;
import X.C21505418zB;
import X.C21505518zC;
import X.C21505818zF;
import X.C21540519Bo;
import X.C21540719Bq;
import X.C21540819Br;
import X.C21618619cL;
import X.C564400Ly7;
import X.C835860Wjt;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.c2.C2DislikePanel;
import com.ss.android.ugc.aweme.ad.c2.report.DislikeReportVM;
import com.ss.android.ugc.aweme.ad.feed.feedback.AdFeedbackManagerV3;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.cocreate.CoCreateActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.playable.MaskModel;
import com.ss.android.ugc.aweme.feed.model.playable.RewardInfoModel;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.playable.feed.view.PlayableDownloadBarView;
import com.ss.android.ugc.aweme.playable.feed.view.PlayableMaskView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.CoCreatorStruct;
import defpackage.v2;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public class ACListenerS41S0300000_44 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS41S0300000_44 aCListenerS41S0300000_44, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS41S0300000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0300000_44.class.getName());
            LIZ$0(aCListenerS41S0300000_44, view);
        }
    }

    public static final void onClick$1(ACListenerS41S0300000_44 aCListenerS41S0300000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS41S0300000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0300000_44.class.getName());
            LIZ$1(aCListenerS41S0300000_44, view);
        }
    }

    public static final void onClick$2(ACListenerS41S0300000_44 aCListenerS41S0300000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS41S0300000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0300000_44.class.getName());
            LIZ$2(aCListenerS41S0300000_44, view);
        }
    }

    public static final void onClick$3(ACListenerS41S0300000_44 aCListenerS41S0300000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS41S0300000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0300000_44.class.getName());
            LIZ$3(aCListenerS41S0300000_44, view);
        }
    }

    public static final void onClick$4(ACListenerS41S0300000_44 aCListenerS41S0300000_44, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS41S0300000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0300000_44.class.getName());
            LIZ$4(aCListenerS41S0300000_44, view);
        }
    }

    public static final void onClick$5(ACListenerS41S0300000_44 aCListenerS41S0300000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS41S0300000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0300000_44.class.getName());
            LIZ$5(aCListenerS41S0300000_44, view);
        }
    }

    public static final void onClick$6(ACListenerS41S0300000_44 aCListenerS41S0300000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS41S0300000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS41S0300000_44.class.getName());
            LIZ$6(aCListenerS41S0300000_44, view);
        }
    }

    public static void LIZ$2(ACListenerS41S0300000_44 aCListenerS41S0300000_44, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS41S0300000_44.l0)) {
            CoCreateActionPresenter coCreateActionPresenter = ((C21618619cL) aCListenerS41S0300000_44.l1).a;
            CoCreatorStruct creator = (CoCreatorStruct) aCListenerS41S0300000_44.l2;
            coCreateActionPresenter.getClass();
            Intrinsics.checkNotNullParameter(creator, "creator");
            IIMService iIMService = IMProxy.get();
            if (iIMService.canIm()) {
                Map mutableMap = MapsKt__MapsKt.toMutableMap(CoCreatorUtils.LIZ(coCreateActionPresenter.LIZIZ));
                if (C1693080u3D.LJIIJJI(coCreateActionPresenter.LIZIZ)) {
                    ILongVideoPlusService.LIZ.getClass();
                    mutableMap.putAll(ILongVideoPlusService.Companion.LIZ().LJIJJ(null, coCreateActionPresenter.LIZIZ, coCreateActionPresenter.LIZLLL.getEventType()));
                }
                IExternalConversationService conversationService = iIMService.getConversationService();
                FragmentActivity fragmentActivity = coCreateActionPresenter.LIZ;
                C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
                c0lkr.LIZIZ = creator.uid;
                c0lkr.LJI = coCreateActionPresenter.LIZLLL.getEventType();
                c0lkr.LJII = "co_publish_panel";
                c0lkr.LIZIZ(mutableMap);
                conversationService.LJIILL(fragmentActivity, c0lkr.LIZ(), null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0300000_44.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.coc.pa.BaseCoCreatorItem$onBind$$inlined$setDebounceClickListener$6", "com_ss_android_ugc_aweme_feed_cocreate_panel_BaseCoCreatorItem$onBind$$inlined$setDebounceClickListener$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS41S0300000_44 aCListenerS41S0300000_44, View view) throws JSONException {
        boolean z;
        String simpleName;
        PlayableDownloadBarView playableDownloadBarView = (PlayableDownloadBarView) aCListenerS41S0300000_44.l0;
        View.OnClickListener onClickListener = playableDownloadBarView.h;
        if (onClickListener != null) {
            onClickListener.onClick(playableDownloadBarView);
        }
        AwemeRawAd awemeRawAd = ((PlayableDownloadBarView) aCListenerS41S0300000_44.l0).l;
        if (awemeRawAd != null && awemeRawAd.isFeedPlayable()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            boolean z2 = C19IA.LIZ;
            C19IA.LJIILIIL = "button";
        } else {
            AwemeRawAd awemeRawAd2 = ((PlayableDownloadBarView) aCListenerS41S0300000_44.l0).l;
            if (awemeRawAd2 != null && awemeRawAd2.isInteractiveVideo()) {
                TTDownloader tTDownloaderInst = TTDownloader.inst(((PlayableDownloadBarView) aCListenerS41S0300000_44.l0).getContext());
                int token = ((PlayableDownloadBarView) aCListenerS41S0300000_44.l0).getToken();
                PlayableDownloadBarView playableDownloadBarView2 = (PlayableDownloadBarView) aCListenerS41S0300000_44.l0;
                tTDownloaderInst.bind(token, playableDownloadBarView2, playableDownloadBarView2.LIZ((AwemeRawAd) aCListenerS41S0300000_44.l1));
                C19I5 c19i5LIZJ = C19IM.LIZJ(((PlayableDownloadBarView) aCListenerS41S0300000_44.l0).l);
                if (c19i5LIZJ != null) {
                    c19i5LIZJ.LJIILIIL = "button";
                }
            }
        }
        DownloadEventConfig eventConfigure = ((PlayableDownloadBarView) aCListenerS41S0300000_44.l0).getEventConfigure();
        TTDownloader tTDownloaderInst2 = TTDownloader.inst(((PlayableDownloadBarView) aCListenerS41S0300000_44.l0).getContext());
        PlayableDownloadBarView playableDownloadBarView3 = (PlayableDownloadBarView) aCListenerS41S0300000_44.l0;
        tTDownloaderInst2.action(playableDownloadBarView3.b, playableDownloadBarView3.c, 2, eventConfigure, (AdDownloadController) aCListenerS41S0300000_44.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0300000_44.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.PlayableDownloadBarView$setDownloadButton$1", "com_ss_android_ugc_aweme_playable_feed_view_PlayableDownloadBarView$setDownloadButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS41S0300000_44 aCListenerS41S0300000_44, View view) {
        String simpleName;
        if (!C564400Ly7.LIZ((View) aCListenerS41S0300000_44.l0)) {
            C21493618xH c21493618xH = new C21493618xH();
            c21493618xH.LIZ(((C21505318zA) aCListenerS41S0300000_44.l1).LIZ.LJIILL.LIZIZ);
            c21493618xH.LIZLLL("2797", new JSONObject(), new C21494318xO());
            C21503518ys c21503518ys = C21503518ys.LIZ;
            C21505318zA c21505318zA = (C21505318zA) aCListenerS41S0300000_44.l1;
            C21505818zF c21505818zF = c21505318zA.LIZ;
            TextView textView = (TextView) aCListenerS41S0300000_44.l2;
            String str = c21505318zA.LIZJ;
            JSONObject jSONObject = new JSONObject();
            c21503518ys.getClass();
            C21503518ys.LIZJ(c21505818zF, textView, str, "kvsummary", "click", jSONObject);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0300000_44.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.man1.com3.kvAbstract.KVComponentView$bindKv$lambda-4$lambda-3$$inlined$setDebounceClickListener$1", "com_ss_android_mannor_component_kvAbstract_KVComponentView$bindKv$lambda-4$lambda-3$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS41S0300000_44 aCListenerS41S0300000_44, View view) {
        TextView textView;
        String simpleName = null;
        if (!C564400Ly7.LIZ((View) aCListenerS41S0300000_44.l0)) {
            C21493618xH c21493618xH = new C21493618xH();
            c21493618xH.LIZ(((C21505418zB) aCListenerS41S0300000_44.l1).LIZ.LJIILL.LIZIZ);
            c21493618xH.LIZLLL(((C21505418zB) aCListenerS41S0300000_44.l1).LIZIZ, new JSONObject(), new C21494318xO());
            C21503518ys c21503518ys = C21503518ys.LIZ;
            C21505418zB c21505418zB = (C21505418zB) aCListenerS41S0300000_44.l1;
            C21505818zF c21505818zF = c21505418zB.LIZ;
            View viewRealView = c21505418zB.realView();
            String str = ((C21505418zB) aCListenerS41S0300000_44.l1).LIZIZ;
            JSONObject jSONObject = new JSONObject();
            c21503518ys.getClass();
            C21503518ys.LIZJ(c21505818zF, viewRealView, str, "default", "click", jSONObject);
            C21503518ys.LIZIZ(((C21505418zB) aCListenerS41S0300000_44.l1).LIZ, "click");
            C21505418zB c21505418zB2 = (C21505418zB) aCListenerS41S0300000_44.l1;
            C21505518zC c21505518zC = (C21505518zC) aCListenerS41S0300000_44.l2;
            View viewRealView2 = c21505418zB2.realView();
            if (viewRealView2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRealView2, R.id.tv_title)) != null) {
                TimonTransmit.android_view_View_postDelayed(textView, new ARunnableS93S0300000_44(textView, c21505418zB2, c21505518zC, 7), 500L);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0300000_44.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.man1.com3.largepicture.MannorLargePictureComponentView$onViewInitializeInner$$inlined$setDebounceClickListener$1", "com_ss_android_mannor_component_largepicture_MannorLargePictureComponentView$onViewInitializeInner$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS41S0300000_44 aCListenerS41S0300000_44, View view) throws JSONException {
        final Aweme aweme;
        Long creativeId;
        String logExtra;
        String str;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS41S0300000_44.l0)) {
            C21540519Bo c21540519Bo = (C21540519Bo) aCListenerS41S0300000_44.l1;
            C21540719Bq c21540719Bq = c21540519Bo.b;
            if (c21540719Bq != null && (aweme = c21540519Bo.c.getAweme()) != null) {
                if (c21540719Bq.LIZJ == 0) {
                    C2DislikePanel c2DislikePanel = c21540519Bo.c;
                    if (c2DislikePanel.r != null) {
                        c2DislikePanel.getContext();
                        C2DislikePanel c2DislikePanel2 = c21540519Bo.c;
                        final Function0<Unit> function0 = c2DislikePanel2.f8464t;
                        String str2 = c2DislikePanel2.u;
                        if (str2 != null) {
                            User author = aweme.getAuthor();
                            if (author != null && author.isLive()) {
                                str = "aweme_webcast";
                            } else {
                                str = "aweme_video";
                            }
                            AdFeedbackManagerV3 adFeedbackManagerV3 = AdFeedbackManagerV3.LIZ;
                            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                            adFeedbackManagerV3.getClass();
                            AdFeedbackManagerV3.LJFF(2, str2, str, awemeRawAdLIZIZ);
                            AdFeedbackManagerV3.LJI(c21540719Bq.LIZLLL, "long_press", str, AwemeRawAdExtensions.LIZIZ(aweme));
                            Task.callInBackground(new ACallableS14S1100000_23(aweme, str, 1)).continueWith(new Continuation() { // from class: X.02gE
                                @Override // bolts.Continuation
                                public final Object then(Task<String> task) {
                                    if (task != null && !TextUtils.isEmpty(task.getResult())) {
                                        aweme.hasSubmitAdFeedback = true;
                                        Function0<Unit> function02 = function0;
                                        if (function02 != null) {
                                            function02.invoke();
                                            return null;
                                        }
                                        return null;
                                    }
                                    return null;
                                }
                            }, Task.UI_THREAD_EXECUTOR);
                        }
                    }
                } else {
                    C2DislikePanel c2DislikePanel3 = c21540519Bo.c;
                    DislikeReportVM dislikeReportVM = c2DislikePanel3.r;
                    if (dislikeReportVM != null) {
                        Context context = c2DislikePanel3.getContext();
                        JSONObject jSONObject = new JSONObject();
                        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (awemeRawAdLIZIZ2 != null) {
                            creativeId = awemeRawAdLIZIZ2.getCreativeId();
                        } else {
                            creativeId = null;
                        }
                        jSONObject.put("cid", creativeId);
                        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (awemeRawAdLIZIZ3 != null) {
                            logExtra = awemeRawAdLIZIZ3.getLogExtra();
                        } else {
                            logExtra = null;
                        }
                        jSONObject.put("log_extra", logExtra);
                        dislikeReportVM.Yk1(new C21540819Br(context, c21540719Bq, aweme, jSONObject), c21540519Bo.c.f8464t);
                    }
                }
            }
            ((C2DislikePanel) aCListenerS41S0300000_44.l2).LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0300000_44.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.c2.C2DislikePanel$ActionItemVH$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_ad_c2_C2DislikePanel$ActionItemVH$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS41S0300000_44 aCListenerS41S0300000_44, View view) {
        Integer rewardType;
        boolean z;
        C19I5 c19i5LIZJ;
        View couponView;
        RewardInfoModel rewardInfo;
        MaskModel maskModel = (MaskModel) aCListenerS41S0300000_44.l0;
        String simpleName = null;
        if (maskModel != null && (rewardInfo = maskModel.getRewardInfo()) != null) {
            rewardType = rewardInfo.getRewardType();
        } else {
            rewardType = null;
        }
        if (rewardType != null && (couponView = ((PlayableMaskView) aCListenerS41S0300000_44.l1).getCouponView()) != null && couponView.getVisibility() == 8) {
            Context context = ((PlayableMaskView) aCListenerS41S0300000_44.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C835860Wjt.LJFF("领取成功", context);
            ObjectAnimator objectAnimator = ((PlayableMaskView) aCListenerS41S0300000_44.l1).H0;
            if (objectAnimator != null) {
                objectAnimator.end();
            }
            View bubbleView = ((PlayableMaskView) aCListenerS41S0300000_44.l1).getBubbleView();
            if (bubbleView != null) {
                bubbleView.startAnimation(C19IJ.LIZIZ());
            }
            View bubbleView2 = ((PlayableMaskView) aCListenerS41S0300000_44.l1).getBubbleView();
            if (bubbleView2 != null) {
                bubbleView2.clearAnimation();
            }
            View bubbleView3 = ((PlayableMaskView) aCListenerS41S0300000_44.l1).getBubbleView();
            if (bubbleView3 != null) {
                bubbleView3.setVisibility(8);
            }
            ((PlayableMaskView) aCListenerS41S0300000_44.l1).T1();
        }
        AwemeRawAd awemeRawAd = ((PlayableMaskView) aCListenerS41S0300000_44.l1).P0;
        if (awemeRawAd != null && awemeRawAd.isFeedPlayable()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            boolean z2 = C19IA.LIZ;
            C19IA.LJIILIIL = "button";
            C19I4.LIZ.LIZJ("click");
        } else {
            AwemeRawAd awemeRawAd2 = ((PlayableMaskView) aCListenerS41S0300000_44.l1).P0;
            if (awemeRawAd2 != null && awemeRawAd2.isInteractiveVideo() && (c19i5LIZJ = C19IM.LIZJ(((PlayableMaskView) aCListenerS41S0300000_44.l1).P0)) != null) {
                c19i5LIZJ.LJIILIIL = "button";
                c19i5LIZJ.LJII("click");
            }
        }
        ((PlayableMaskView) aCListenerS41S0300000_44.l1).P1((AwemeRawAd) aCListenerS41S0300000_44.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS41S0300000_44.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.PlayableMaskView$setLandpageButton$2", "com_ss_android_ugc_aweme_playable_feed_view_PlayableMaskView$setLandpageButton$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f9  */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.19fU] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS41S0300000_44 r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS41S0300000_44.LIZ$1(Y.ACListenerS41S0300000_44, android.view.View):void");
    }

    public ACListenerS41S0300000_44(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
