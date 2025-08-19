package com.bytedance.android.live.liveinteract.chatroom.chatroom.seat;

import X.C0CJ3;
import X.C0CKO;
import X.C0CKP;
import X.C0Q18;
import X.C0Q1T;
import X.C0QGB;
import X.C0QGC;
import X.C307220BuH;
import X.C663220Pt7;
import X.C665310PwU;
import X.C667720Q0x;
import X.C668790Q5a;
import X.InterfaceC663260PtB;
import Y.AActionS579S0100000_15;
import Y.AConsumerS102S0100000_15;
import Y.AFunctionS448S0100000_15;
import android.graphics.drawable.Animatable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.animation.InteractAnimationController;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.LinkSucAnimationView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.SeatAnimationView;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.livesdk.chatroom.ui.DynamicEmojiView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdk.message.model.IOrderInfo;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class SeatAnimManager implements InterfaceC663260PtB {
    public final Function0<? extends IOrderInfo> LIZ;
    public final Map<String, SeatAnimationView> LIZIZ;
    public Disposable LIZJ;

    public SeatAnimManager(int i) {
        this(AFLambdaS312S0000000_15.get$arr$(73));
    }

    public SeatAnimManager(Function0 singerOrderInfoProvider) {
        Intrinsics.checkNotNullParameter(singerOrderInfoProvider, "singerOrderInfoProvider");
        this.LIZ = singerOrderInfoProvider;
        this.LIZIZ = new LinkedHashMap();
    }

    @Override // X.InterfaceC663260PtB
    public final void LIZ(C307220BuH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C665310PwU) {
            C665310PwU c665310PwU = (C665310PwU) event;
            if (LJFF(c665310PwU.LIZ)) {
                LJI(c665310PwU.LIZ);
                ALogger.d("SeatAnimManager", "#GuestBattleDebug# [onTaskStart] GuestBattle Anim coming, stop Emoji");
            }
        }
    }

    public final boolean LJFF(String str) {
        SeatAnimationView seatAnimationView;
        DynamicEmojiView dynamicEmojiView;
        if (str == null || (seatAnimationView = (SeatAnimationView) ((LinkedHashMap) this.LIZIZ).get(str)) == null || (dynamicEmojiView = seatAnimationView.e) == null) {
            return false;
        }
        return !(dynamicEmojiView.b.LIZ instanceof C0Q18);
    }

    public final void LJI(String userId) {
        DynamicEmojiView dynamicEmojiView;
        DynamicEmojiCoreInfo dynamicEmojiCoreInfoLIZ;
        Intrinsics.checkNotNullParameter(userId, "userId");
        SeatAnimationView seatAnimationView = (SeatAnimationView) ((LinkedHashMap) this.LIZIZ).get(userId);
        if (seatAnimationView != null && (dynamicEmojiView = seatAnimationView.e) != null && (dynamicEmojiCoreInfoLIZ = dynamicEmojiView.b.LIZ()) != null) {
            dynamicEmojiView.b.LIZIZ(new C667720Q0x(dynamicEmojiCoreInfoLIZ));
        }
    }

    public final void LIZLLL(IOrderInfo iOrderInfo) {
        String idString;
        if (iOrderInfo == null) {
            Iterator it = ((LinkedHashMap) this.LIZIZ).entrySet().iterator();
            while (it.hasNext()) {
                ((SeatAnimationView) ((Map.Entry) it.next()).getValue()).LIZ(new C663220Pt7(false));
            }
            return;
        }
        for (Map.Entry entry : ((LinkedHashMap) this.LIZIZ).entrySet()) {
            IInteractiveSongUserInfo topUserFlex = iOrderInfo.getTopUserFlex();
            if (topUserFlex != null) {
                idString = topUserFlex.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, entry.getKey())) {
                ((SeatAnimationView) entry.getValue()).LIZ(new C663220Pt7(true));
            } else {
                ((SeatAnimationView) entry.getValue()).LIZ(new C663220Pt7(false));
            }
        }
    }

    public final void LIZIZ(C0CJ3 event) {
        SeatAnimTaskState taskState;
        SeatAnimationView seatAnimationView;
        C0Q1T c0q1t;
        Intrinsics.checkNotNullParameter(event, "event");
        C0CKO.c.getClass();
        InteractAnimationController interactAnimationControllerLIZ = C0CKP.LIZ();
        if (interactAnimationControllerLIZ != null && interactAnimationControllerLIZ.LJIIJ(1)) {
            return;
        }
        InteractAnimationController interactAnimationControllerLIZ2 = C0CKP.LIZ();
        if (interactAnimationControllerLIZ2 != null && interactAnimationControllerLIZ2.LJIIJ(2)) {
            return;
        }
        InteractAnimationController interactAnimationControllerLIZ3 = C0CKP.LIZ();
        if (interactAnimationControllerLIZ3 != null && interactAnimationControllerLIZ3.LJIIJ(3)) {
            return;
        }
        C0QGB.LJJJI.getClass();
        C0QGB c0qgbLIZ = C0QGC.LIZ();
        if (c0qgbLIZ != null && c0qgbLIZ.P3("")) {
            return;
        }
        String idString = event.LIZ.LIZ.getIdString();
        if (TextUtils.isEmpty(idString)) {
            idString = String.valueOf(event.LIZ.LIZ.getIdString());
        }
        SeatAnimationView seatAnimationView2 = (SeatAnimationView) ((LinkedHashMap) this.LIZIZ).get(idString);
        if (seatAnimationView2 == null || (taskState = seatAnimationView2.getTaskState()) == null || taskState == SeatAnimTaskState.LINK_SUC_ANIM || taskState == SeatAnimTaskState.REVENUE_DRESS_ANIM || taskState == SeatAnimTaskState.THEMED_COMPETITION_ANIM || (seatAnimationView = (SeatAnimationView) ((LinkedHashMap) this.LIZIZ).get(idString)) == null || (c0q1t = seatAnimationView.a) == null) {
            return;
        }
        c0q1t.LIZJ(event);
    }

    public final void LJ(String userId, SeatAnimationView view) {
        String idString;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(view, "view");
        Map<String, SeatAnimationView> map = this.LIZIZ;
        userId.toString();
        map.put(userId, view);
        LinkSucAnimationView linkSucAnimationView = view.d;
        if (linkSucAnimationView != null) {
            linkSucAnimationView.h = false;
        }
        view.setSeatAnimTaskListener(this);
        IOrderInfo iOrderInfoInvoke = this.LIZ.invoke();
        if (iOrderInfoInvoke != null) {
            IInteractiveSongUserInfo topUserFlex = iOrderInfoInvoke.getTopUserFlex();
            if (topUserFlex != null) {
                idString = topUserFlex.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, userId)) {
                LIZLLL(iOrderInfoInvoke);
            }
        }
    }

    public final void LIZJ(final C0CJ3 event, final ILinkMicDynamicEmojiMessage message, ViewGroup container, View view) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(container, "container");
        C0CKO.c.getClass();
        InteractAnimationController interactAnimationControllerLIZ = C0CKP.LIZ();
        if (interactAnimationControllerLIZ != null && interactAnimationControllerLIZ.LJIIJ(1)) {
            return;
        }
        InteractAnimationController interactAnimationControllerLIZ2 = C0CKP.LIZ();
        if (interactAnimationControllerLIZ2 != null && interactAnimationControllerLIZ2.LJIIJ(2)) {
            return;
        }
        InteractAnimationController interactAnimationControllerLIZ3 = C0CKP.LIZ();
        if (interactAnimationControllerLIZ3 != null && interactAnimationControllerLIZ3.LJIIJ(3)) {
            return;
        }
        C0QGB.LJJJI.getClass();
        C0QGB c0qgbLIZ = C0QGC.LIZ();
        if (c0qgbLIZ != null && c0qgbLIZ.P3("")) {
            return;
        }
        if (TextUtils.isEmpty(event.LIZ.LIZ.getIdString())) {
            event.LIZ.LIZ.getIdString();
        }
        final HSImageView hSImageView = (HSImageView) container.findViewWithTag("emoj_animate_view");
        if (view == null) {
            return;
        }
        int width = view.getWidth();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(container, iArr2);
        int i = iArr[0] - iArr2[0];
        int i2 = iArr[1] - iArr2[1];
        if (hSImageView == null) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(width, width);
            hSImageView = new HSImageView(container.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams);
            hSImageView.setTag("emoj_animate_view");
            container.addView(hSImageView, layoutParams);
            hSImageView.measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(width, 1073741824));
            hSImageView.layout(i, i2, i + width, width + i2);
            hSImageView.invalidate();
        }
        if (event.LIZ.LIZIZ.isRandomEmoji) {
            this.LIZJ = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.SeatAnimManager$handleResultEmoji$1
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter<Unit> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    hSImageView.setVisibility(0);
                    HSImageView hSImageView2 = hSImageView;
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(LiveImageUtils.LIZIZ(-1, event.LIZ.LIZIZ.emojiDynamicImage()));
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                    final HSImageView hSImageView3 = hSImageView;
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<Object>() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.SeatAnimManager$handleResultEmoji$1.1
                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFailure(String str, Throwable th) {
                            super.onFailure(str, th);
                            ObservableEmitter<Unit> observableEmitter = it;
                            if (th == null) {
                                th = new Throwable("handleResultEmoji error!");
                            }
                            observableEmitter.onError(th);
                        }

                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                            if (animatable instanceof AnimatedDrawable2) {
                                C668790Q5a.LIZ((AnimatedDrawable2) animatable, new ALambdaS540S0200000_15(hSImageView3, (HSImageView) it, (ObservableEmitter<Unit>) 12));
                            }
                        }
                    });
                    hSImageView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                }
            }).doOnNext(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(hSImageView, event, 28), 67)).concatMap(new AFunctionS448S0100000_15(new ALambdaS899S0100000_15(event, 117), 1)).doOnComplete(new AActionS579S0100000_15(hSImageView, 3)).doOnError(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(hSImageView, 118), 67)).subscribe();
        } else {
            TimonTransmit.android_view_View_post(hSImageView, new Runnable() { // from class: X.0PxH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    hSImageView.setVisibility(0);
                    HSImageView hSImageView2 = hSImageView;
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(LiveImageUtils.LIZIZ(-1, event.LIZ.LIZIZ.emojiDynamicImage()));
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                    final C0CJ3 c0cj3 = event;
                    final HSImageView hSImageView3 = hSImageView;
                    final ILinkMicDynamicEmojiMessage iLinkMicDynamicEmojiMessage = message;
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<Object>() { // from class: X.0PxI
                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFailure(String str, Throwable th) {
                            super.onFailure(str, th);
                        }

                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                            Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                            final HSImageView hSImageView4 = hSImageView3;
                            final ILinkMicDynamicEmojiMessage iLinkMicDynamicEmojiMessage2 = iLinkMicDynamicEmojiMessage;
                            schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0Pz9
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    HSImageView hSImageView5 = hSImageView4;
                                    if (hSImageView5 != null) {
                                        hSImageView5.setVisibility(8);
                                    }
                                    ViewParent parent = hSImageView4.getParent();
                                    if (parent != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, hSImageView4);
                                    }
                                    C0AD5 dynamicEmoji = iLinkMicDynamicEmojiMessage2.getDynamicEmoji();
                                    if (dynamicEmoji instanceof TalkRoomBaseDynamicEmoji) {
                                        RxBus.LIZJ().LIZ(new C0Q1A((TalkRoomBaseDynamicEmoji) dynamicEmoji));
                                    }
                                }
                            }, c0cj3.LIZ.LIZIZ.getDynamicAnimDuration(), TimeUnit.MILLISECONDS);
                        }
                    });
                    hSImageView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                }
            });
        }
    }
}
