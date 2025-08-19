package Y;

import X.C0G0D;
import X.C1074500dxV;
import X.C1075710dzS;
import X.C1075890dzk;
import X.C1076240e0J;
import X.C112J;
import X.C112K;
import X.C1229530hzY;
import X.C1690690tzM;
import X.C21629519e6;
import X.C816770VuC;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import bolts.Task;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.aweme.horizon.feed.presenter.CommonPhotosInitPresenter;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aggregation.story.presenter.FeedPageSelectedPopViewTrigger;
import com.ss.android.ugc.aweme.aggregation.story.util.Story24Helper;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.ClickDescLayerMaskPopViewFragment;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.PadContinuePlayToastPresenter;
import com.ss.android.ugc.aweme.im.feedguide.unreadshare.CommentBottomInputPresenter;
import com.ss.android.ugc.aweme.im.shareflip.IMShareIconFlipPresenter;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public class AObserverS393S0200000_24 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
        }
    }

    public static final void onChanged$5(AObserverS393S0200000_24 aObserverS393S0200000_24, Object obj) {
        String aid;
        Aweme aweme;
        C1074500dxV it = (C1074500dxV) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ) {
            String str = it.LIZ;
            VideoItemParams videoItemParams = (VideoItemParams) aObserverS393S0200000_24.l0;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (TextUtils.equals(str, aid)) {
                CommentBottomInputPresenter commentBottomInputPresenter = (CommentBottomInputPresenter) aObserverS393S0200000_24.l1;
                VideoItemParams videoItemParams2 = (VideoItemParams) aObserverS393S0200000_24.l0;
                commentBottomInputPresenter.getClass();
                C816770VuC.LIZLLL(commentBottomInputPresenter, videoItemParams2);
            }
        }
    }

    public static final void onChanged$0(AObserverS393S0200000_24 aObserverS393S0200000_24, Object t2) {
        FragmentActivity activity;
        Comment comment;
        Intrinsics.checkNotNullParameter(t2, "t");
        if (Intrinsics.areEqual(((CommonPhotosInitPresenter) aObserverS393S0200000_24.l0).j, t2) && (activity = ((Fragment) aObserverS393S0200000_24.l1).getActivity()) != null) {
            Fragment fragment = (Fragment) aObserverS393S0200000_24.l1;
            CommonPhotosInitPresenter commonPhotosInitPresenter = (CommonPhotosInitPresenter) aObserverS393S0200000_24.l0;
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Aweme aweme = commonPhotosInitPresenter.j;
            Aweme aweme2 = null;
            if (aweme != null) {
                comment = aweme.commentFeedOuterComment;
                aweme2 = aweme.commentFeedOuterAweme;
            } else {
                comment = null;
            }
            String eventType = commonPhotosInitPresenter.videoItemParams.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            commentServiceLLLL.LJJJJLL(activity, fragment, comment, aweme2, eventType, commonPhotosInitPresenter.videoItemParams.getPageType());
        }
    }

    public static final void onChanged$4(AObserverS393S0200000_24 aObserverS393S0200000_24, Object obj) {
        long duration;
        String aid;
        Aweme aweme;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1659530tB6 interfaceC1659530tB6 = ((VideoItemParams) aObserverS393S0200000_24.l0).mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null && (iSimPlayerLLIIJLIL = iPlayerManagerLJIIJ.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
            duration = videoInfoProvider.getDuration();
        } else {
            duration = 0;
        }
        if (duration * (((Number) it.getFirst()).floatValue() / 100) > 15000.0f) {
            Object second = it.getSecond();
            VideoItemParams videoItemParams = (VideoItemParams) aObserverS393S0200000_24.l0;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(second, aid)) {
                CommentBottomInputPresenter commentBottomInputPresenter = (CommentBottomInputPresenter) aObserverS393S0200000_24.l1;
                VideoItemParams videoItemParams2 = (VideoItemParams) aObserverS393S0200000_24.l0;
                commentBottomInputPresenter.getClass();
                C816770VuC.LIZLLL(commentBottomInputPresenter, videoItemParams2);
            }
        }
    }

    public static final void onChanged$6(AObserverS393S0200000_24 aObserverS393S0200000_24, Object obj) {
        C1076240e0J c1076240e0J;
        String aid;
        String aid2;
        Aweme aweme;
        Aweme aweme2;
        C1075890dzk it = (C1075890dzk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.LIZ, "on_progress_update")) {
            Object obj2 = it.LIZIZ;
            String eventType = null;
            if ((obj2 instanceof C1076240e0J) && (c1076240e0J = (C1076240e0J) obj2) != null) {
                IMShareIconFlipPresenter iMShareIconFlipPresenter = (IMShareIconFlipPresenter) aObserverS393S0200000_24.l0;
                Integer num = (Integer) aObserverS393S0200000_24.l1;
                String str = c1076240e0J.LIZJ;
                VideoItemParams videoItemParams = iMShareIconFlipPresenter.g;
                if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(str, aid) && c1076240e0J.LIZIZ != 100.0f) {
                    if (TimeUnit.MILLISECONDS.toSeconds(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition()) > num.intValue()) {
                        VideoItemParams videoItemParams2 = iMShareIconFlipPresenter.g;
                        if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
                            aid2 = aweme.getAid();
                        } else {
                            aid2 = null;
                        }
                        VideoItemParams videoItemParams3 = iMShareIconFlipPresenter.g;
                        if (videoItemParams3 != null) {
                            eventType = videoItemParams3.getEventType();
                        }
                        IMShareIconFlipPresenter.LJJJJLI(aid2, eventType);
                    }
                }
            }
        }
    }

    public static final void onChanged$1(AObserverS393S0200000_24 aObserverS393S0200000_24, Object obj) {
        String aid;
        String str;
        String aid2 = (String) obj;
        Intrinsics.checkNotNullParameter(aid2, "aid");
        Log log = Log.INSTANCE;
        String str2 = ((C1075710dzS) aObserverS393S0200000_24.l0).f2913m;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Familiar24StoryDialogPresenter renderFirstFrame is = ");
        sb.append(aid2);
        sb.append("，current aweme id = ");
        Aweme aweme = ((C1075710dzS) aObserverS393S0200000_24.l0).j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        log.d(str2, StringBuilderCache.release(sb));
        if (C21629519e6.LJJJZ(((C1075710dzS) aObserverS393S0200000_24.l0).j)) {
            String str3 = Story24Helper.LIZ;
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            if (!((Keva) Story24Helper.LIZIZ.getValue()).getBoolean(curUserId, false)) {
                String str4 = ((C1075710dzS) aObserverS393S0200000_24.l0).f2913m;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("should show 24Story popView from renderFirstFrame observe: isMine24Story = ");
                sb2.append(C21629519e6.LJJJJLL(((C1075710dzS) aObserverS393S0200000_24.l0).j));
                ALog.d(str4, StringBuilderCache.release(sb2));
                String str5 = Story24Helper.LIZ;
                if (C21629519e6.LJJJJLL(((C1075710dzS) aObserverS393S0200000_24.l0).j)) {
                    str = "host";
                } else {
                    str = "guest";
                }
                Story24Helper.LIZ = str;
                Context context = ((C1075710dzS) aObserverS393S0200000_24.l0).a;
                if (context != null) {
                    PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, context, (Fragment) aObserverS393S0200000_24.l1), FeedPageSelectedPopViewTrigger.LIZ);
                }
            }
        }
    }

    public static final void onChanged$2(AObserverS393S0200000_24 aObserverS393S0200000_24, Object obj) {
        final String aid;
        Aweme aweme;
        String authorUid;
        Aweme aweme2;
        final String closeMethod = (String) obj;
        Intrinsics.checkNotNullParameter(closeMethod, "closeMethod");
        VideoItemParams videoItemParams = ((ClickDescLayerMaskPopViewFragment) aObserverS393S0200000_24.l0).videoItemParams;
        final String eventType = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        }
        final String str = "";
        if (eventType == null) {
            eventType = "";
        }
        VideoItemParams videoItemParams2 = ((ClickDescLayerMaskPopViewFragment) aObserverS393S0200000_24.l0).videoItemParams;
        if (videoItemParams2 == null || (aweme2 = videoItemParams2.getAweme()) == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        VideoItemParams videoItemParams3 = ((ClickDescLayerMaskPopViewFragment) aObserverS393S0200000_24.l0).videoItemParams;
        if (videoItemParams3 != null && (aweme = videoItemParams3.getAweme()) != null && (authorUid = aweme.getAuthorUid()) != null) {
            str = authorUid;
        }
        final long jMax = Math.max(SystemClock.elapsedRealtime() - C0G0D.LJII(((C1229530hzY) aObserverS393S0200000_24.l1).k.getValue()), 0L);
        final Function1 function1 = null;
        Task.call(new Callable() { // from class: X.01xy
            @Override // java.util.concurrent.Callable
            public final Object call() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                String str2 = aid;
                String str3 = str;
                String str4 = closeMethod;
                String str5 = eventType;
                long j = jMax;
                Function1<EventMapBuilder, Unit> function12 = function1;
                eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                eventMapBuilderNewBuilder.appendParam("group_id", str3);
                eventMapBuilderNewBuilder.appendParam("author_id", str4);
                eventMapBuilderNewBuilder.appendParam("close_method", str5);
                eventMapBuilderNewBuilder.appendParam("toast_play_time", j);
                if (function12 != null) {
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    function12.invoke(eventMapBuilderNewBuilder);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("title_toast_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.LayerMaskMobEvent", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.LayerMaskMobEvent$titleToastCloseEvent$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        }, MobClickHelper.getExecutorService());
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ClickDescLayerMaskPopViewFragment$setDismissObserver$1$1_onChanged");
        final ClickDescLayerMaskPopViewFragment clickDescLayerMaskPopViewFragment = (ClickDescLayerMaskPopViewFragment) aObserverS393S0200000_24.l0;
        transmitHandler.post(new Runnable() { // from class: X.0e0y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                clickDescLayerMaskPopViewFragment.dismissAllowingStateLoss();
            }
        });
    }

    public static final void onChanged$3(AObserverS393S0200000_24 aObserverS393S0200000_24, Object obj) {
        FeedPlayerContext feedPlayerContext;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        PadContinuePlayToastPresenter padContinuePlayToastPresenter = (PadContinuePlayToastPresenter) aObserverS393S0200000_24.l0;
        padContinuePlayToastPresenter.o = zBooleanValue;
        if (zBooleanValue) {
            VideoItemParams videoItemParams = padContinuePlayToastPresenter.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
            if (padContinuePlayToastPresenter.shouldShow(videoItemParams)) {
                ((PadContinuePlayToastPresenter) aObserverS393S0200000_24.l0).n = false;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pageSelected awemeType=");
                sb.append(((PadContinuePlayToastPresenter) aObserverS393S0200000_24.l0).videoItemParams.getAweme().getAwemeType());
                sb.append(", duration=");
                sb.append(((PadContinuePlayToastPresenter) aObserverS393S0200000_24.l0).videoItemParams.getAweme().duration);
                ALog.i("PadContinuePlayToast", StringBuilderCache.release(sb));
                InterfaceC1659530tB6 interfaceC1659530tB6 = ((PadContinuePlayToastPresenter) aObserverS393S0200000_24.l0).videoItemParams.mFeedContext;
                if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                    feedPlayerContext.observer((Fragment) aObserverS393S0200000_24.l1, ((PadContinuePlayToastPresenter) aObserverS393S0200000_24.l0).f10051t);
                    return;
                }
                return;
            }
        }
        PadContinuePlayToastPresenter padContinuePlayToastPresenter2 = (PadContinuePlayToastPresenter) aObserverS393S0200000_24.l0;
        padContinuePlayToastPresenter2.getClass();
        ALog.i("PadContinuePlayToast", "dismiss");
        padContinuePlayToastPresenter2.W().setVisibility(8);
        TimonTransmit.android_view_View_removeCallbacks(padContinuePlayToastPresenter2.W(), padContinuePlayToastPresenter2.r);
        ((PadContinuePlayToastPresenter) aObserverS393S0200000_24.l0).X();
    }

    public AObserverS393S0200000_24(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
