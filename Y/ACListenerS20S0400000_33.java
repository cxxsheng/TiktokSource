package Y;

import X.AnonymousClass1463;
import X.C0XNL;
import X.C1351460lAD;
import X.C1666480tMJ;
import X.C1669780tRd;
import X.C1695010u6K;
import X.C1696090u84;
import X.C1696930u9Q;
import X.C1697090u9g;
import X.C1697370uA8;
import X.C1697550uAQ;
import X.C1697600uAV;
import X.C16EO;
import X.C193I;
import X.C549080LYp;
import X.RunnableC1669790tRe;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.coremedia.iso.boxes.FreeBox;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.exp.PlayletFeedInsertAdExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import com.ss.android.ugc.aweme.playlet.feed.bottom.btn.presenter.PlayletBtnPresenter;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowVM;
import com.ss.android.ugc.aweme.playlet.videodetail.enter.PlayletBottomBarEnterOptExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.reply.comment.ConsumeCommentStickerOldView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.BtnActionInfo;
import com.ss.ugc.aweme.BtnUnit;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import com.ss.ugc.aweme.CommonBtnInfoStruct;
import com.ss.ugc.aweme.ReplyToCommentStruct;
import com.ss.ugc.aweme.SeriesPlayDetailInfo;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class ACListenerS20S0400000_33 implements View.OnClickListener {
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
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS20S0400000_33 aCListenerS20S0400000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS20S0400000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0400000_33.class.getName());
            LIZ$0(aCListenerS20S0400000_33, view);
        }
    }

    public static final void onClick$1(ACListenerS20S0400000_33 aCListenerS20S0400000_33, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS20S0400000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0400000_33.class.getName());
            LIZ$1(aCListenerS20S0400000_33, view);
        }
    }

    public static final void onClick$2(ACListenerS20S0400000_33 aCListenerS20S0400000_33, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS20S0400000_33, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0400000_33.class.getName());
            LIZ$2(aCListenerS20S0400000_33, view);
        }
    }

    public static void LIZ$2(ACListenerS20S0400000_33 aCListenerS20S0400000_33, View view) {
        String str;
        String simpleName;
        Aweme aweme = (Aweme) aCListenerS20S0400000_33.l0;
        if (aweme == null || !aweme.isDelete()) {
            ReplyToCommentStruct replyToCommentStruct = ((InteractStickerStruct) aCListenerS20S0400000_33.l1).replyToComment;
            if (replyToCommentStruct != null && replyToCommentStruct.commentDeleted) {
                Context context = ((ConsumeCommentStickerOldView) aCListenerS20S0400000_33.l2).getContext();
                ReplyToCommentStruct replyToCommentStruct2 = ((InteractStickerStruct) aCListenerS20S0400000_33.l1).replyToComment;
                if (replyToCommentStruct2 == null || (str = replyToCommentStruct2.commentText) == null) {
                    str = "此评论已被删除";
                }
                DmtToast.makeNeutralToast(context, str).show();
            } else {
                ConsumeCommentStickerOldView consumeCommentStickerOldView = (ConsumeCommentStickerOldView) aCListenerS20S0400000_33.l2;
                C1666480tMJ c1666480tMJ = consumeCommentStickerOldView.e;
                if (c1666480tMJ != null) {
                    Context context2 = consumeCommentStickerOldView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    c1666480tMJ.LIZ(context2, ((ConsumeCommentStickerOldView) aCListenerS20S0400000_33.l2).d, (InteractStickerParams) aCListenerS20S0400000_33.l3);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0400000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.rep5.com4.ConsumeCommentStickerOldView$bindData$1", "com_ss_android_ugc_aweme_sticker_reply_comment_ConsumeCommentStickerOldView$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS20S0400000_33 aCListenerS20S0400000_33, View view) {
        String simpleName;
        int i;
        aCListenerS20S0400000_33.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C1669780tRd c1669780tRd = (C1669780tRd) aCListenerS20S0400000_33.l0;
            c1669780tRd.getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", c1669780tRd.h);
            eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(c1669780tRd.LJJIJLIJ()));
            eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(c1669780tRd.LJJIJLIJ()));
            eventMapBuilderNewBuilder.appendParam("show_type", 1);
            eventMapBuilderNewBuilder.appendParam("is_pad_landscape", IPadCommonServiceDelegate.INSTANCE.LJJIIJZLJL());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("more_active_icon_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedPadMorePresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedPadMorePresenter", "mobMoreIconClick", "()V", "0");
            if (((LongPressLayout) aCListenerS20S0400000_33.l1) != null && PadLongPressSpeedExperiment.LIZ().LJIIJ() == 1) {
                C1669780tRd.q = SystemClock.uptimeMillis();
                C1669780tRd c1669780tRd2 = (C1669780tRd) aCListenerS20S0400000_33.l0;
                View view2 = (View) aCListenerS20S0400000_33.l2;
                c1669780tRd2.getClass();
                C1669780tRd.r = C1669780tRd.LJJJJLI(view2);
                LongPressLayout longPressLayout = (LongPressLayout) aCListenerS20S0400000_33.l1;
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(((View) aCListenerS20S0400000_33.l3).getX());
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(((View) aCListenerS20S0400000_33.l3).getY());
                longPressLayout.a = iRoundToInt;
                longPressLayout.b = iRoundToInt2;
                Worker.postMain(longPressLayout.y, 0);
                RunnableC1669790tRe runnableC1669790tRe = C1669780tRd.s;
                ThreadUtils.LIZ(runnableC1669790tRe);
                ThreadUtils.LIZJ(500L, runnableC1669790tRe);
            } else {
                C1669780tRd c1669780tRd3 = (C1669780tRd) aCListenerS20S0400000_33.l0;
                Context context = view.getContext();
                c1669780tRd3.getClass();
                if (context instanceof IMainActivity) {
                    i = 1;
                } else if (context instanceof AnonymousClass1463) {
                    i = 2;
                } else {
                    i = -1;
                }
                C1351460lAD c1351460lAD = new C1351460lAD(true, i, 0, view.getContext().hashCode());
                c1351460lAD.LJIIJ = "long_press";
                c1351460lAD.LJII = true;
                c1351460lAD.LJIIJJI = ((C1669780tRd) aCListenerS20S0400000_33.l0).LJJIJLIJ();
                c1351460lAD.LJIIIIZZ = System.currentTimeMillis();
                C1669780tRd c1669780tRd4 = (C1669780tRd) aCListenerS20S0400000_33.l0;
                View view3 = (View) aCListenerS20S0400000_33.l2;
                c1669780tRd4.getClass();
                c1351460lAD.LJIIL = C1669780tRd.LJJJJLI(view3);
                EventBusWrapper.post(c1351460lAD);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0400000_33.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedPadMorePresenter$onAsyncBind$1$1", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedPadMorePresenter$onAsyncBind$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS20S0400000_33 aCListenerS20S0400000_33, View view) throws JSONException {
        String simpleName;
        boolean z;
        String eventType;
        Aweme aweme;
        VideoItemParams videoItemParamsLJJIZ;
        Fragment fragment;
        String eventType2;
        String str;
        Aweme aweme2;
        FeedParam feedParamLJJ;
        String strLIZ;
        C1695010u6K c1695010u6K;
        Context context;
        String str2;
        String playletSchemaTransferParams;
        String playletSchemaBizParam;
        String str3;
        String str4;
        String strLl1;
        String seriesId;
        String str5;
        String str6;
        SeriesFlowVM seriesFlowVM;
        SeriesStatsStruct seriesStatsStruct;
        SeriesStatsStruct seriesStatsStruct2;
        CommonBtnBasicInfoStruct commonBtnBasicInfoStruct;
        List<BtnUnit> list;
        BtnUnit btnUnit;
        BtnActionInfo btnActionInfo;
        VideoItemParams videoItemParamsLJJIZ2;
        MutableLiveData<Boolean> mutableLiveData;
        String eventType3;
        VideoItemParams videoItemParams = (VideoItemParams) aCListenerS20S0400000_33.l0;
        if (videoItemParams != null) {
            Aweme aweme3 = videoItemParams.getAweme();
            if (aweme3 != null && aweme3.isSeriesContinueAdAweme()) {
                z = true;
            } else {
                z = false;
            }
            String str7 = "";
            if (z) {
                PlayletBtnPresenter playletBtnPresenter = (PlayletBtnPresenter) aCListenerS20S0400000_33.l1;
                VideoItemParams videoItemParams2 = (VideoItemParams) aCListenerS20S0400000_33.l0;
                View view2 = (View) aCListenerS20S0400000_33.l2;
                CommonBtnInfoStruct commonBtnInfoStruct = (CommonBtnInfoStruct) aCListenerS20S0400000_33.l3;
                playletBtnPresenter.LJJL(videoItemParams2, commonBtnInfoStruct, "skip_ad_button");
                JSONObject jSONObjectLJJJJZ = playletBtnPresenter.LJJJJZ(videoItemParams2, commonBtnInfoStruct, "skip_ad_button");
                if (videoItemParams2 != null && (eventType3 = videoItemParams2.getEventType()) != null) {
                    str7 = eventType3;
                }
                C1697090u9g.LJIILLIIL(str7, "ce_adpage_playlet_bar_click", jSONObjectLJJJJZ, true, videoItemParams2.getAweme());
                if (PlayletFeedInsertAdExp.LIZIZ().LJ() == 0) {
                    C1697370uA8 c1697370uA8 = playletBtnPresenter.f11630t;
                    if (c1697370uA8 != null) {
                        c1697370uA8.e = "ad_skip_btn";
                        MutableLiveData<Boolean> mutableLiveData2 = c1697370uA8.d;
                        if (mutableLiveData2 != null) {
                            mutableLiveData2.setValue(Boolean.TRUE);
                        }
                    }
                    C1697370uA8 c1697370uA82 = playletBtnPresenter.f11630t;
                    if (c1697370uA82 != null && (mutableLiveData = c1697370uA82.a) != null) {
                        mutableLiveData.setValue(Boolean.TRUE);
                    }
                } else {
                    C1697370uA8 c1697370uA83 = playletBtnPresenter.f11630t;
                    if (c1697370uA83 != null) {
                        c1697370uA83.e = "ad_skip_btn";
                        MutableLiveData<Boolean> mutableLiveData3 = c1697370uA83.d;
                        if (mutableLiveData3 != null) {
                            mutableLiveData3.setValue(Boolean.TRUE);
                        }
                    }
                    playletBtnPresenter.LJJJZ(view2, false);
                }
            } else {
                PlayletBtnPresenter playletBtnPresenter2 = (PlayletBtnPresenter) aCListenerS20S0400000_33.l1;
                VideoItemParams videoItemParams3 = (VideoItemParams) aCListenerS20S0400000_33.l0;
                View bar = (View) aCListenerS20S0400000_33.l2;
                CommonBtnInfoStruct commonBtnInfoStruct2 = (CommonBtnInfoStruct) aCListenerS20S0400000_33.l3;
                playletBtnPresenter2.getClass();
                Intrinsics.checkNotNullParameter(videoItemParams3, "videoItemParams");
                Intrinsics.checkNotNullParameter(bar, "bar");
                playletBtnPresenter2.LJJL(videoItemParams3, commonBtnInfoStruct2, "no_button");
                VideoItemParams videoItemParamsLJJIZ3 = playletBtnPresenter2.LJJIZ();
                if (videoItemParamsLJJIZ3 != null) {
                    eventType = videoItemParamsLJJIZ3.getEventType();
                } else {
                    eventType = null;
                }
                if (TextUtils.equals(eventType, "general_search")) {
                    if ((bar.getContext() instanceof DetailActivity) && PlayletBottomBarEnterOptExperiment.LIZ() && (videoItemParamsLJJIZ2 = playletBtnPresenter2.LJJIZ()) != null) {
                        C1696930u9Q.LIZJ(videoItemParamsLJJIZ2);
                    }
                } else {
                    if (PlayletBottomBarEnterOptExperiment.LIZ() && (videoItemParamsLJJIZ = playletBtnPresenter2.LJJIZ()) != null) {
                        C1696930u9Q.LIZJ(videoItemParamsLJJIZ);
                    }
                    VideoItemParams videoItemParamsLJJIZ4 = playletBtnPresenter2.LJJIZ();
                    if (videoItemParamsLJJIZ4 != null && (aweme = videoItemParamsLJJIZ4.getAweme()) != null && aweme.grantByStrategyConfig != null) {
                        C1696090u84.LIZ = aweme;
                    }
                }
                if (C193I.LJIIIIZZ(videoItemParams3.getAweme())) {
                    FeedRawAdLogServiceImpl.LJLLI().LJJLI(bar.getContext(), videoItemParams3.getAweme(), "click", "bar", null);
                }
                if (videoItemParams3.getAweme().isSeriesContinueAdAweme()) {
                    JSONObject jSONObjectLJJJJZ2 = playletBtnPresenter2.LJJJJZ(videoItemParams3, commonBtnInfoStruct2, "no_button");
                    String eventType4 = videoItemParams3.getEventType();
                    if (eventType4 != null) {
                        str7 = eventType4;
                    }
                    C1697090u9g.LJIILLIIL(str7, "ce_adpage_playlet_bar_click", jSONObjectLJJJJZ2, true, videoItemParams3.getAweme());
                    C1697370uA8 c1697370uA84 = playletBtnPresenter2.f11630t;
                    if (c1697370uA84 != null) {
                        c1697370uA84.e = "go_to_inner_feed_from_bar";
                        MutableLiveData<Boolean> mutableLiveData4 = c1697370uA84.d;
                        if (mutableLiveData4 != null) {
                            mutableLiveData4.setValue(Boolean.TRUE);
                        }
                    }
                    playletBtnPresenter2.LJJJZ(bar, true);
                } else {
                    Context context2 = bar.getContext();
                    if (context2 != null) {
                        if (bar.getContext() != null) {
                            VideoItemParams videoItemParamsLJJIZ5 = playletBtnPresenter2.LJJIZ();
                            if (videoItemParamsLJJIZ5 != null) {
                                fragment = videoItemParamsLJJIZ5.fragment;
                            } else {
                                fragment = null;
                            }
                            VideoItemParams videoItemParamsLJJIZ6 = playletBtnPresenter2.LJJIZ();
                            if (videoItemParamsLJJIZ6 != null) {
                                eventType2 = videoItemParamsLJJIZ6.getEventType();
                            } else {
                                eventType2 = null;
                            }
                            if (commonBtnInfoStruct2 != null && (commonBtnBasicInfoStruct = commonBtnInfoStruct2.basicInfo) != null && (list = commonBtnBasicInfoStruct.buttons) != null && (btnUnit = (BtnUnit) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (btnActionInfo = btnUnit.clickAction) != null) {
                                str = btnActionInfo.schema;
                            } else {
                                str = null;
                            }
                            VideoItemParams videoItemParamsLJJIZ7 = playletBtnPresenter2.LJJIZ();
                            if (videoItemParamsLJJIZ7 != null) {
                                aweme2 = videoItemParamsLJJIZ7.getAweme();
                            } else {
                                aweme2 = null;
                            }
                            VideoItemParams videoItemParamsLJJIZ8 = playletBtnPresenter2.LJJIZ();
                            if (videoItemParamsLJJIZ8 != null) {
                                feedParamLJJ = videoItemParamsLJJIZ8.LJJ();
                            } else {
                                feedParamLJJ = null;
                            }
                            if (str != null && str.length() != 0 && C1697090u9g.LJIILIIL(str)) {
                                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                                Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
                                ViewModelProvider viewModelProviderLIZ = C549080LYp.LIZ(fragment);
                                if (viewModelProviderLIZ != null) {
                                    c1695010u6K = (C1695010u6K) viewModelProviderLIZ.get(C1695010u6K.class);
                                } else {
                                    c1695010u6K = null;
                                }
                                if (fragment != null) {
                                    context = fragment.getContext();
                                } else {
                                    context = null;
                                }
                                String str8 = "feed";
                                Uri.Builder builderAppendQueryParameter = builderBuildUpon.authority("playlet").appendQueryParameter("from", eventType2).appendQueryParameter("from_bar_name", "playlet").appendQueryParameter("enter_method", "feed").appendQueryParameter("is_feed_playlet", ProfileManager.VERSION);
                                if (eventType2 == null) {
                                    str2 = "";
                                } else {
                                    str2 = eventType2;
                                }
                                Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("previous_page", str2);
                                if (feedParamLJJ == null || (playletSchemaTransferParams = feedParamLJJ.getPlayletSchemaTransferParams()) == null) {
                                    playletSchemaTransferParams = "";
                                }
                                Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("transfer_params", playletSchemaTransferParams);
                                if (feedParamLJJ == null || (playletSchemaBizParam = feedParamLJJ.getPlayletSchemaBizParam()) == null) {
                                    playletSchemaBizParam = "";
                                }
                                Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("biz_param", playletSchemaBizParam);
                                MobTracker mobTracker = MobTracker.INSTANCE;
                                if (eventType2 == null) {
                                    str3 = "";
                                } else {
                                    str3 = eventType2;
                                }
                                mobTracker.getClass();
                                Map mapLJII = MobTracker.LJII(aweme2, str3, true);
                                if (mapLJII != null) {
                                    for (Map.Entry entry : mapLJII.entrySet()) {
                                        builderAppendQueryParameter4.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                                    }
                                }
                                if (aweme2 != null) {
                                    SeriesStructV2 seriesStructV2 = aweme2.seriesInfo;
                                    if (seriesStructV2 != null && (seriesStatsStruct2 = seriesStructV2.stats) != null) {
                                        builderAppendQueryParameter4.appendQueryParameter("watched_episode", String.valueOf(seriesStatsStruct2.currentEpisode));
                                    }
                                    SeriesStructV2 seriesStructV22 = aweme2.seriesInfo;
                                    if (seriesStructV22 != null && (seriesStatsStruct = seriesStructV22.stats) != null) {
                                        builderAppendQueryParameter4.appendQueryParameter("total_episode", String.valueOf(seriesStatsStruct.totalEpisode));
                                    }
                                    SeriesStructV2 seriesStructV23 = aweme2.seriesInfo;
                                    if (seriesStructV23 != null) {
                                        builderAppendQueryParameter4.appendQueryParameter("total_duration", String.valueOf(seriesStructV23.getTotalDuration()));
                                    }
                                    String str9 = (String) MobTrackerChain.Companion.LJ(aweme2, "eventType").get("ce_content_pany_type");
                                    if (str9 == null) {
                                        str9 = FreeBox.TYPE;
                                    }
                                    builderAppendQueryParameter4.appendQueryParameter("ug_pendant_pany_type", str9);
                                    SeriesPlayDetailInfo seriesPlayDetailInfo = aweme2.seriesPlayInfo;
                                    if (seriesPlayDetailInfo != null) {
                                        builderAppendQueryParameter4.appendQueryParameter("series_aweme_index", String.valueOf(seriesPlayDetailInfo.seriesAwemeIndex));
                                    }
                                }
                                if (c1695010u6K != null && c1695010u6K.a != null) {
                                    if (c1695010u6K != null && (seriesFlowVM = c1695010u6K.a) != null) {
                                        strLl1 = seriesFlowVM.Ll1();
                                    } else {
                                        strLl1 = null;
                                    }
                                    if (aweme2 != null) {
                                        seriesId = aweme2.getSeriesId();
                                    } else {
                                        seriesId = null;
                                    }
                                    if (Intrinsics.areEqual(strLl1, seriesId)) {
                                        SeriesFlowVM seriesFlowVM2 = c1695010u6K.a;
                                        if (seriesFlowVM2 != null && (str6 = seriesFlowVM2.x) != null) {
                                            builderAppendQueryParameter4.appendQueryParameter("recommend_info", str6);
                                        }
                                        SeriesFlowVM seriesFlowVM3 = c1695010u6K.a;
                                        if (seriesFlowVM3 != null && (str5 = seriesFlowVM3.y) != null) {
                                            builderAppendQueryParameter4.appendQueryParameter("advertise_param", str5);
                                        }
                                        if (Intrinsics.areEqual(eventType2, "homepage_hot")) {
                                            SeriesFlowVM seriesFlowVM4 = c1695010u6K.a;
                                            if (seriesFlowVM4 != null) {
                                                builderAppendQueryParameter4.appendQueryParameter("pre_current_series_material_type", String.valueOf(seriesFlowVM4.G));
                                            }
                                            SeriesFlowVM seriesFlowVM5 = c1695010u6K.a;
                                            if (seriesFlowVM5 != null) {
                                                builderAppendQueryParameter4.appendQueryParameter("pre_current_series_aweme_index", String.valueOf(seriesFlowVM5.F));
                                            }
                                        }
                                    }
                                }
                                builderAppendQueryParameter4.appendQueryParameter("track_params", C1697550uAQ.LIZIZ(aweme2));
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C1697550uAQ.LIZJ(context, eventType2, aweme2, c1695010u6K));
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                builderAppendQueryParameter4.appendQueryParameter("log_extra", Uri.encode(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                                String string = builderAppendQueryParameter4.build().toString();
                                if (eventType2 == null) {
                                    str4 = "";
                                } else {
                                    str4 = eventType2;
                                }
                                if (!TextUtils.equals(eventType2, "homepage_playlet_stream") && !TextUtils.equals(eventType2, "playlet_center_page_stream")) {
                                    str8 = null;
                                }
                                strLIZ = C1697090u9g.LJIL(aweme2, string, str4, "btn", str8, null);
                                if (strLIZ != null) {
                                }
                            } else {
                                strLIZ = C1697550uAQ.LIZ(fragment, eventType2, aweme2, feedParamLJJ, "btn");
                            }
                            str7 = strLIZ;
                        }
                        SmartRouter.buildRoute(context2, Uri.decode(str7)).open();
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0400000_33.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.f.bot.btn.pre.PlayletBtnPresenter$initRootView$1", "com_ss_android_ugc_aweme_playlet_feed_bottom_btn_presenter_PlayletBtnPresenter$initRootView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS20S0400000_33(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }

    public ACListenerS20S0400000_33(VideoItemParams videoItemParams, PlayletBtnPresenter playletBtnPresenter, View view, CommonBtnInfoStruct commonBtnInfoStruct, C1697600uAV c1697600uAV, int i) {
        this.$t = i;
        this.l0 = videoItemParams;
        this.l1 = playletBtnPresenter;
        this.l2 = view;
        this.l3 = commonBtnInfoStruct;
    }
}
