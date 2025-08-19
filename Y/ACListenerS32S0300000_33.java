package Y;

import X.AbstractC1672280tVf;
import X.C0XNL;
import X.C14CP;
import X.C14CQ;
import X.C1665280tKN;
import X.C1672260tVd;
import X.C1679840thr;
import X.C1679860tht;
import X.C1680500tiv;
import X.C1680510tiw;
import X.C1686390tsQ;
import X.C1688640tw3;
import X.C1689430txK;
import X.C1694470u5S;
import X.C1694870u66;
import X.C1697090u9g;
import X.C1699130uCy;
import X.C1701930uHU;
import X.C1782180wMv;
import X.C1B52;
import X.C1B5V;
import X.C21629519e6;
import X.C2222008gR;
import X.C2384211IEu;
import X.C320310CaI;
import X.C550590Lbq;
import X.InterfaceC1684120tol;
import X.InterfaceC1684230tow;
import X.RunnableC1667940tOf;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.media.BdpMediaEntity;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UriUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.double_column.activity.DoubleColumnActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoReplyStruct;
import com.ss.android.ugc.aweme.following.model.QuestionInfo;
import com.ss.android.ugc.aweme.following.qa.QuestionAnswerDetailBottomSheet;
import com.ss.android.ugc.aweme.following.qa.QuestionAnswerUtil;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.longervideo.LandscapeNavigator;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.control.LandscapeSwitchPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CompilationDistributionStyleExperiment;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.pinch.pip.window.BaseFloatWindow;
import com.ss.android.ugc.aweme.pinch.pip.window.FeedFloatWindowConfig;
import com.ss.android.ugc.aweme.pinch.pip.window.FloatWindow;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.playfailed.SeriesRefreshVM;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.aweme.playlet.pocket.module.PlayletAdBottomPresenter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.EntButtonInfo;
import com.ss.ugc.aweme.QaCommentStruct;
import com.ss.ugc.aweme.QaUserInfo;
import com.ss.ugc.aweme.QuestionStickerStruct;
import com.ss.ugc.aweme.ReplyAuthorInfo;
import com.ss.ugc.aweme.ReplyToCommentStruct;
import defpackage.v2;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS609S0200000_33;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public class ACListenerS32S0300000_33 implements View.OnClickListener {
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
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS32S0300000_33 aCListenerS32S0300000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS32S0300000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0300000_33.class.getName());
            LIZ$0(aCListenerS32S0300000_33, view);
        }
    }

    public static final void onClick$1(ACListenerS32S0300000_33 aCListenerS32S0300000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS32S0300000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0300000_33.class.getName());
            LIZ$1(aCListenerS32S0300000_33, view);
        }
    }

    public static final void onClick$10(ACListenerS32S0300000_33 aCListenerS32S0300000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS32S0300000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0300000_33.class.getName());
            LIZ$10(aCListenerS32S0300000_33, view);
        }
    }

    public static final void onClick$2(ACListenerS32S0300000_33 aCListenerS32S0300000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS32S0300000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0300000_33.class.getName());
            LIZ$2(aCListenerS32S0300000_33, view);
        }
    }

    public static final void onClick$3(ACListenerS32S0300000_33 aCListenerS32S0300000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS32S0300000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0300000_33.class.getName());
            LIZ$3(aCListenerS32S0300000_33, view);
        }
    }

    public static final void onClick$4(ACListenerS32S0300000_33 aCListenerS32S0300000_33, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS32S0300000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0300000_33.class.getName());
            LIZ$4(aCListenerS32S0300000_33, view);
        }
    }

    public static final void onClick$5(ACListenerS32S0300000_33 aCListenerS32S0300000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS32S0300000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0300000_33.class.getName());
            LIZ$5(aCListenerS32S0300000_33, view);
        }
    }

    public static final void onClick$6(ACListenerS32S0300000_33 aCListenerS32S0300000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS32S0300000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0300000_33.class.getName());
            LIZ$6(aCListenerS32S0300000_33, view);
        }
    }

    public static final void onClick$7(ACListenerS32S0300000_33 aCListenerS32S0300000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS32S0300000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0300000_33.class.getName());
            LIZ$7(aCListenerS32S0300000_33, view);
        }
    }

    public static final void onClick$8(ACListenerS32S0300000_33 aCListenerS32S0300000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS32S0300000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0300000_33.class.getName());
            LIZ$8(aCListenerS32S0300000_33, view);
        }
    }

    public static final void onClick$9(ACListenerS32S0300000_33 aCListenerS32S0300000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS32S0300000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S0300000_33.class.getName());
            LIZ$9(aCListenerS32S0300000_33, view);
        }
    }

    public static void LIZ$0(ACListenerS32S0300000_33 aCListenerS32S0300000_33, View view) {
        String simpleName;
        QuestionInfo questionInfo;
        int iIntValue;
        long jLongValue;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS32S0300000_33.l0) && (questionInfo = ((QuestionAnswerDetailBottomSheet) aCListenerS32S0300000_33.l1).questionInfo) != null) {
            int questionType = questionInfo.getQuestionType();
            Integer questionSource = questionInfo.getQuestionSource();
            if (questionSource != null) {
                iIntValue = questionSource.intValue();
            } else {
                iIntValue = 0;
            }
            String questionText = questionInfo.getQuestionText();
            if (questionText == null) {
                questionText = "";
            }
            String questionId = questionInfo.getQuestionId();
            QaUserInfo qaUserInfo = new QaUserInfo();
            qaUserInfo.uid = questionInfo.getQuestionAuthorId();
            qaUserInfo.authorNickname = questionInfo.getQuestionAuthorNickname();
            QaCommentStruct questionComment = questionInfo.getQuestionComment();
            List<ReplyAuthorInfo> questionReplyList = questionInfo.getQuestionReplyList();
            Long totolReplyCount = questionInfo.getTotolReplyCount();
            if (totolReplyCount != null) {
                jLongValue = totolReplyCount.longValue();
            } else {
                jLongValue = 0;
            }
            QuestionInfoModel questionInfoModel = new QuestionInfoModel(questionId, questionText, questionType, iIntValue, true, qaUserInfo, null, questionReplyList, jLongValue, 0, questionComment, "wenda_detail", null);
            Context context = ((LinearLayout) aCListenerS32S0300000_33.l2).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            QuestionAnswerUtil.LIZIZ(context, questionInfoModel, "wenda_detail", ((QuestionAnswerDetailBottomSheet) aCListenerS32S0300000_33.l1).outerAwemeGid);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0300000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.qa.QuestionAnswerDetailBottomSheet$configBottomButton$lambda$28$lambda$26$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_following_qa_QuestionAnswerDetailBottomSheet$configBottomButton$lambda$28$lambda$26$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS32S0300000_33 aCListenerS32S0300000_33, View view) {
        DoubleColumnActivity doubleColumnActivity;
        C1679840thr c1679840thr = ((C14CP) aCListenerS32S0300000_33.l0).g;
        if (c1679840thr != null) {
            LottieAnimationView lottieAnimationView = c1679840thr.i;
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
            }
            View view2 = c1679840thr.h;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        ((C14CP) aCListenerS32S0300000_33.l0).LLLLJI((Aweme) aCListenerS32S0300000_33.l1);
        C1679860tht.LIZ = (Aweme) aCListenerS32S0300000_33.l1;
        AbstractC1672280tVf abstractC1672280tVfLIZ = C1672260tVd.LIZ(((C14CP) aCListenerS32S0300000_33.l0).c.LIZLLL);
        if (abstractC1672280tVfLIZ != null) {
            Aweme aweme = (Aweme) aCListenerS32S0300000_33.l1;
            abstractC1672280tVfLIZ.LIZIZ();
            abstractC1672280tVfLIZ.LIZ(aweme);
        }
        SmartImageView smartImageView = ((C14CQ) aCListenerS32S0300000_33.l2).a;
        C14CP c14cp = (C14CP) aCListenerS32S0300000_33.l0;
        Activity activity = c14cp.c.LIZ;
        String simpleName = null;
        if ((activity instanceof DoubleColumnActivity) && (doubleColumnActivity = (DoubleColumnActivity) activity) != null) {
            Aweme aweme2 = (Aweme) aCListenerS32S0300000_33.l1;
            c14cp.LLLLL(aweme2);
            doubleColumnActivity.Y3(5);
            doubleColumnActivity.X3(smartImageView, aweme2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0300000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.double_column.ada.BaseDoubleColumnAdapter$onBindViewHolder$4", "com_ss_android_ugc_aweme_feed_double_column_adapter_BaseDoubleColumnAdapter$onBindViewHolder$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS32S0300000_33 aCListenerS32S0300000_33, View view) {
        WeakReference<Surface> weakReference;
        Surface surface;
        String simpleName;
        ((FloatWindow) aCListenerS32S0300000_33.l0).LIZLLL();
        ((FeedFloatWindowConfig) aCListenerS32S0300000_33.l1).getFeedPIPViewModel().yZ("click_button");
        if (((FloatWindow) aCListenerS32S0300000_33.l0).LJIIJ()) {
            BaseFloatWindow.LJIIZILJ((FloatWindow) aCListenerS32S0300000_33.l0, false, false, 7);
        } else {
            FloatWindow floatWindow = (FloatWindow) aCListenerS32S0300000_33.l0;
            floatWindow.j = true;
            Aweme aweme = (Aweme) aCListenerS32S0300000_33.l2;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            if (floatWindow.LJIIIIZZ() && !floatWindow.LJIIJ() && (weakReference = floatWindow.o) != null && (surface = weakReference.get()) != null) {
                IPlayerManager playerManager = floatWindow.c.getPlayerManager();
                if (playerManager != null) {
                    playerManager.resumePlay();
                }
                IPlayerManager playerManager2 = floatWindow.c.getPlayerManager();
                if (playerManager2 != null) {
                    playerManager2.LJIIJ(surface);
                }
                if (C21629519e6.LJJJIL(aweme) || C21629519e6.LJIJI(aweme)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PIPC ResumeLoop() ");
                    sb.append(aweme.getAid());
                    ALog.i("slides_clip", StringBuilderCache.release(sb));
                    CommonHorizonView commonHorizonView = floatWindow.r;
                    if (commonHorizonView != null) {
                        commonHorizonView.resumeLoop();
                    }
                }
            }
        }
        FloatWindow floatWindow2 = (FloatWindow) aCListenerS32S0300000_33.l0;
        floatWindow2.e.postDelayed(new RunnableC1667940tOf(floatWindow2), 100L);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS32S0300000_33.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.pip.wi.FloatWindow$playOrPauseAction$1", "com_ss_android_ugc_aweme_pinch_pip_window_FloatWindow$playOrPauseAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS32S0300000_33 aCListenerS32S0300000_33, View view) {
        String simpleName;
        String eventType;
        MutableLiveData<Aweme> mutableLiveData;
        String str = ((EntButtonInfo) aCListenerS32S0300000_33.l0).schema;
        if (str != null) {
            PlayletVideoParam playletVideoParam = ((SeriesVideoPlayDetailPageFragment) aCListenerS32S0300000_33.l1).P0;
            if (playletVideoParam == null || (eventType = playletVideoParam.getEventType()) == null) {
                eventType = "";
            }
            String strLJJIFFI = C1697090u9g.LJJIFFI(str, eventType, ((SeriesVideoPlayDetailPageFragment) aCListenerS32S0300000_33.l1).z4, (HashMap) aCListenerS32S0300000_33.l2, 28);
            if (strLJJIFFI != null) {
                SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment = (SeriesVideoPlayDetailPageFragment) aCListenerS32S0300000_33.l1;
                C1694470u5S.LIZIZ.LIZ(seriesVideoPlayDetailPageFragment.getActivity(), strLJJIFFI, null, new HashMap<>(), seriesVideoPlayDetailPageFragment.z4, null, null);
                SeriesRefreshVM seriesRefreshVM = (SeriesRefreshVM) seriesVideoPlayDetailPageFragment.o4.getValue();
                if (seriesRefreshVM != null && (mutableLiveData = seriesRefreshVM.f) != null) {
                    mutableLiveData.setValue(seriesVideoPlayDetailPageFragment.z4);
                }
                seriesVideoPlayDetailPageFragment.EW("ce_vmembercontent_button_click");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0300000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.poc.SeriesVideoPlayDetailPageFragment$updateRightTopSkipAd$1", "com_ss_android_ugc_aweme_playlet_pocket_SeriesVideoPlayDetailPageFragment$updateRightTopSkipAd$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS32S0300000_33 aCListenerS32S0300000_33, View view) {
        String str;
        String str2;
        FragmentActivity fragmentActivity;
        SeriesViewModel seriesViewModel;
        EntButtonInfo entButtonInfo = (EntButtonInfo) aCListenerS32S0300000_33.l0;
        String simpleName = null;
        if (entButtonInfo != null && (str = entButtonInfo.schema) != null) {
            PlayletAdBottomPresenter playletAdBottomPresenter = (PlayletAdBottomPresenter) aCListenerS32S0300000_33.l1;
            C1694870u66 c1694870u66 = playletAdBottomPresenter.A;
            if (c1694870u66 == null || (seriesViewModel = c1694870u66.e) == null || (str2 = seriesViewModel.w) == null) {
                str2 = "";
            }
            String strLJJIFFI = C1697090u9g.LJJIFFI(str, str2, playletAdBottomPresenter.B, (HashMap) aCListenerS32S0300000_33.l2, 28);
            if (strLJJIFFI != null) {
                PlayletAdBottomPresenter playletAdBottomPresenter2 = (PlayletAdBottomPresenter) aCListenerS32S0300000_33.l1;
                C1694470u5S c1694470u5S = C1694470u5S.LIZIZ;
                C1694870u66 c1694870u662 = playletAdBottomPresenter2.A;
                if (c1694870u662 != null) {
                    fragmentActivity = c1694870u662.a;
                } else {
                    fragmentActivity = null;
                }
                c1694470u5S.LIZ(fragmentActivity, strLJJIFFI, null, new HashMap<>(), playletAdBottomPresenter2.B, null, null);
                ((SeriesRefreshVM) playletAdBottomPresenter2.D.getValue()).f.getValue();
                playletAdBottomPresenter2.X("ce_vmembercontent_button_click");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0300000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.poc.mod.PlayletAdBottomPresenter$showSkipAdEntrance$listener$1", "com_ss_android_ugc_aweme_playlet_pocket_module_PlayletAdBottomPresenter$showSkipAdEntrance$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS32S0300000_33 aCListenerS32S0300000_33, View view) {
        String simpleName;
        aCListenerS32S0300000_33.getClass();
        try {
            BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
            Uri uriForFile = UriUtil.getUriForFile((Context) aCListenerS32S0300000_33.l1, new File(((BdpMediaEntity) aCListenerS32S0300000_33.l0).path), hostInfo.getFileProvider());
            C1782180wMv c1782180wMv = (C1782180wMv) aCListenerS32S0300000_33.l2;
            c1782180wMv.startActivity(UriUtil.generateViewFileIntent(c1782180wMv.getContext(), uriForFile, "video/*"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.med.cho3.v.BdpMediaPreviewItemFragment$1", "com_bytedance_bdp_appbase_media_chooser_view_BdpMediaPreviewItemFragment$1__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0300000_33.toString());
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
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.app.med.cho3.v.BdpMediaPreviewItemFragment$1", "com_bytedance_bdp_appbase_media_chooser_view_BdpMediaPreviewItemFragment$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS32S0300000_33 aCListenerS32S0300000_33, View view) {
        View renderView;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        C1701930uHU c1701930uHUAl1;
        List<C2Model> list;
        QArchLiveData<Boolean> qArchLiveData;
        View renderView2;
        FragmentActivity fragmentActivity;
        InterfaceC1684120tol interfaceC1684120tolLIZJ2;
        aCListenerS32S0300000_33.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.LIZ(view, 300L)) {
            Intrinsics.checkNotNull(view);
            if (CompilationDistributionStyleExperiment.LIZ() && C1699130uCy.LJ((Aweme) aCListenerS32S0300000_33.l0)) {
                LandscapeSwitchPresenter landscapeSwitchPresenter = (LandscapeSwitchPresenter) aCListenerS32S0300000_33.l1;
                Aweme aweme = (Aweme) aCListenerS32S0300000_33.l0;
                InterfaceC1684230tow interfaceC1684230tow = landscapeSwitchPresenter.a;
                if (interfaceC1684230tow != null && (interfaceC1684120tolLIZJ2 = interfaceC1684230tow.LIZJ()) != null) {
                    renderView2 = interfaceC1684120tolLIZJ2.getRenderView();
                } else {
                    renderView2 = null;
                }
                if (aweme != null && (fragmentActivity = (FragmentActivity) landscapeSwitchPresenter.getQContext().activityNullable()) != null) {
                    LandscapeNavigator landscapeNavigator = new LandscapeNavigator(fragmentActivity, "homepage_mediumvideo");
                    landscapeNavigator.LIZLLL = new ALambdaS609S0200000_33(landscapeSwitchPresenter, fragmentActivity, 7);
                    landscapeNavigator.LJ = new ALambdaS970S0100000_33(landscapeSwitchPresenter, 51);
                    landscapeNavigator.LJFF = new ALambdaS885S0100000_1(aweme, 225);
                    LandscapeNavigator.LIZIZ(landscapeNavigator, aweme, false, renderView2, null, false, 24);
                }
            } else {
                final LandscapeSwitchPresenter landscapeSwitchPresenter2 = (LandscapeSwitchPresenter) aCListenerS32S0300000_33.l1;
                final Aweme aweme2 = (Aweme) aCListenerS32S0300000_33.l0;
                InterfaceC1684230tow interfaceC1684230tow2 = landscapeSwitchPresenter2.a;
                if (interfaceC1684230tow2 != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow2.LIZJ()) != null) {
                    renderView = interfaceC1684120tolLIZJ.getRenderView();
                } else {
                    renderView = null;
                }
                FragmentActivity fragmentActivity2 = (FragmentActivity) landscapeSwitchPresenter2.getQContext().activityNullable();
                if (fragmentActivity2 != null) {
                    LandscapeNavigator landscapeNavigator2 = new LandscapeNavigator(fragmentActivity2, "homepage_mediumvideo");
                    landscapeNavigator2.LIZLLL = new ALambdaS609S0200000_33(landscapeSwitchPresenter2, fragmentActivity2, 8);
                    landscapeNavigator2.LJFF = new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.card.playable.control.LandscapeSwitchPresenter$gotoLandscapePageInner$1$navigator$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                            Map<String, String> mapLJII;
                            QArchLiveData<Boolean> qArchLiveData2;
                            Boolean value;
                            String str;
                            QArchLiveData<Boolean> qArchLiveData3;
                            EventMapBuilder builder = eventMapBuilder;
                            Intrinsics.checkNotNullParameter(builder, "builder");
                            for (Map.Entry entry : ((LinkedHashMap) MLVideoCommonMobExtentionsKt.LJFF(aweme2, "homepage_mediumvideo")).entrySet()) {
                                if (!Intrinsics.areEqual(entry.getKey(), "item_duration")) {
                                    builder.appendParam((String) entry.getKey(), (String) entry.getValue());
                                }
                            }
                            C1686390tsQ c1686390tsQ = (C1686390tsQ) landscapeSwitchPresenter2.c.getValue();
                            if (c1686390tsQ != null && (qArchLiveData2 = c1686390tsQ.c) != null && Intrinsics.areEqual(qArchLiveData2.getValue(), Boolean.TRUE)) {
                                C1686390tsQ c1686390tsQ2 = (C1686390tsQ) landscapeSwitchPresenter2.c.getValue();
                                if (c1686390tsQ2 != null && (qArchLiveData3 = c1686390tsQ2.d) != null) {
                                    value = qArchLiveData3.getValue();
                                } else {
                                    value = null;
                                }
                                if (Intrinsics.areEqual(value, Boolean.TRUE)) {
                                    str = "auto_switch_to_page";
                                } else {
                                    str = "switch_to_page";
                                }
                                builder.appendParam("small_window_enter_method", str);
                            }
                            builder.appendParam("enter_method", "click");
                            Aweme aweme3 = aweme2;
                            if (aweme3 != null && C1697090u9g.LJIIJJI(aweme3) && (mapLJII = C1697090u9g.LJII("homepage_mediumvideo", "click_landscape", null, aweme2, null, Boolean.FALSE)) != null) {
                                builder.appendParam(mapLJII);
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    landscapeNavigator2.LJ = new ALambdaS609S0200000_33(aweme2, landscapeSwitchPresenter2, 9);
                    C2384211IEu c2384211IEu = C2384211IEu.LIZIZ;
                    LandscapeNavigator.LIZIZ(landscapeNavigator2, aweme2, false, renderView, null, !c2384211IEu.LJIIIZ(), 8);
                    if (c2384211IEu.LJIIIZ()) {
                        C1689430txK.LIZIZ();
                    }
                }
            }
            C1686390tsQ c1686390tsQ = (C1686390tsQ) ((LandscapeSwitchPresenter) aCListenerS32S0300000_33.l1).c.getValue();
            int iIndexOf = 0;
            if ((c1686390tsQ == null || (qArchLiveData = c1686390tsQ.k) == null || !Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) && C1B5V.LIZJ((Aweme) aCListenerS32S0300000_33.l0)) {
                Aweme aweme3 = (Aweme) aCListenerS32S0300000_33.l0;
                QModel model = (QModel) aCListenerS32S0300000_33.l2;
                Intrinsics.checkNotNullParameter(model, "model");
                C1B52 c1b52 = C1B5V.LJII;
                if (c1b52 != null && (c1701930uHUAl1 = c1b52.al1()) != null && (list = c1701930uHUAl1.LIZJ) != null) {
                    iIndexOf = list.indexOf(model);
                }
                C1B5V.LIZJ = new C1688640tw3(aweme3, iIndexOf);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0300000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.car.pla5.con7.LandscapeSwitchPresenter$onBind$$inlined$debounceClickListener$default$1", "com_ss_android_ugc_aweme_ml_video_channel_card_playable_control_LandscapeSwitchPresenter$onBind$$inlined$debounceClickListener$default$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$3(Y.ACListenerS32S0300000_33 r13, android.view.View r14) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS32S0300000_33.LIZ$3(Y.ACListenerS32S0300000_33, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$4(Y.ACListenerS32S0300000_33 r29, android.view.View r30) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS32S0300000_33.LIZ$4(Y.ACListenerS32S0300000_33, android.view.View):void");
    }

    public static void LIZ$8(ACListenerS32S0300000_33 aCListenerS32S0300000_33, View view) {
        String simpleName;
        FragmentManager supportFragmentManager;
        String str;
        String aid;
        String uid;
        User user;
        QuestionInfo questionInfo;
        String string;
        String str2;
        String str3;
        String str4;
        boolean z;
        UrlModel urlModel;
        VideoReplyStruct videoReplyStruct;
        int i;
        Long lValueOf;
        List<ReplyAuthorInfo> list;
        Long lValueOf2;
        VideoReplyStruct videoReplyStruct2;
        VideoReplyStruct videoReplyStruct3;
        List<ReplyAuthorInfo> list2;
        Integer numValueOf;
        String str5;
        int i2;
        String str6;
        String str7;
        Integer numValueOf2;
        String str8;
        QaCommentStruct qaCommentStruct;
        List<ReplyAuthorInfo> list3;
        Long lValueOf3;
        QaUserInfo qaUserInfo;
        QaUserInfo qaUserInfo2;
        List<ReplyAuthorInfo> list4;
        C1665280tKN c1665280tKN;
        FragmentActivity fragmentActivity;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS32S0300000_33.l0)) {
            C1680500tiv c1680500tiv = (C1680500tiv) aCListenerS32S0300000_33.l1;
            if (c1680500tiv.d != null) {
                Context context = c1680500tiv.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                InteractStickerStruct stickerStruct = (InteractStickerStruct) aCListenerS32S0300000_33.l2;
                C1680500tiv c1680500tiv2 = (C1680500tiv) aCListenerS32S0300000_33.l1;
                InteractStickerParams interactStickerParams = c1680500tiv2.c;
                Aweme aweme = c1680500tiv2.a;
                boolean z2 = c1680500tiv2.f;
                Intrinsics.checkNotNullParameter(stickerStruct, "stickerStruct");
                Activity activityByContext = ActivityUtil.INSTANCE.getActivityByContext(context);
                if ((activityByContext instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityByContext) != null) {
                    supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                } else {
                    supportFragmentManager = null;
                }
                if (interactStickerParams != null && (c1665280tKN = interactStickerParams.LJIJI) != null) {
                    str = c1665280tKN.LIZ;
                } else {
                    str = null;
                }
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    if (interactStickerParams != null) {
                        aid = interactStickerParams.LIZLLL;
                    } else {
                        aid = null;
                    }
                }
                if (aweme == null || (uid = aweme.getAuthorUid()) == null) {
                    if (interactStickerParams != null && (user = interactStickerParams.LIZJ) != null) {
                        uid = user.getUid();
                    } else {
                        uid = null;
                    }
                }
                if (!z2) {
                    QuestionStickerStruct questionStickerStruct = stickerStruct.questionInfo;
                    if (questionStickerStruct != null) {
                        Intrinsics.checkNotNull(questionStickerStruct);
                        String curUserId = AccountProxyService.userService().getCurUserId();
                        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                        if (C1680510tiw.LIZ(questionStickerStruct, curUserId)) {
                            C320310CaI c320310CaI = new C320310CaI(null, null);
                            ArrayList arrayList = new ArrayList();
                            QuestionStickerStruct questionStickerStruct2 = stickerStruct.questionInfo;
                            if (questionStickerStruct2 != null && (list4 = questionStickerStruct2.replyAuthorInfoList) != null) {
                                for (ReplyAuthorInfo replyAuthorInfo : list4) {
                                    arrayList.add(new C2222008gR(replyAuthorInfo.id, replyAuthorInfo.itemId, replyAuthorInfo.avatar));
                                }
                            }
                            c320310CaI.LIZ(arrayList);
                            ArrayList arrayList2 = new ArrayList();
                            if (aid != null) {
                                arrayList2.add(0, Long.valueOf(Long.parseLong(aid)));
                            }
                            c320310CaI.LIZIZ(arrayList2);
                            questionInfo = new QuestionInfo();
                            QuestionStickerStruct questionStickerStruct3 = stickerStruct.questionInfo;
                            if (questionStickerStruct3 != null) {
                                numValueOf = Integer.valueOf(questionStickerStruct3.questionSource);
                            } else {
                                numValueOf = null;
                            }
                            questionInfo.setQuestionSource(numValueOf);
                            QuestionStickerStruct questionStickerStruct4 = stickerStruct.questionInfo;
                            if (questionStickerStruct4 != null) {
                                str5 = questionStickerStruct4.questionId;
                            } else {
                                str5 = null;
                            }
                            Intrinsics.checkNotNull(str5);
                            questionInfo.setQuestionId(str5);
                            QuestionStickerStruct questionStickerStruct5 = stickerStruct.questionInfo;
                            if (questionStickerStruct5 != null) {
                                i2 = questionStickerStruct5.questionType;
                            } else {
                                i2 = 1;
                            }
                            questionInfo.setQuestionType(i2);
                            QuestionStickerStruct questionStickerStruct6 = stickerStruct.questionInfo;
                            if (questionStickerStruct6 != null && (qaUserInfo2 = questionStickerStruct6.questionAuthorInfo) != null) {
                                str6 = qaUserInfo2.authorNickname;
                            } else {
                                str6 = null;
                            }
                            questionInfo.setQuestionAuthorNickname(str6);
                            QuestionStickerStruct questionStickerStruct7 = stickerStruct.questionInfo;
                            if (questionStickerStruct7 != null) {
                                str7 = questionStickerStruct7.questionText;
                            } else {
                                str7 = null;
                            }
                            questionInfo.setQuestionText(str7);
                            QuestionStickerStruct questionStickerStruct8 = stickerStruct.questionInfo;
                            if (questionStickerStruct8 != null) {
                                numValueOf2 = Integer.valueOf(questionStickerStruct8.questionReviewStatus);
                            } else {
                                numValueOf2 = null;
                            }
                            Intrinsics.checkNotNull(numValueOf2);
                            questionInfo.setQuestionReviewStatus(numValueOf2.intValue());
                            QuestionStickerStruct questionStickerStruct9 = stickerStruct.questionInfo;
                            if (questionStickerStruct9 != null && (qaUserInfo = questionStickerStruct9.questionAuthorInfo) != null) {
                                str8 = qaUserInfo.uid;
                            } else {
                                str8 = null;
                            }
                            questionInfo.setQuestionAuthorId(str8);
                            QuestionStickerStruct questionStickerStruct10 = stickerStruct.questionInfo;
                            if (questionStickerStruct10 != null) {
                                qaCommentStruct = questionStickerStruct10.questionComment;
                            } else {
                                qaCommentStruct = null;
                            }
                            questionInfo.setQuestionComment(qaCommentStruct);
                            questionInfo.setExtraData(GsonUtil.toJson(c320310CaI));
                            QuestionStickerStruct questionStickerStruct11 = stickerStruct.questionInfo;
                            if (questionStickerStruct11 != null) {
                                list3 = questionStickerStruct11.replyAuthorInfoList;
                            } else {
                                list3 = null;
                            }
                            questionInfo.setQuestionReplyList(list3);
                            if (stickerStruct.questionInfo != null) {
                                lValueOf3 = Long.valueOf(r0.totalReplyCnt);
                            } else {
                                lValueOf3 = null;
                            }
                            questionInfo.setTotolReplyCount(lValueOf3);
                        }
                    }
                } else {
                    C320310CaI c320310CaI2 = new C320310CaI(null, null);
                    ArrayList arrayList3 = new ArrayList();
                    ReplyToCommentStruct replyToCommentStruct = stickerStruct.replyToComment;
                    if (replyToCommentStruct != null && (list2 = replyToCommentStruct.authorInfoList) != null) {
                        for (ReplyAuthorInfo replyAuthorInfo2 : list2) {
                            arrayList3.add(new C2222008gR(replyAuthorInfo2.id, replyAuthorInfo2.itemId, replyAuthorInfo2.avatar));
                        }
                    }
                    c320310CaI2.LIZ(arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    if (aid != null) {
                        arrayList4.add(0, Long.valueOf(Long.parseLong(aid)));
                    }
                    c320310CaI2.LIZIZ(arrayList4);
                    questionInfo = new QuestionInfo();
                    if (interactStickerParams == null || (videoReplyStruct3 = interactStickerParams.LJIJJ) == null || (string = Long.valueOf(videoReplyStruct3.getCommentId()).toString()) == null) {
                        string = "";
                    }
                    questionInfo.setQuestionId(string);
                    questionInfo.setQuestionType(0);
                    questionInfo.setQuestionSource(2);
                    ReplyToCommentStruct replyToCommentStruct2 = stickerStruct.replyToComment;
                    if (replyToCommentStruct2 != null) {
                        str2 = replyToCommentStruct2.commentAuthorNickname;
                    } else {
                        str2 = null;
                    }
                    questionInfo.setQuestionAuthorNickname(str2);
                    ReplyToCommentStruct replyToCommentStruct3 = stickerStruct.replyToComment;
                    if (replyToCommentStruct3 != null) {
                        str3 = replyToCommentStruct3.commentText;
                    } else {
                        str3 = null;
                    }
                    questionInfo.setQuestionText(str3);
                    QaCommentStruct qaCommentStruct2 = new QaCommentStruct();
                    ReplyToCommentStruct replyToCommentStruct4 = stickerStruct.replyToComment;
                    if (replyToCommentStruct4 != null) {
                        str4 = replyToCommentStruct4.commentText;
                    } else {
                        str4 = null;
                    }
                    qaCommentStruct2.commentText = str4;
                    if (replyToCommentStruct4 != null && replyToCommentStruct4.commentDeleted) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qaCommentStruct2.commentDeleted = z;
                    if (replyToCommentStruct4 != null) {
                        urlModel = replyToCommentStruct4.commentSticker;
                    } else {
                        urlModel = null;
                    }
                    qaCommentStruct2.commentSticker = urlModel;
                    questionInfo.setQuestionComment(qaCommentStruct2);
                    questionInfo.setExtraData(GsonUtil.toJson(c320310CaI2));
                    if (interactStickerParams != null) {
                        videoReplyStruct = interactStickerParams.LJIJJ;
                    } else {
                        videoReplyStruct = null;
                    }
                    questionInfo.setVideoReplyStruct(videoReplyStruct);
                    ReplyToCommentStruct replyToCommentStruct5 = stickerStruct.replyToComment;
                    if (replyToCommentStruct5 != null && replyToCommentStruct5.commentDeleted) {
                        i = 5;
                    } else {
                        i = 1;
                    }
                    questionInfo.setQuestionReviewStatus(i);
                    if (interactStickerParams != null && (videoReplyStruct2 = interactStickerParams.LJIJJ) != null) {
                        lValueOf = Long.valueOf(videoReplyStruct2.replyUserId);
                    } else {
                        lValueOf = null;
                    }
                    questionInfo.setQuestionAuthorId(String.valueOf(lValueOf));
                    ReplyToCommentStruct replyToCommentStruct6 = stickerStruct.replyToComment;
                    if (replyToCommentStruct6 != null) {
                        list = replyToCommentStruct6.authorInfoList;
                    } else {
                        list = null;
                    }
                    questionInfo.setQuestionReplyList(list);
                    ReplyToCommentStruct replyToCommentStruct7 = stickerStruct.replyToComment;
                    if (replyToCommentStruct7 != null) {
                        lValueOf2 = Long.valueOf(replyToCommentStruct7.totalReply);
                    } else {
                        lValueOf2 = null;
                    }
                    questionInfo.setTotolReplyCount(lValueOf2);
                }
                if (supportFragmentManager != null) {
                    C550590Lbq.LIZ.LIZLLL(supportFragmentManager, questionInfo, str, aid, uid);
                }
            }
            ((C1680500tiv) aCListenerS32S0300000_33.l1).LIZ("other");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S0300000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.rep5.com4.ConsumeQaCommentStickerView$bindData$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_sticker_reply_comment_ConsumeQaCommentStickerView$bindData$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS32S0300000_33 r22, android.view.View r23) {
        /*
            Method dump skipped, instructions count: 1360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS32S0300000_33.LIZ$1(Y.ACListenerS32S0300000_33, android.view.View):void");
    }

    public ACListenerS32S0300000_33(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj3;
        this.l2 = obj2;
    }
}
