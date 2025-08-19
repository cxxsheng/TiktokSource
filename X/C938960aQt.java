package X;

import Y.AConsumerS109S0100000_22;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Looper;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.ActionConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Part;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.TriggerStrategy;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.view.FeedBottomBtnTemplateView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.live.extend.FeedLiveBottomExtendHelper;
import com.ss.android.ugc.aweme.live.extend.IFetchRoomApi;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.0aQt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C938960aQt extends FeedBottomBtnTemplatePresenter {
    public static final C938980aQv I;

    /* renamed from: J, reason: collision with root package name */
    public static long f2735J;
    public static final int K;
    public static final int L;
    public final String A;
    public final String B;
    public long C;
    public VideoItemParams D;
    public Disposable E;
    public final int F;
    public FeedLiveBottomExtendHelper G;
    public final Lazy H;

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final Keva LJJLI() {
        return (Keva) this.H.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        super.LJJJJ();
        Disposable disposable = this.E;
        if (disposable != null) {
            disposable.dispose();
        }
        EventBusWrapper.unregister(this);
        this.C = 0L;
        this.G = null;
    }

    public final Room LJJLIIIIJ() {
        User author;
        IRoom room;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (author = awemeLJJIJLIJ.getAuthor()) != null && (room = author.getRoom()) != null) {
            return AwemeUtilsKt.toRoom(room);
        }
        return null;
    }

    static {
        C938980aQv c938980aQv = (C938980aQv) ABManager.getInstance().getValueSafely(true, "live_feed_bottom_extend_config", 31744, C938980aQv.class, null);
        if (c938980aQv == null) {
            c938980aQv = new C938980aQv();
        }
        I = c938980aQv;
        K = 1;
        L = 2;
    }

    public final PreviewExtendArea LJJL() {
        User author;
        IRoom room;
        IPreviewExposeData exposeData;
        IPreviewExtendArea previewExtend;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (author = awemeLJJIJLIJ.getAuthor()) != null && (room = author.getRoom()) != null && (exposeData = room.getExposeData()) != null && (previewExtend = exposeData.getPreviewExtend()) != null) {
            FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(previewExtend);
            if (flexOriginInstance instanceof PreviewExtendArea) {
                return (PreviewExtendArea) flexOriginInstance;
            }
        }
        return null;
    }

    public final void LJJLIIIJJI() {
        ViewGroup.LayoutParams layoutParams;
        this.q.LIZIZ();
        View view = getView();
        if (view != null) {
            layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = this.F;
            }
        } else {
            layoutParams = null;
        }
        View view2 = getView();
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
    }

    public final boolean LJJLIIIJLJLI() {
        String eventType;
        Aweme aweme;
        Keva kevaLJJLI = LJJLI();
        Intrinsics.checkNotNullExpressionValue(kevaLJJLI, "<get-keva>(...)");
        VideoItemParams videoItemParams = this.D;
        if (videoItemParams == null || (eventType = videoItemParams.getEventType()) == null) {
            eventType = "";
        }
        VideoItemParams videoItemParams2 = this.D;
        if (videoItemParams2 != null) {
            aweme = videoItemParams2.getAweme();
        } else {
            aweme = null;
        }
        return C939090aR6.LIZIZ(kevaLJJLI, eventType, aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        super.LJJIJL();
        if (this.q.isShowing()) {
            long j = LJJLI().getLong(this.B, 0L) + 1;
            LJJLI().storeLong(this.B, j);
            if (j >= I.LIZJ()) {
                Keva kevaLJJLI = LJJLI();
                if (kevaLJJLI != null) {
                    kevaLJJLI.storeLong("FEED_LIVE_BOTTOM_EXTEND_DONT_SHOW_DAYS_KEVA", System.currentTimeMillis());
                }
                LJJLI().storeLong(this.B, 0L);
            }
        }
        LJJLIIIJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
    public final void LJJJJLL() {
        ViewGroup.LayoutParams layoutParams;
        long id;
        if (!ABManager.getInstance().getBooleanValue(true, "live_preview_bottom_extend_anim_exp", 31744, false) && !C924130a2y.LIZIZ) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(500L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 116));
            valueAnimatorOfFloat.start();
        } else {
            View view = getView();
            if (view != null) {
                layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = this.F;
                }
            } else {
                layoutParams = null;
            }
            View view2 = getView();
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
            View view3 = getView();
            if (view3 != null) {
                view3.requestLayout();
            }
        }
        Room roomLJJLIIIIJ = LJJLIIIIJ();
        if (roomLJJLIIIIJ != null) {
            id = roomLJJLIIIIJ.getId();
        } else {
            id = 0;
        }
        this.C = id;
        f2735J = System.currentTimeMillis();
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            awemeLJJIJLIJ.feedLiveExtendShowing = K;
        }
        LJJLIIIJILLIZJL(false);
    }

    public final void LJJLIIIJ() {
        Disposable disposable = this.E;
        if (disposable != null) {
            disposable.dispose();
        }
        EventBusWrapper.unregister(this);
        this.C = 0L;
        this.G = null;
        if (!this.q.isShowing()) {
            return;
        }
        if (!ABManager.getInstance().getBooleanValue(true, "live_preview_bottom_extend_anim_exp", 31744, false) && !C924130a2y.LIZIZ) {
            final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(500L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 117));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0aQz
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LJJLIIIJJI();
                }
            });
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                valueAnimatorOfFloat.start();
            } else {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0aR1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        valueAnimatorOfFloat.start();
                    }
                });
            }
        } else if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LJJLIIIJJI();
        } else {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0aR0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJLIIIJJI();
                }
            });
        }
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            awemeLJJIJLIJ.feedLiveExtendShowing = L;
        }
    }

    @Subscribe
    public final void onHeadEnterLive(C927170a7s event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJJLIIIJ();
    }

    public final void LJJLIIIJJIZ(PreviewExtendArea previewExtendArea) {
        User author;
        IRoom room;
        IPreviewExposeData exposeData;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (author = awemeLJJIJLIJ.getAuthor()) != null && (room = author.getRoom()) != null && (exposeData = room.getExposeData()) != null) {
            exposeData.setPreviewExtendFlex(previewExtendArea);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C938960aQt(IFeedBottomBtnAbility ability) {
        super(ability);
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.A = "live_information";
        this.B = "FEED_LIVE_BOTTOM_EXTEND_NOT_CLICK_TIMES_KEVA";
        this.F = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.H = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(918));
    }

    public final void LJJLIIIJLLLLLLLZ(String str) {
        FeedBottomBtnTemplateView feedBottomBtnTemplateView;
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            View view = getView();
            if ((view instanceof FeedBottomBtnTemplateView) && (feedBottomBtnTemplateView = (FeedBottomBtnTemplateView) view) != null) {
                StringBuilder sb = new StringBuilder(str);
                try {
                    if (sb.length() >= 15) {
                        sb.replace(14, sb.length(), "...");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ext4.fee86", "resite", "java/lang/Exception", ProfileManager.VERSION);
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                feedBottomBtnTemplateView.setSingleBtnText(string);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
    public final void LJJJZ(TriggerStrategy triggerStrategy) {
        long id;
        String eventType;
        String aid;
        Long lSafeToLong;
        Intrinsics.checkNotNullParameter(triggerStrategy, "triggerStrategy");
        if (LJJLIIIJLJLI() && !this.q.isShowing()) {
            if (triggerStrategy == TriggerStrategy.DIRECT_SHOW) {
                super.LJJJZ(triggerStrategy);
                return;
            }
            if (LJJLIIIJLJLI() && !this.q.isShowing()) {
                Disposable disposable = this.E;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.E = null;
                IFetchRoomApi.LIZ.getClass();
                IFetchRoomApi iFetchRoomApiLIZ = C938970aQu.LIZ();
                Room roomLJJLIIIIJ = LJJLIIIIJ();
                long jLongValue = 0;
                if (roomLJJLIIIIJ != null) {
                    id = roomLJJLIIIIJ.getId();
                } else {
                    id = 0;
                }
                VideoItemParams videoItemParams = this.D;
                if (videoItemParams == null || (eventType = videoItemParams.getEventType()) == null) {
                    eventType = "";
                }
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null && (aid = awemeLJJIJLIJ.getAid()) != null && (lSafeToLong = ExtKt.safeToLong(aid)) != null) {
                    jLongValue = lSafeToLong.longValue();
                }
                this.E = iFetchRoomApiLIZ.fetchRoomInfo(id, "extend_area_video", eventType, jLongValue).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 595), 224), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 596), 224));
            }
        }
    }

    public final void LJJLIIIJILLIZJL(boolean z) {
        String str;
        String uid;
        Long lValueOf;
        String eventType;
        String aid;
        Integer numValueOf;
        String requestId;
        String requestId2;
        String str2;
        ActionConfig actionCfg;
        Map<String, String> actionParam;
        User author;
        IRoom room;
        User author2;
        IRoom room2;
        User author3;
        if (z) {
            str = "livesdk_livehead_expand_click";
        } else {
            str = "livesdk_livehead_expand_show";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String str3 = null;
        if (awemeLJJIJLIJ != null && (author3 = awemeLJJIJLIJ.getAuthor()) != null) {
            uid = author3.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", uid);
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (author2 = awemeLJJIJLIJ2.getAuthor()) != null && (room2 = author2.getRoom()) != null) {
            lValueOf = Long.valueOf(room2.getId());
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", lValueOf);
        VideoItemParams videoItemParams = this.D;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", eventType);
        eventMapBuilderNewBuilder.appendParam("enter_method", "video_head");
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null) {
            aid = awemeLJJIJLIJ3.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("video_id", aid);
        PreviewExtendArea previewExtendAreaLJJL = LJJL();
        if (previewExtendAreaLJJL != null) {
            numValueOf = Integer.valueOf(previewExtendAreaLJJL.getExtendType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("livehead_expand_type", numValueOf);
        Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
        if (awemeLJJIJLIJ4 != null) {
            requestId = awemeLJJIJLIJ4.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("request_id", requestId);
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
        if (awemeLJJIJLIJ5 != null) {
            requestId2 = awemeLJJIJLIJ5.getRequestId();
        } else {
            requestId2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId2));
        eventMapBuilderNewBuilder.appendParam("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(LJJIJLIJ()));
        Aweme awemeLJJIJLIJ6 = LJJIJLIJ();
        if (awemeLJJIJLIJ6 != null && (author = awemeLJJIJLIJ6.getAuthor()) != null && (room = author.getRoom()) != null && room.isLifeLocal()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_life", str2);
        PreviewExtendArea previewExtendAreaLJJL2 = LJJL();
        if (previewExtendAreaLJJL2 != null && (actionCfg = previewExtendAreaLJJL2.getActionCfg()) != null && (actionParam = actionCfg.getActionParam()) != null) {
            str3 = actionParam.get("livehead_info_json");
        }
        eventMapBuilderNewBuilder.appendParam("livehead_info_json", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.extend.FeedLiveBottomExtendPresenterV2", "com.ss.android.ugc.aweme.live.extend.FeedLiveBottomExtendPresenterV2", "logMob", "(Z)V", "0");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFeedExtendDataChange(C938600aQJ event) {
        long roomId;
        String eventType;
        List<Part> midPart;
        String eventType2;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        long j = event.LIZ;
        Room roomLJJLIIIIJ = LJJLIIIIJ();
        if (roomLJJLIIIIJ != null) {
            roomId = roomLJJLIIIIJ.getRoomId();
        } else {
            roomId = this.C;
        }
        if (j != roomId) {
            return;
        }
        if (event.LIZJ) {
            LJJLIIIJ();
            return;
        }
        PreviewExtendArea previewExtendAreaLJJL = LJJL();
        if (previewExtendAreaLJJL != null && Intrinsics.areEqual(previewExtendAreaLJJL.getNoNeedPoll(), Boolean.TRUE)) {
            return;
        }
        String strLIZIZ = null;
        if (this.q.isShowing()) {
            if (TextUtils.isEmpty(event.LIZIZ)) {
                LJJLIIIJJIZ(null);
                LJJLIIIJ();
                return;
            }
            try {
                PreviewExtendArea previewExtendArea = (PreviewExtendArea) GsonHelper.get().fromJson(event.LIZIZ, PreviewExtendArea.class);
                List<Part> midPart2 = previewExtendArea.getMidPart();
                if (midPart2 != null && !midPart2.isEmpty()) {
                    FeedLiveBottomExtendHelper feedLiveBottomExtendHelper = this.G;
                    if (feedLiveBottomExtendHelper != null) {
                        PreviewExtendArea previewExtendArea2 = feedLiveBottomExtendHelper.LIZ;
                        if (previewExtendArea2 != null) {
                            midPart = previewExtendArea2.getMidPart();
                        } else {
                            midPart = null;
                        }
                        if (TextUtils.equals(FeedLiveBottomExtendHelper.LIZ(midPart), FeedLiveBottomExtendHelper.LIZ(previewExtendArea.getMidPart()))) {
                            Integer numValueOf2 = Integer.valueOf(previewExtendArea.getExtendType());
                            if (previewExtendArea2 != null) {
                                numValueOf = Integer.valueOf(previewExtendArea2.getExtendType());
                            } else {
                                numValueOf = null;
                            }
                            if (Intrinsics.areEqual(numValueOf2, numValueOf)) {
                                return;
                            }
                        }
                        LJJLIIIJJIZ(previewExtendArea);
                        FeedLiveBottomExtendHelper feedLiveBottomExtendHelper2 = this.G;
                        if (feedLiveBottomExtendHelper2 != null) {
                            PreviewExtendArea previewExtendAreaLJJL2 = LJJL();
                            Aweme awemeLJJIJLIJ = LJJIJLIJ();
                            VideoItemParams videoItemParams = this.D;
                            if (videoItemParams != null) {
                                eventType2 = videoItemParams.getEventType();
                            } else {
                                eventType2 = null;
                            }
                            feedLiveBottomExtendHelper2.LIZLLL(previewExtendAreaLJJL2, awemeLJJIJLIJ, eventType2);
                        }
                        FeedLiveBottomExtendHelper feedLiveBottomExtendHelper3 = this.G;
                        if (feedLiveBottomExtendHelper3 != null) {
                            strLIZIZ = feedLiveBottomExtendHelper3.LIZIZ();
                        }
                        LJJLIIIJLLLLLLLZ(strLIZIZ);
                        return;
                    }
                    return;
                }
                LJJLIIIJJIZ(null);
                LJJLIIIJ();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ext4.fee86", "ofeext3dcha", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        if (!TextUtils.isEmpty(event.LIZIZ) && LJJLIIIJLJLI() && this.G == null) {
            try {
                PreviewExtendArea previewExtendArea3 = (PreviewExtendArea) GsonHelper.get().fromJson(event.LIZIZ, PreviewExtendArea.class);
                List<Part> midPart3 = previewExtendArea3.getMidPart();
                if (midPart3 != null && !midPart3.isEmpty()) {
                    LJJLIIIJJIZ(previewExtendArea3);
                    FeedLiveBottomExtendHelper feedLiveBottomExtendHelper4 = new FeedLiveBottomExtendHelper();
                    this.G = feedLiveBottomExtendHelper4;
                    PreviewExtendArea previewExtendAreaLJJL3 = LJJL();
                    Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                    VideoItemParams videoItemParams2 = this.D;
                    if (videoItemParams2 != null) {
                        eventType = videoItemParams2.getEventType();
                    } else {
                        eventType = null;
                    }
                    feedLiveBottomExtendHelper4.LIZLLL(previewExtendAreaLJJL3, awemeLJJIJLIJ2, eventType);
                    FeedLiveBottomExtendHelper feedLiveBottomExtendHelper5 = this.G;
                    if (feedLiveBottomExtendHelper5 != null) {
                        strLIZIZ = feedLiveBottomExtendHelper5.LIZIZ();
                    }
                    LJJLIIIJLLLLLLLZ(strLIZIZ);
                    LJJJZ(TriggerStrategy.DIRECT_SHOW);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.ext4.fee86", "ofeext3dcha", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        if (qModel instanceof VideoItemParams) {
            this.D = (VideoItemParams) qModel;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0190  */
    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLI(android.view.View r16, X.C20273214Ed r17) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C938960aQt.LJJJJLI(android.view.View, X.14Ed):void");
    }
}
