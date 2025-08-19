package com.bytedance.android.gamecp.business.commentlynx;

import X.C1034500cuz;
import X.C1034590cv8;
import X.C1034630cvC;
import X.C12IY;
import X.RunnableC1034510cv0;
import Y.ACListenerS61S0100000_24;
import android.util.LruCache;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.commentlynx.FeedGameCommentCardPresenter;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.android.gamecp_business_impl.service.commentlynx.utils.GamePromoteKeva;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.gamepromote.view.GameRatingView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS137S0110000_24;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class FeedGameCommentCardPresenter extends FeedKtAsyncPresenter {
    public static final /* synthetic */ int x = 0;
    public final CleanModeCommand q;
    public final RunnableC1034510cv0 r;
    public C1034630cvC s;

    /* renamed from: t, reason: collision with root package name */
    public int f5388t;
    public Disposable u;
    public Disposable v;
    public Disposable w;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
    }

    public final View getContainerView() {
        return getQuery().LJIIJ(R.id.js2).LJJIJL();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        View containerView = getContainerView();
        if (containerView != null) {
            TimonTransmit.android_view_View_removeCallbacks(containerView, this.r);
        }
        getQuery().LJJ(new ALambdaS855S0100000_24(this, 1));
        getQuery().LJJ(new ALambdaS137S0110000_24(this, true, 0));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        View containerView = getContainerView();
        if (containerView != null) {
            TimonTransmit.android_view_View_removeCallbacks(containerView, this.r);
        }
        Disposable disposable = this.w;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.u;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.v;
        if (disposable3 != null) {
            disposable3.dispose();
        }
    }

    public final void LJJJJLI() {
        View containerView = getContainerView();
        if (containerView == null || !LJJJJLL()) {
            return;
        }
        containerView.setAlpha(1.0f);
        getQuery().LJJ(new ALambdaS549S0200000_24(containerView, this, 1));
    }

    public final boolean LJJJJLL() {
        Float fValueOf;
        View containerView = getContainerView();
        if (containerView != null && containerView.getVisibility() == 0) {
            View containerView2 = getContainerView();
            if (containerView2 != null) {
                fValueOf = Float.valueOf(containerView2.getAlpha());
            } else {
                fValueOf = null;
            }
            if (Intrinsics.areEqual(fValueOf, 1.0f)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0cv0] */
    public FeedGameCommentCardPresenter() {
        CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "FeedGameCommentCardPresenter");
        cleanModeCommand.LIZLLL();
        cleanModeCommand.LJFF = false;
        cleanModeCommand.LIZ();
        cleanModeCommand.LIZJ();
        cleanModeCommand.LJIIIIZZ(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.ihc), Integer.valueOf(R.id.b3i), Integer.valueOf(R.id.igb), Integer.valueOf(R.id.izc)}));
        this.q = cleanModeCommand;
        this.r = new Runnable() { // from class: X.0cv0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                String aid;
                int i;
                String str2;
                FeedGameCommentCardPresenter feedGameCommentCardPresenter = this.a;
                feedGameCommentCardPresenter.getQuery().LJJ(new ALambdaS137S0110000_24(feedGameCommentCardPresenter, false, 0));
                FeedGameCommentCardPresenter feedGameCommentCardPresenter2 = this.a;
                View containerView = feedGameCommentCardPresenter2.getContainerView();
                if (containerView != null && !feedGameCommentCardPresenter2.LJJJJLL()) {
                    feedGameCommentCardPresenter2.getQuery().LJJ(new ALambdaS832S0100000_1(containerView, 8));
                    Lazy lazy = GamePromoteKeva.LIZ;
                    C1034630cvC c1034630cvC = feedGameCommentCardPresenter2.s;
                    String str3 = null;
                    if (c1034630cvC != null) {
                        str = c1034630cvC.LIZ;
                    } else {
                        str = null;
                    }
                    Aweme aweme = feedGameCommentCardPresenter2.LJJIZ().getAweme();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    String eventType = feedGameCommentCardPresenter2.LJJIZ().getEventType();
                    Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                    if (str != null && aid != null) {
                        String curUserId = AccountProxyService.userService().getCurUserId();
                        Keva kevaLIZIZ = GamePromoteKeva.LIZIZ();
                        Intrinsics.checkNotNull(curUserId);
                        int i2 = kevaLIZIZ.getInt(GamePromoteKeva.LIZ(str, curUserId, true), 0);
                        int i3 = GamePromoteKeva.LIZIZ().getInt(GamePromoteKeva.LIZ(str, curUserId, false), 0);
                        i = i2 + i3;
                        if (Intrinsics.areEqual(eventType, "personal_homepage")) {
                            GamePromoteKeva.LIZIZ().storeInt(GamePromoteKeva.LIZ(str, curUserId, true), i2 + 1);
                        } else if (!GamePromoteKeva.LIZLLL(aid)) {
                            LruCache<String, C1034630cvC> lruCache = C12IY.LIZ;
                            HashSet<String> hashSet = C12IY.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(AccountProxyService.userService().getCurUserId());
                            sb.append('#');
                            sb.append(aid);
                            if (!hashSet.contains(StringBuilderCache.release(sb))) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(AccountProxyService.userService().getCurUserId());
                                sb2.append('#');
                                sb2.append(aid);
                                hashSet.add(StringBuilderCache.release(sb2));
                                GamePromoteKeva.LIZIZ().storeInt(GamePromoteKeva.LIZ(str, curUserId, false), i3 + 1);
                                Set<String> stringSet = GamePromoteKeva.LIZIZ().getStringSet("comment_has_show", SetsKt__SetsKt.emptySet());
                                stringSet.add(aid);
                                GamePromoteKeva.LIZIZ().storeStringSet("comment_has_show", stringSet);
                            }
                        }
                        i++;
                    } else {
                        i = -1;
                    }
                    feedGameCommentCardPresenter2.f5388t = i;
                    C1034630cvC c1034630cvC2 = feedGameCommentCardPresenter2.s;
                    if (c1034630cvC2 != null) {
                        str2 = c1034630cvC2.LIZ;
                        str3 = c1034630cvC2.LIZIZ;
                    } else {
                        str2 = null;
                    }
                    String eventType2 = feedGameCommentCardPresenter2.LJJIZ().getEventType();
                    Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
                    int i4 = feedGameCommentCardPresenter2.f5388t;
                    String aid2 = feedGameCommentCardPresenter2.LJJIZ().getAweme().getAid();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    if (str2 == null) {
                        str2 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("game_id", str2);
                    if (str3 == null) {
                        str3 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("game_name", str3);
                    eventMapBuilderNewBuilder.appendParam("enter_from", eventType2);
                    eventMapBuilderNewBuilder.appendParam("author_id", AccountProxyService.userService().getCurUserId());
                    eventMapBuilderNewBuilder.appendParam("video_id", aid2);
                    eventMapBuilderNewBuilder.appendParam("promote_scene", UGCMonitor.TYPE_VIDEO);
                    eventMapBuilderNewBuilder.appendParam("show_time", i4);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("game_comment_invite_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.gamecp_business_impl.service.commentlynx.GamePromoteMob", "com.bytedance.android.gamecp_business_impl.service.commentlynx.GamePromoteMob", "onGameCommentInviteShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "0");
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        String str;
        String str2;
        View containerView;
        if (!this.d) {
            return;
        }
        C1034630cvC c1034630cvC = this.s;
        String str3 = null;
        if (c1034630cvC != null && (str = c1034630cvC.LIZ) != null && !C1034590cv8.LIZ.contains(C1034590cv8.LIZ(str))) {
            Lazy lazy = GamePromoteKeva.LIZ;
            C1034630cvC c1034630cvC2 = this.s;
            if (c1034630cvC2 != null) {
                str2 = c1034630cvC2.LIZ;
            } else {
                str2 = null;
            }
            if (!GamePromoteKeva.LIZJ(str2)) {
                if (Intrinsics.areEqual(LJJIZ().getEventType(), "personal_homepage")) {
                    C1034630cvC c1034630cvC3 = this.s;
                    if (c1034630cvC3 != null) {
                        str3 = c1034630cvC3.LIZ;
                    }
                    String eventType = LJJIZ().getEventType();
                    Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                    if (C1034500cuz.LIZ(str3, eventType)) {
                        return;
                    }
                }
                if (!LJJJJLL() && (containerView = getContainerView()) != null) {
                    TimonTransmit.android_view_View_postDelayed(containerView, this.r, 1000L);
                }
            }
        }
    }

    public final void LJJJJZ() {
        Observable<GamecpSubscriberJsEvent> observableObserveOn = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("EVALUATION_PUBLISH_COMMENT_NOTIFICATION").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        this.u = RxUtilKt.LJII(observableObserveOn, AFLambdaS382S0000000_24.get$arr$(0));
        Observable<GamecpSubscriberJsEvent> observableObserveOn2 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("EVALUATION_PUBLISH_SCORE_NOTIFICATION").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn2, "observeOn(...)");
        this.v = RxUtilKt.LJII(observableObserveOn2, AFLambdaS382S0000000_24.get$arr$(1));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJIZL(int i) {
        C1034630cvC c1034630cvC;
        if (!this.d || (c1034630cvC = this.s) == null) {
            return;
        }
        String str = c1034630cvC.LIZ;
        if (str == null || C1034590cv8.LIZ.contains(C1034590cv8.LIZ(str))) {
            LJJJJLI();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        LruCache<String, C1034630cvC> lruCache = C12IY.LIZ;
        C1034630cvC c1034630cvCLIZ = C12IY.LIZ(LJJIZ());
        if (c1034630cvCLIZ != null) {
            this.s = c1034630cvCLIZ;
            TextView textView = (TextView) getQuery().LJIIJ(R.id.jq6).LJJIJL();
            if (textView != null) {
                C1034630cvC c1034630cvC = this.s;
                if (c1034630cvC != null) {
                    str = c1034630cvC.LIZIZ;
                } else {
                    str = null;
                }
                textView.setText(str);
            }
            getQuery().LJJ(new ALambdaS855S0100000_24(this, 0));
            if (HostProxy.getHostService().getHostSettingService().LJJIIJ() && !HostProxy.getHostService().getLiveService().LIZIZ()) {
                this.w = HostProxy.getHostService().getLiveService().LLILII(new Runnable() { // from class: X.0cv5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJJJZ();
                    }
                });
            } else {
                LJJJJZ();
            }
            GameRatingView gameRatingView = (GameRatingView) getQuery().LJIIJ(R.id.jq5).LJJIJL();
            if (gameRatingView != null) {
                int childCount = gameRatingView.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(gameRatingView, i);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setSelected(false);
                    }
                }
                gameRatingView.b = new ALambdaS908S0100000_24(this, 5);
            }
            getQuery().LJIIJ(R.id.js3).LJFF(new ACListenerS61S0100000_24(this, 4));
        }
    }
}
