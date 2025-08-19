package Y;

import X.AbstractC1069060doj;
import X.C0O3W;
import X.C0XNL;
import X.C1034490cuy;
import X.C1035830cx8;
import X.C1038140d0r;
import X.C1041840d6p;
import X.C1041850d6q;
import X.C1052020dNF;
import X.C1064410dhE;
import X.C1064430dhG;
import X.C1064820dht;
import X.C1065070diI;
import X.C1067570dmK;
import X.C1069070dok;
import X.C1069500dpR;
import X.C1069510dpS;
import X.C1072180dtl;
import X.C1072310dty;
import X.C1081730e9A;
import X.C1081890e9Q;
import X.C1083020eBF;
import X.C1083310eBi;
import X.C1089950eMQ;
import X.C1089970eMS;
import X.C1658270t94;
import X.C1849620y7h;
import X.C1D8Q;
import X.C2255111D8g;
import X.C773930UHk;
import X.C859310Xgc;
import X.C873800Y9n;
import X.C962650b36;
import X.InterfaceC1083010eBE;
import X.InterfaceC1083860eCb;
import X.InterfaceC1090170eMm;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.apm.util.NetUtils;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.bar.PinchBtmBarPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.bar.PinchVisualSearchPresenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.comment.CommentSharePackage;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.CommentFeedDiggView;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedVHDiggPresenter;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceImpl;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.takemessage.TakeMessageServiceFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.takemessage.TakeMessageServiceImpl;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMContactAdapter;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMShareView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.presenter.ButtonClickResponse;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.presenter.ButtonRequestAPI;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.presenter.FeedActivityButtonResourcePresenter;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.CommentJumpUtils;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSearchCommentContentViewHolder;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.comment.CommentLongPressImModel;
import com.ss.android.ugc.aweme.im.sdk.comment.CommentSharePanelHorSharePanelViewHolder;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMFakeWriteAwemeShareCountEvent;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSlidesButtonBarPresenter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS143S0400000_24;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.ALambdaS249S0300000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public class ACListenerS16S0400000_24 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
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
            case 11:
                onClick$11(this, view);
                break;
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS16S0400000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0400000_24.class.getName());
            LIZ$0(aCListenerS16S0400000_24, view);
        }
    }

    public static final void onClick$1(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS16S0400000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0400000_24.class.getName());
            LIZ$1(aCListenerS16S0400000_24, view);
        }
    }

    public static final void onClick$10(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS16S0400000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0400000_24.class.getName());
            LIZ$10(aCListenerS16S0400000_24, view);
        }
    }

    public static final void onClick$11(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS16S0400000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0400000_24.class.getName());
            LIZ$11(aCListenerS16S0400000_24, view);
        }
    }

    public static final void onClick$12(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS16S0400000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0400000_24.class.getName());
            LIZ$12(aCListenerS16S0400000_24, view);
        }
    }

    public static final void onClick$13(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS16S0400000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0400000_24.class.getName());
            LIZ$13(aCListenerS16S0400000_24, view);
        }
    }

    public static final void onClick$14(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS16S0400000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0400000_24.class.getName());
            LIZ$14(aCListenerS16S0400000_24, view);
        }
    }

    public static final void onClick$15(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS16S0400000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0400000_24.class.getName());
            LIZ$15(aCListenerS16S0400000_24, view);
        }
    }

    public static final void onClick$16(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS16S0400000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0400000_24.class.getName());
            LIZ$16(aCListenerS16S0400000_24, view);
        }
    }

    public static final void onClick$17(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS16S0400000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0400000_24.class.getName());
            LIZ$17(aCListenerS16S0400000_24, view);
        }
    }

    public static final void onClick$2(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS16S0400000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0400000_24.class.getName());
            LIZ$2(aCListenerS16S0400000_24, view);
        }
    }

    public static final void onClick$3(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS16S0400000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0400000_24.class.getName());
            LIZ$3(aCListenerS16S0400000_24, view);
        }
    }

    public static final void onClick$4(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS16S0400000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0400000_24.class.getName());
            LIZ$4(aCListenerS16S0400000_24, view);
        }
    }

    public static final void onClick$5(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS16S0400000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0400000_24.class.getName());
            LIZ$5(aCListenerS16S0400000_24, view);
        }
    }

    public static final void onClick$6(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS16S0400000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0400000_24.class.getName());
            LIZ$6(aCListenerS16S0400000_24, view);
        }
    }

    public static final void onClick$7(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS16S0400000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0400000_24.class.getName());
            LIZ$7(aCListenerS16S0400000_24, view);
        }
    }

    public static final void onClick$8(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS16S0400000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0400000_24.class.getName());
            LIZ$8(aCListenerS16S0400000_24, view);
        }
    }

    public static final void onClick$9(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS16S0400000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S0400000_24.class.getName());
            LIZ$9(aCListenerS16S0400000_24, view);
        }
    }

    public static void LIZ$0(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        String aid;
        String simpleName = null;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS16S0400000_24.l0, 800L)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", ((PinchVisualSearchPresenter) aCListenerS16S0400000_24.l1).LJJIJL().getEventType());
            eventMapBuilderNewBuilder.appendParam("enter_method", "clear_screen_mode");
            Aweme aweme = (Aweme) aCListenerS16S0400000_24.l2;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            eventMapBuilderNewBuilder.appendParamIfNotNull("words_content", ((PinchVisualSearchPresenter) aCListenerS16S0400000_24.l1).LJJJ());
            eventMapBuilderNewBuilder.appendParamIfNotNull("intent", ((PinchVisualSearchPresenter) aCListenerS16S0400000_24.l1).o);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_search_icon", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.bar.PinchVisualSearchPresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.bar.PinchVisualSearchPresenter$performVisualSearchAction$1$1$run$$inlined$setDebounceClickListener$default$1", "com_bytedance_ies_ugc_aweme_photos_detail_flow_page_pinch_bar_PinchVisualSearchPresenter$performVisualSearchAction$1$1$run$$inlined$setDebounceClickListener$default$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
            AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
            Context context = ((RelativeLayout) aCListenerS16S0400000_24.l3).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            asyncServiceFrom.withDialog(context);
            asyncServiceFrom.execute(new ALambdaS247S0300000_24((RelativeLayout) aCListenerS16S0400000_24.l3, (Aweme) aCListenerS16S0400000_24.l2, (PinchVisualSearchPresenter) aCListenerS16S0400000_24.l1, 2)).onFailure(AFLambdaS377S0000000_19.get$arr$(111));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S0400000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.de.flo.pag.pin.bar6.PinchVisualSearchPresenter$performVisualSearchAction$1$1$run$$inlined$setDebounceClickListener$default$1", "com_bytedance_ies_ugc_aweme_photos_detail_flow_page_pinch_bar_PinchVisualSearchPresenter$performVisualSearchAction$1$1$run$$inlined$setDebounceClickListener$default$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS16S0400000_24.l0, 800L)) {
            Activity activity = (Activity) aCListenerS16S0400000_24.l1;
            String eventType = ((PinchBtmBarPresenter) aCListenerS16S0400000_24.l2).LJJIJL().getEventType();
            C1072310dty c1072310dty = (C1072310dty) aCListenerS16S0400000_24.l3;
            C1072180dtl.LIZ(activity, c1072310dty.LIZ, c1072310dty.LIZLLL, eventType, "pinch_view");
            ((PinchBtmBarPresenter) aCListenerS16S0400000_24.l2).LJJJ(Boolean.TRUE, "download");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S0400000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.de.flo.pag.pin.bar6.PinchBtmBarPresenter$setupDownload$$inlined$setDebounceClickListener$default$1", "com_bytedance_ies_ugc_aweme_photos_detail_flow_page_pinch_bar_PinchBtmBarPresenter$setupDownload$$inlined$setDebounceClickListener$default$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        String sentence;
        String sentenceId;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS16S0400000_24.l0)) {
            CommentListScene commentListScene = CommentListScene.HOT_SPOT;
            Comment comment = (Comment) aCListenerS16S0400000_24.l1;
            Aweme aweme = (Aweme) aCListenerS16S0400000_24.l2;
            C859310Xgc c859310Xgc = ((C1067570dmK) aCListenerS16S0400000_24.l3).k;
            if (c859310Xgc == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c859310Xgc = null;
            }
            HotSearchCommentParam hotSearchCommentParam = c859310Xgc.h;
            String str = "";
            if (hotSearchCommentParam == null || (sentence = hotSearchCommentParam.getSentence()) == null) {
                sentence = "";
            }
            C859310Xgc c859310Xgc2 = ((C1067570dmK) aCListenerS16S0400000_24.l3).k;
            if (c859310Xgc2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c859310Xgc2 = null;
            }
            HotSearchCommentParam hotSearchCommentParam2 = c859310Xgc2.h;
            if (hotSearchCommentParam2 != null && (sentenceId = hotSearchCommentParam2.getSentenceId()) != null) {
                str = sentenceId;
            }
            CommentJumpUtils.LIZ("hotspot_discussion", commentListScene, comment, "click_comment", false, aweme, sentence, str, null, ((C1067570dmK) aCListenerS16S0400000_24.l3).i);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S0400000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.com4.hol1.HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_holders_HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        String sentence;
        String sentenceId;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS16S0400000_24.l0)) {
            CommentListScene commentListScene = CommentListScene.HOT_SPOT;
            Comment comment = (Comment) aCListenerS16S0400000_24.l1;
            Aweme aweme = (Aweme) aCListenerS16S0400000_24.l2;
            C859310Xgc c859310Xgc = ((C1067570dmK) aCListenerS16S0400000_24.l3).k;
            if (c859310Xgc == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c859310Xgc = null;
            }
            HotSearchCommentParam hotSearchCommentParam = c859310Xgc.h;
            String str = "";
            if (hotSearchCommentParam == null || (sentence = hotSearchCommentParam.getSentence()) == null) {
                sentence = "";
            }
            C859310Xgc c859310Xgc2 = ((C1067570dmK) aCListenerS16S0400000_24.l3).k;
            if (c859310Xgc2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c859310Xgc2 = null;
            }
            HotSearchCommentParam hotSearchCommentParam2 = c859310Xgc2.h;
            if (hotSearchCommentParam2 != null && (sentenceId = hotSearchCommentParam2.getSentenceId()) != null) {
                str = sentenceId;
            }
            CommentJumpUtils.LIZ("hotspot_discussion", commentListScene, comment, "click_comment", false, aweme, sentence, str, null, ((C1067570dmK) aCListenerS16S0400000_24.l3).i);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S0400000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.com4.hol1.HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_holders_HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        String simpleName;
        DialogFragment dialogFragment;
        AbstractC1069060doj abstractC1069060doj = ((C1069070dok) aCListenerS16S0400000_24.l0).l;
        if (abstractC1069060doj != null && (dialogFragment = abstractC1069060doj.LIZLLL) != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
        CommentSharePanelHorSharePanelViewHolder commentSharePanelHorSharePanelViewHolder = (CommentSharePanelHorSharePanelViewHolder) aCListenerS16S0400000_24.l1;
        CommentLongPressImModel commentLongPressImModel = (CommentLongPressImModel) aCListenerS16S0400000_24.l2;
        Context context = ((View) aCListenerS16S0400000_24.l3).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1069070dok c1069070dok = (C1069070dok) aCListenerS16S0400000_24.l0;
        commentSharePanelHorSharePanelViewHolder.getClass();
        C1069510dpS.LIZJ(commentSharePanelHorSharePanelViewHolder, commentLongPressImModel, context, c1069070dok);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S0400000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.com4.CommentSharePanelHorSharePanelViewHolder$initHorMoreContactView$2", "com_ss_android_ugc_aweme_im_sdk_comment_CommentSharePanelHorSharePanelViewHolder$initHorMoreContactView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        String simpleName;
        DialogFragment dialogFragment;
        AbstractC1069060doj abstractC1069060doj = ((C1069070dok) aCListenerS16S0400000_24.l0).l;
        if (abstractC1069060doj != null && (dialogFragment = abstractC1069060doj.LIZLLL) != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
        C1069500dpR c1069500dpR = (C1069500dpR) aCListenerS16S0400000_24.l1;
        CommentLongPressImModel commentLongPressImModel = (CommentLongPressImModel) aCListenerS16S0400000_24.l2;
        Context context = ((View) aCListenerS16S0400000_24.l3).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1069070dok c1069070dok = (C1069070dok) aCListenerS16S0400000_24.l0;
        c1069500dpR.getClass();
        C1069510dpS.LIZJ(c1069500dpR, commentLongPressImModel, context, c1069070dok);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S0400000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.com4.CommentSharePanelVerSharePanelViewHolder$initVerMoreContactView$1", "com_ss_android_ugc_aweme_im_sdk_comment_CommentSharePanelVerSharePanelViewHolder$initVerMoreContactView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        String simpleName;
        Dialog dialog;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS16S0400000_24.l0)) {
            boolean zLJIIJJI = ((C1089970eMS) aCListenerS16S0400000_24.l1).LIZ.LJIIJJI();
            if ((((C1089970eMS) aCListenerS16S0400000_24.l1).LIZ.LIZJ() || ((C1089970eMS) aCListenerS16S0400000_24.l1).LIZ.LIZIZ()) && (dialog = ((C1089970eMS) aCListenerS16S0400000_24.l1).LIZ.LIZ.LIZJ) != null) {
                dialog.dismiss();
            }
            InterfaceC1090170eMm interfaceC1090170eMm = ((C1089950eMQ) aCListenerS16S0400000_24.l2).c;
            Intrinsics.checkNotNull((Context) aCListenerS16S0400000_24.l3);
            interfaceC1090170eMm.LLJL((Context) aCListenerS16S0400000_24.l3, (C1089970eMS) aCListenerS16S0400000_24.l1, ((C1089950eMQ) aCListenerS16S0400000_24.l2).getAdapterPosition(), zLJIIJJI);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S0400000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sha.aw.only.sha3.ui.ShareFunctionViewHolder$bind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_ShareFunctionViewHolder$bind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        String str;
        String aid;
        String simpleName = null;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS16S0400000_24.l0, 800L)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            C1658270t94 c1658270t94 = ((PinchSlidesButtonBarPresenter) aCListenerS16S0400000_24.l1).b;
            if (c1658270t94 != null) {
                str = c1658270t94.LJ;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("enter_method", "clear_screen_mode");
            Aweme aweme = (Aweme) aCListenerS16S0400000_24.l2;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            eventMapBuilderNewBuilder.appendParamIfNotNull("words_content", ((PinchSlidesButtonBarPresenter) aCListenerS16S0400000_24.l1).LJIJJ());
            eventMapBuilderNewBuilder.appendParamIfNotNull("intent", ((PinchSlidesButtonBarPresenter) aCListenerS16S0400000_24.l1).y);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_search_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSlidesButtonBarPresenter", "com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSlidesButtonBarPresenter$tryShowVSearchIcon$1$1$run$$inlined$setDebounceClickListener$default$1", "com_ss_android_ugc_aweme_pinch_inner_presenter_PinchSlidesButtonBarPresenter$tryShowVSearchIcon$1$1$run$$inlined$setDebounceClickListener$default$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
            AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
            Context context = ((RelativeLayout) aCListenerS16S0400000_24.l3).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            asyncServiceFrom.withDialog(context);
            asyncServiceFrom.execute(new ALambdaS249S0300000_26((RelativeLayout) aCListenerS16S0400000_24.l3, (Aweme) aCListenerS16S0400000_24.l2, (PinchSlidesButtonBarPresenter) aCListenerS16S0400000_24.l1, 14)).onFailure(AFLambdaS377S0000000_19.get$arr$(409));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S0400000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.inn1.pre.PinchSlidesButtonBarPresenter$tryShowVSearchIcon$1$1$run$$inlined$setDebounceClickListener$default$1", "com_ss_android_ugc_aweme_pinch_inner_presenter_PinchSlidesButtonBarPresenter$tryShowVSearchIcon$1$1$run$$inlined$setDebounceClickListener$default$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        boolean zCheckSelectLimit;
        IMContact iMContact;
        IMContact iMContact2;
        IMContact iMContact3;
        C1083020eBF c1083020eBF = (C1083020eBF) aCListenerS16S0400000_24.l0;
        String simpleName = null;
        if (!c1083020eBF.f) {
            InterfaceC1083010eBE interfaceC1083010eBE = (InterfaceC1083010eBE) aCListenerS16S0400000_24.l1;
            if (interfaceC1083010eBE != null) {
                C1083310eBi c1083310eBi = c1083020eBF.b;
                if (c1083310eBi != null) {
                    iMContact3 = c1083310eBi.a;
                } else {
                    iMContact3 = null;
                }
                zCheckSelectLimit = interfaceC1083010eBE.checkSelectLimit(iMContact3);
            } else {
                zCheckSelectLimit = true;
            }
        } else {
            zCheckSelectLimit = false;
        }
        c1083020eBF.f = zCheckSelectLimit;
        C1083020eBF c1083020eBF2 = (C1083020eBF) aCListenerS16S0400000_24.l0;
        ImageView imageView = c1083020eBF2.e;
        if (imageView != null) {
            imageView.setSelected(c1083020eBF2.f);
        }
        C1083020eBF c1083020eBF3 = (C1083020eBF) aCListenerS16S0400000_24.l0;
        if (c1083020eBF3.f) {
            ((View) aCListenerS16S0400000_24.l2).getGlobalVisibleRect(c1083020eBF3.g);
            InterfaceC1083010eBE interfaceC1083010eBE2 = (InterfaceC1083010eBE) aCListenerS16S0400000_24.l1;
            if (interfaceC1083010eBE2 != null) {
                C1083310eBi c1083310eBi2 = ((C1083020eBF) aCListenerS16S0400000_24.l0).b;
                if (c1083310eBi2 != null) {
                    iMContact2 = c1083310eBi2.a;
                } else {
                    iMContact2 = null;
                }
                interfaceC1083010eBE2.onSelect(iMContact2);
            }
            InterfaceC1083860eCb interfaceC1083860eCb = (InterfaceC1083860eCb) aCListenerS16S0400000_24.l3;
            if (interfaceC1083860eCb != null) {
                interfaceC1083860eCb.contactClickedAtPosition(((C1083020eBF) aCListenerS16S0400000_24.l0).g);
            }
        } else {
            InterfaceC1083010eBE interfaceC1083010eBE3 = (InterfaceC1083010eBE) aCListenerS16S0400000_24.l1;
            if (interfaceC1083010eBE3 != null) {
                C1083310eBi c1083310eBi3 = c1083020eBF3.b;
                if (c1083310eBi3 != null) {
                    iMContact = c1083310eBi3.a;
                } else {
                    iMContact = null;
                }
                interfaceC1083010eBE3.onDeselect(iMContact);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S0400000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.soc5.vie.MultiSelectableMessageViewHolder$1", "com_ss_android_ugc_aweme_share_socialpanel_viewholder_MultiSelectableMessageViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        String str;
        CommentRoot<?> commentRoot;
        aCListenerS16S0400000_24.getClass();
        String simpleName = null;
        if (!ClickUtils.LIZ.isDoubleClick(view, 500L)) {
            ((CommentFeedVHDiggPresenter) aCListenerS16S0400000_24.l0).e0(new C1038140d0r((CommentFeedDiggView) aCListenerS16S0400000_24.l1, (Comment) aCListenerS16S0400000_24.l2, (CommentRoot) aCListenerS16S0400000_24.l3));
            CommentFeedVHDiggPresenter commentFeedVHDiggPresenter = (CommentFeedVHDiggPresenter) aCListenerS16S0400000_24.l0;
            if (((Comment) aCListenerS16S0400000_24.l2).isUserDigged()) {
                str = "commentfeed_digg_tap";
            } else {
                str = "commentfeed_digg_cancel_tap";
            }
            CommentFeedDiggView commentFeedDiggView = (CommentFeedDiggView) aCListenerS16S0400000_24.l1;
            Comment comment = (Comment) aCListenerS16S0400000_24.l2;
            commentFeedVHDiggPresenter.getClass();
            String strLIZ = C0O3W.LIZ(commentFeedDiggView);
            C1035830cx8 c1035830cx8 = commentFeedVHDiggPresenter.d;
            if (c1035830cx8 != null) {
                commentRoot = c1035830cx8.LJI;
            } else {
                commentRoot = null;
            }
            C1041840d6p.LIZ(new C1041850d6q(str, strLIZ, commentRoot, comment, false, 112), null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S0400000_24.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com49.uim.fra.vie.CommentFeedVHDiggPresenter$onBind$2", "com_ss_android_ugc_aweme_commentfeed_uimodule_fragment_viewholder_CommentFeedVHDiggPresenter$onBind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        String simpleName;
        aCListenerS16S0400000_24.getClass();
        EmojiDetailParams.Builder builder = new EmojiDetailParams.Builder();
        builder.context((FragmentActivity) aCListenerS16S0400000_24.l0);
        builder.emoji((Emoji) aCListenerS16S0400000_24.l1);
        builder.LIZ.LJJIJIIJIL = ((Comment) aCListenerS16S0400000_24.l2).getCid();
        builder.callerType(1);
        builder.commentEnterFrom("search_discussion");
        builder.enterMethod("single_click");
        EmojiServiceImpl.LJJJJI().showEmojiDetailDialog(builder.build());
        Function1<? super String, Unit> function1 = ((C873800Y9n) aCListenerS16S0400000_24.l3).d;
        if (function1 != null) {
            function1.invoke("click_image");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S0400000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.dis5.ui.con4.ImagePresenter$getImageUrlModeFromEmoji$clickListener$1", "com_ss_android_ugc_aweme_discover_discuss_ui_content_ImagePresenter$getImageUrlModeFromEmoji$clickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        String simpleName;
        String sentence;
        String sentenceId;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS16S0400000_24.l0)) {
            CommentListScene commentListScene = CommentListScene.HOT_SPOT;
            Comment comment = (Comment) aCListenerS16S0400000_24.l1;
            Aweme aweme = (Aweme) aCListenerS16S0400000_24.l2;
            HotSearchCommentParam hotSearchCommentParam = ((HotSearchCommentContentViewHolder) aCListenerS16S0400000_24.l3).j2().h;
            if (hotSearchCommentParam == null || (sentence = hotSearchCommentParam.getSentence()) == null) {
                sentence = "";
            }
            HotSearchCommentParam hotSearchCommentParam2 = ((HotSearchCommentContentViewHolder) aCListenerS16S0400000_24.l3).j2().h;
            if (hotSearchCommentParam2 == null || (sentenceId = hotSearchCommentParam2.getSentenceId()) == null) {
                sentenceId = "";
            }
            CommentJumpUtils.LIZ("hotspot_discussion", commentListScene, comment, "click_comment", false, aweme, sentence, sentenceId, null, ((HotSearchCommentContentViewHolder) aCListenerS16S0400000_24.l3).l);
            HotSearchCommentContentViewHolder hotSearchCommentContentViewHolder = (HotSearchCommentContentViewHolder) aCListenerS16S0400000_24.l3;
            HashMap<String, String> map = new HashMap<>();
            map.put("click_target", "click_comment_content");
            hotSearchCommentContentViewHolder.m2("hotspot_discussion_item_click", map);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S0400000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.com4.hol1.HotSearchCommentContentViewHolder$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_holders_HotSearchCommentContentViewHolder$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        String simpleName;
        String sentence;
        String sentenceId;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS16S0400000_24.l0)) {
            CommentListScene commentListScene = CommentListScene.HOT_SPOT;
            Comment comment = (Comment) aCListenerS16S0400000_24.l1;
            Aweme aweme = (Aweme) aCListenerS16S0400000_24.l2;
            HotSearchCommentParam hotSearchCommentParam = ((HotSearchCommentContentViewHolder) aCListenerS16S0400000_24.l3).j2().h;
            if (hotSearchCommentParam == null || (sentence = hotSearchCommentParam.getSentence()) == null) {
                sentence = "";
            }
            HotSearchCommentParam hotSearchCommentParam2 = ((HotSearchCommentContentViewHolder) aCListenerS16S0400000_24.l3).j2().h;
            if (hotSearchCommentParam2 == null || (sentenceId = hotSearchCommentParam2.getSentenceId()) == null) {
                sentenceId = "";
            }
            CommentJumpUtils.LIZ("hotspot_discussion", commentListScene, comment, "", true, aweme, sentence, sentenceId, null, ((HotSearchCommentContentViewHolder) aCListenerS16S0400000_24.l3).l);
            ((HotSearchCommentContentViewHolder) aCListenerS16S0400000_24.l3).k2(((Aweme) aCListenerS16S0400000_24.l2).getAid());
            HotSearchCommentContentViewHolder hotSearchCommentContentViewHolder = (HotSearchCommentContentViewHolder) aCListenerS16S0400000_24.l3;
            HashMap<String, String> map = new HashMap<>();
            map.put("click_target", "click_reply");
            hotSearchCommentContentViewHolder.m2("hotspot_discussion_item_click", map);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S0400000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.com4.hol1.HotSearchCommentContentViewHolder$onBind$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_holders_HotSearchCommentContentViewHolder$onBind$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        String simpleName;
        String sentence;
        String sentenceId;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS16S0400000_24.l0)) {
            CommentListScene commentListScene = CommentListScene.HOT_SPOT;
            Comment comment = (Comment) aCListenerS16S0400000_24.l1;
            Aweme aweme = (Aweme) aCListenerS16S0400000_24.l2;
            HotSearchCommentParam hotSearchCommentParam = ((HotSearchCommentContentViewHolder) aCListenerS16S0400000_24.l3).j2().h;
            if (hotSearchCommentParam == null || (sentence = hotSearchCommentParam.getSentence()) == null) {
                sentence = "";
            }
            HotSearchCommentParam hotSearchCommentParam2 = ((HotSearchCommentContentViewHolder) aCListenerS16S0400000_24.l3).j2().h;
            if (hotSearchCommentParam2 == null || (sentenceId = hotSearchCommentParam2.getSentenceId()) == null) {
                sentenceId = "";
            }
            CommentJumpUtils.LIZ("hotspot_discussion", commentListScene, comment, "click_comment", false, aweme, sentence, sentenceId, null, ((HotSearchCommentContentViewHolder) aCListenerS16S0400000_24.l3).l);
            HotSearchCommentContentViewHolder hotSearchCommentContentViewHolder = (HotSearchCommentContentViewHolder) aCListenerS16S0400000_24.l3;
            HashMap<String, String> map = new HashMap<>();
            map.put("click_target", "click_show_more_reply");
            hotSearchCommentContentViewHolder.m2("hotspot_discussion_item_click", map);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S0400000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.com4.hol1.HotSearchCommentContentViewHolder$bindReplyLine$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_holders_HotSearchCommentContentViewHolder$bindReplyLine$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        String sentence;
        String sentenceId;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS16S0400000_24.l0)) {
            CommentListScene commentListScene = CommentListScene.HOT_SPOT;
            Comment comment = (Comment) aCListenerS16S0400000_24.l1;
            Aweme aweme = (Aweme) aCListenerS16S0400000_24.l2;
            C859310Xgc c859310Xgc = ((C1067570dmK) aCListenerS16S0400000_24.l3).k;
            if (c859310Xgc == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c859310Xgc = null;
            }
            HotSearchCommentParam hotSearchCommentParam = c859310Xgc.h;
            String str = "";
            if (hotSearchCommentParam == null || (sentence = hotSearchCommentParam.getSentence()) == null) {
                sentence = "";
            }
            C859310Xgc c859310Xgc2 = ((C1067570dmK) aCListenerS16S0400000_24.l3).k;
            if (c859310Xgc2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c859310Xgc2 = null;
            }
            HotSearchCommentParam hotSearchCommentParam2 = c859310Xgc2.h;
            if (hotSearchCommentParam2 != null && (sentenceId = hotSearchCommentParam2.getSentenceId()) != null) {
                str = sentenceId;
            }
            CommentJumpUtils.LIZ("hotspot_discussion", commentListScene, comment, "click_comment", false, aweme, sentence, str, null, ((C1067570dmK) aCListenerS16S0400000_24.l3).i);
            C1067570dmK c1067570dmK = (C1067570dmK) aCListenerS16S0400000_24.l3;
            HashMap<String, String> map = new HashMap<>();
            map.put("click_target", "click_comment_content");
            c1067570dmK.i2("hotspot_discussion_item_click", map);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S0400000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.com4.hol1.HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_holders_HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        String simpleName;
        boolean z;
        ArrayList arrayList;
        MutableLiveData<String> mutableLiveData;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS16S0400000_24.l0)) {
            View view2 = (View) aCListenerS16S0400000_24.l0;
            LongPressPanelViewModel longPressPanelViewModelLIZLLL = ((LongPressPanelIMContactAdapter) aCListenerS16S0400000_24.l1).b.LIZIZ.LIZLLL();
            String str = "";
            if (longPressPanelViewModelLIZLLL != null && (mutableLiveData = longPressPanelViewModelLIZLLL.a) != null) {
                mutableLiveData.setValue("");
            }
            C1081890e9Q c1081890e9Q = (C1081890e9Q) aCListenerS16S0400000_24.l2;
            if (c1081890e9Q != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                arrayList = CollectionsKt__CollectionsKt.arrayListOf(c1081890e9Q.LIZ, c1081890e9Q.LIZIZ);
            } else {
                arrayList = new ArrayList();
            }
            SharePackage sharePackage = ((LongPressPanelIMContactAdapter) aCListenerS16S0400000_24.l1).a.y;
            Context context = view2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1081730e9A c1081730e9A = new C1081730e9A(sharePackage, context, arrayList);
            IExternalContactSelectPanelService contactSelectPanelService = IMProxy.get().getContactSelectPanelService();
            Context context2 = c1081730e9A.LIZIZ;
            SharePackage sharePackage2 = c1081730e9A.LIZ;
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("enter_from", "long_press");
            pairArr[1] = TuplesKt.to("enter_method", "long_press");
            String str2 = c1081730e9A.LIZLLL;
            if (str2 != null) {
                str = str2;
            }
            pairArr[2] = TuplesKt.to("show_reason", str);
            pairArr[3] = TuplesKt.to("tech_scene_for_ab", "30");
            contactSelectPanelService.openCreateGroupAndSharePanel(context2, sharePackage2, MapsKt__MapsKt.mapOf(pairArr), "0", "8", c1081730e9A.LIZJ, null);
            if (StringExtKt.isNotNullOrEmpty(c1081730e9A.LIZLLL)) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_method", "long_press");
                eventMapBuilderNewBuilder.appendParam("show_reason", c1081730e9A.LIZLLL);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("create_chat_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.action.LPPCreateGroupShareAction", "com.ss.android.ugc.aweme.feed.long_press_panel.action.LPPCreateGroupShareAction", "doClick", "()V", "0");
            } else {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", "long_press");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("create_group_cell_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.action.LPPCreateGroupShareAction", "com.ss.android.ugc.aweme.feed.long_press_panel.action.LPPCreateGroupShareAction", "doClick", "()V", "0");
            }
            IMProxy.get().getShareService().LJLZ();
            C1849620y7h.LIZ.LIZ((C1081890e9Q) aCListenerS16S0400000_24.l2);
            Function2<LongPressPanelIMShareView, Map<String, String>, Unit> function2 = ((LongPressPanelIMContactAdapter) aCListenerS16S0400000_24.l1).d;
            if (function2 != null) {
                function2.invoke((LongPressPanelIMShareView) aCListenerS16S0400000_24.l3, new LinkedHashMap());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S0400000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.ui.fra1.LongPressPanelIMContactAdapter$onBindViewHolder$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_feed_long_press_panel_ui_framework_LongPressPanelIMContactAdapter$onBindViewHolder$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        String simpleName;
        String strLJ;
        CharSequence text;
        final int iIntValue;
        String aid;
        C1034490cuy c1034490cuy = (C1034490cuy) aCListenerS16S0400000_24.l0;
        if (c1034490cuy != null && (strLJ = c1034490cuy.LJ()) != null && !StringsKt__StringsKt.isBlank(strLJ) && !NoDoubleClickUtils.isDoubleClick((View) aCListenerS16S0400000_24.l1)) {
            if (!NetUtils.isNetworkAvailable((Context) aCListenerS16S0400000_24.l2)) {
                DuxToast.showText((Context) aCListenerS16S0400000_24.l2, R.string.__res_0x7f116154);
            } else {
                View view2 = (View) aCListenerS16S0400000_24.l1;
                String str = "";
                if (view2 instanceof DuxTextView) {
                    text = ((AppCompatTextView) view2).getText();
                } else {
                    DuxTextView duxTextView = ((FeedActivityButtonResourcePresenter) aCListenerS16S0400000_24.l3).C;
                    if (duxTextView == null || (text = duxTextView.getText()) == null) {
                        text = "";
                    }
                }
                Integer numLIZIZ = ((C1034490cuy) aCListenerS16S0400000_24.l0).LIZIZ();
                if (numLIZIZ != null) {
                    iIntValue = numLIZIZ.intValue();
                } else {
                    iIntValue = 0;
                }
                String strLJ2 = ((C1034490cuy) aCListenerS16S0400000_24.l0).LJ();
                if (strLJ2 != null) {
                    FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter = (FeedActivityButtonResourcePresenter) aCListenerS16S0400000_24.l3;
                    String string = text.toString();
                    feedActivityButtonResourcePresenter.getClass();
                    Task.call(new ACallableS15S1100000_24(feedActivityButtonResourcePresenter, string, 0), MobClickHelper.getExecutorService());
                    ((FeedActivityButtonResourcePresenter) aCListenerS16S0400000_24.l3).getClass();
                    if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 3}).contains(Integer.valueOf(iIntValue))) {
                        SmartRouter.buildRoute(view.getContext(), strLJ2).open();
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "FeedActivityButtonResourcePresenter$setButtonClickListener$1_com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_bottombar_presenter_FeedActivityButtonResourcePresenter$setButtonClickListener$1__onClick$___twin___");
                        final FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter2 = (FeedActivityButtonResourcePresenter) aCListenerS16S0400000_24.l3;
                        transmitHandler.postDelayed(new Runnable() { // from class: X.0cuv
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter3 = feedActivityButtonResourcePresenter2;
                                int i = iIntValue;
                                feedActivityButtonResourcePresenter3.getClass();
                                if (FeedActivityButtonResourcePresenter.LJJLIIIJILLIZJL(i)) {
                                    feedActivityButtonResourcePresenter2.LJJJJZ().storeClickedState(feedActivityButtonResourcePresenter2.r);
                                    feedActivityButtonResourcePresenter2.LJJJLIIL();
                                }
                            }
                        }, 500L);
                    } else {
                        ((FeedActivityButtonResourcePresenter) aCListenerS16S0400000_24.l3).getClass();
                        if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{4, 5}).contains(Integer.valueOf(iIntValue))) {
                            ButtonRequestAPI buttonRequestAPI = (ButtonRequestAPI) ((FeedActivityButtonResourcePresenter) aCListenerS16S0400000_24.l3).N.getValue();
                            String curSecUserId = AccountProxyService.userService().getCurSecUserId();
                            Intrinsics.checkNotNullExpressionValue(curSecUserId, "getCurSecUserId(...)");
                            FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter3 = (FeedActivityButtonResourcePresenter) aCListenerS16S0400000_24.l3;
                            String str2 = feedActivityButtonResourcePresenter3.r;
                            Aweme awemeLJJIJLIJ = feedActivityButtonResourcePresenter3.LJJIJLIJ();
                            if (awemeLJJIJLIJ != null && (aid = awemeLJJIJLIJ.getAid()) != null) {
                                str = aid;
                            }
                            Observable<ButtonClickResponse> observableObserveOn = buttonRequestAPI.doRequest(strLJ2, curSecUserId, str2, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                            final View view3 = (View) aCListenerS16S0400000_24.l1;
                            final FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter4 = (FeedActivityButtonResourcePresenter) aCListenerS16S0400000_24.l3;
                            observableObserveOn.subscribe(new Observer<ButtonClickResponse>() { // from class: X.0cuw
                                @Override // io.reactivex.Observer
                                public final void onComplete() {
                                }

                                @Override // io.reactivex.Observer
                                public final void onSubscribe(Disposable d) {
                                    Intrinsics.checkNotNullParameter(d, "d");
                                }

                                @Override // io.reactivex.Observer
                                public final void onError(Throwable e) {
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    DuxToast.showText(view3.getContext(), "网络异常，请重试");
                                }

                                @Override // io.reactivex.Observer
                                public final void onNext(ButtonClickResponse buttonClickResponse) {
                                    ButtonClickResponse response = buttonClickResponse;
                                    Intrinsics.checkNotNullParameter(response, "response");
                                    if (StringUtilKt.isNotNullOrEmpty(response.status_msg)) {
                                        DuxToast.showText(view3.getContext(), response.status_msg);
                                    }
                                    if (response.status_code == 0) {
                                        FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter5 = feedActivityButtonResourcePresenter4;
                                        int i = iIntValue;
                                        feedActivityButtonResourcePresenter5.getClass();
                                        if (FeedActivityButtonResourcePresenter.LJJLIIIJILLIZJL(i)) {
                                            feedActivityButtonResourcePresenter4.LJJJJZ().storeClickedState(feedActivityButtonResourcePresenter4.r);
                                            feedActivityButtonResourcePresenter4.LJJJLIIL();
                                        }
                                    }
                                }
                            });
                        } else {
                            ((FeedActivityButtonResourcePresenter) aCListenerS16S0400000_24.l3).LJJJLIIL();
                            ((FeedActivityButtonResourcePresenter) aCListenerS16S0400000_24.l3).LJJJJZ().storeClickedState(((FeedActivityButtonResourcePresenter) aCListenerS16S0400000_24.l3).r);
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
                sb.append(aCListenerS16S0400000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.bo.pre.FeedActivityButtonResourcePresenter$setButtonClickListener$1", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_bottombar_presenter_FeedActivityButtonResourcePresenter$setButtonClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS16S0400000_24 aCListenerS16S0400000_24, View view) {
        Long lValueOf;
        String aid;
        AwemeStatistics statistics;
        C1064820dht c1064820dht;
        String authorUid;
        String aid2;
        DialogFragment dialogFragment;
        Map<String, Object> linkedHashMap;
        AbstractC1069060doj abstractC1069060doj;
        aCListenerS16S0400000_24.getClass();
        String simpleName = null;
        if (C962650b36.LIZ()) {
            VideoCommentPageParam videoCommentPageParam = C1064410dhE.LIZ((C1069070dok) aCListenerS16S0400000_24.l0).LJIIL;
            if (videoCommentPageParam == null || (linkedHashMap = videoCommentPageParam.getExtra()) == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            CommentSharePanelHorSharePanelViewHolder commentSharePanelHorSharePanelViewHolder = (CommentSharePanelHorSharePanelViewHolder) aCListenerS16S0400000_24.l1;
            CommentLongPressImModel commentLongPressImModel = (CommentLongPressImModel) aCListenerS16S0400000_24.l2;
            View view2 = (View) aCListenerS16S0400000_24.l3;
            commentSharePanelHorSharePanelViewHolder.getClass();
            CommentSharePackage commentSharePackageLIZLLL = C1069510dpS.LIZLLL(commentLongPressImModel, view2, linkedHashMap);
            if (commentSharePackageLIZLLL != null && (abstractC1069060doj = ((C1069070dok) aCListenerS16S0400000_24.l0).l) != null) {
                abstractC1069060doj.LIZIZ = commentSharePackageLIZLLL;
            }
            CommentSharePanelHorSharePanelViewHolder commentSharePanelHorSharePanelViewHolder2 = (CommentSharePanelHorSharePanelViewHolder) aCListenerS16S0400000_24.l1;
            CommentLongPressImModel commentLongPressImModel2 = (CommentLongPressImModel) aCListenerS16S0400000_24.l2;
            C1069070dok c1069070dok = (C1069070dok) aCListenerS16S0400000_24.l0;
            if (commentSharePanelHorSharePanelViewHolder2.LJIIL != null) {
                if (CommentSharePanelHorSharePanelViewHolder.LJ(commentLongPressImModel2, c1069070dok)) {
                    SocialIMViewModel socialIMViewModel = (SocialIMViewModel) C1065070diI.LIZ(c1069070dok, SocialIMViewModel.class, null);
                    if (socialIMViewModel != null) {
                        IMContact iMContact = commentSharePanelHorSharePanelViewHolder2.LJIIL;
                        Intrinsics.checkNotNull(iMContact);
                        socialIMViewModel.al1(iMContact);
                    }
                } else {
                    SocialIMViewModel socialIMViewModel2 = (SocialIMViewModel) C1065070diI.LIZ(c1069070dok, SocialIMViewModel.class, null);
                    if (socialIMViewModel2 != null) {
                        IMContact iMContact2 = commentSharePanelHorSharePanelViewHolder2.LJIIL;
                        Intrinsics.checkNotNull(iMContact2);
                        socialIMViewModel2.Yk1(iMContact2, 0);
                    }
                }
                commentSharePanelHorSharePanelViewHolder2.LJI(commentLongPressImModel2, c1069070dok);
            }
        } else {
            CommentSharePanelHorSharePanelViewHolder commentSharePanelHorSharePanelViewHolder3 = (CommentSharePanelHorSharePanelViewHolder) aCListenerS16S0400000_24.l1;
            CommentLongPressImModel commentLongPressImModel3 = (CommentLongPressImModel) aCListenerS16S0400000_24.l2;
            View view3 = (View) aCListenerS16S0400000_24.l3;
            C1069070dok c1069070dok2 = (C1069070dok) aCListenerS16S0400000_24.l0;
            int i = C773930UHk.LIZ[commentSharePanelHorSharePanelViewHolder3.LJIILLIIL.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    commentLongPressImModel3.getClass();
                    AbstractC1069060doj abstractC1069060doj2 = c1069070dok2.l;
                    if (abstractC1069060doj2 != null && (dialogFragment = abstractC1069060doj2.LIZLLL) != null) {
                        dialogFragment.dismissAllowingStateLoss();
                    }
                    Comment comment = commentLongPressImModel3.l;
                    if (comment != null) {
                        CommentSharePackage commentSharePackageLIZ = C1064430dhG.LIZ(comment, commentLongPressImModel3.k, commentLongPressImModel3.j, commentLongPressImModel3.n, null);
                        Bundle extras = commentSharePackageLIZ.getExtras();
                        extras.putBoolean("notify_share_after_reply_dismiss", true);
                        extras.putBoolean("mob_extra_params", true);
                        extras.putString("enter_method", "comment_long_press");
                        extras.putString("button_name", "去看看");
                        extras.putString("button_type", "share_toast");
                        extras.putString("postscript_type", "share_comment");
                        TakeMessageServiceImpl takeMessageServiceImplLIZ = TakeMessageServiceFactory.LIZ();
                        Context context = view3.getContext();
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        IMContact iMContact3 = commentSharePanelHorSharePanelViewHolder3.LJIIL;
                        Intrinsics.checkNotNull(iMContact3);
                        takeMessageServiceImplLIZ.LJIIJ((FragmentActivity) context, iMContact3, commentSharePackageLIZ, null, null);
                        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(commentLongPressImModel3.k);
                        String str = commentLongPressImModel3.j;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", str);
                        eventMapBuilderNewBuilder.appendParam("enter_method", "comment_long_press");
                        if (awemeLIZIZ != null) {
                            authorUid = awemeLIZIZ.getAuthorUid();
                        } else {
                            authorUid = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                        if (awemeLIZIZ != null) {
                            aid2 = awemeLIZIZ.getAid();
                        } else {
                            aid2 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("group_id", aid2);
                        eventMapBuilderNewBuilder.appendParam("panel_type", "long_press");
                        eventMapBuilderNewBuilder.appendParam("postscript_type", "share_comment");
                        eventMapBuilderNewBuilder.appendParam("button_name", "捎句话");
                        eventMapBuilderNewBuilder.appendParam("button_type", "under_portrait");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_postscript", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.comment.CommentSharePanelHorSharePanelViewHolder", "com.ss.android.ugc.aweme.im.sdk.comment.CommentSharePanelHorSharePanelViewHolder", "mobClickPostScript", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
                    }
                }
            } else {
                C1D8Q c1d8q = new C1D8Q(C1052020dNF.LIZIZ(commentLongPressImModel3.k), CollectionsKt__CollectionsKt.mutableListOf(commentLongPressImModel3.f10671m), new ALambdaS143S0400000_24(c1069070dok2, commentSharePanelHorSharePanelViewHolder3, commentLongPressImModel3, view3, 2));
                Aweme awemeLIZIZ2 = C1052020dNF.LIZIZ(commentLongPressImModel3.k);
                if (awemeLIZIZ2 != null && (statistics = awemeLIZIZ2.getStatistics()) != null) {
                    lValueOf = Long.valueOf(statistics.getShareCount());
                } else {
                    lValueOf = null;
                }
                if (awemeLIZIZ2 != null) {
                    aid = awemeLIZIZ2.getAid();
                } else {
                    aid = null;
                }
                EventBusWrapper.post(new IMFakeWriteAwemeShareCountEvent("CommentSharePanelHorSharePanelViewHolder", aid, 1, lValueOf));
                C2255111D8g.LIZIZ.LJI(c1d8q);
            }
            C1069070dok c1069070dok3 = (C1069070dok) aCListenerS16S0400000_24.l0;
            if (c1069070dok3 != null && (c1064820dht = (C1064820dht) C1065070diI.LIZ(c1069070dok3, C1064820dht.class, null)) != null) {
                c1064820dht.Yk1(((CommentLongPressImModel) aCListenerS16S0400000_24.l2).f10671m);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S0400000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.com4.CommentSharePanelHorSharePanelViewHolder$initHorNormalView$3", "com_ss_android_ugc_aweme_im_sdk_comment_CommentSharePanelHorSharePanelViewHolder$initHorNormalView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS16S0400000_24(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
