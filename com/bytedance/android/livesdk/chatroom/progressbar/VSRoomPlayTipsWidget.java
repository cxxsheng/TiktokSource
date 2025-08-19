package com.bytedance.android.livesdk.chatroom.progressbar;

import X.AnonymousClass0701;
import X.C06XK;
import X.C07JV;
import X.C1483580obJ;
import X.C1613106De;
import X.C1621630sBy;
import X.C1665706Xk;
import X.C1666406Xr;
import X.C1718006hL;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import X.InterfaceC1665506Xi;
import X.InterfaceC1668106Yi;
import Y.AConsumerS91S0100000_3;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class VSRoomPlayTipsWidget extends LiveRecyclableWidget implements InterfaceC1668106Yi {
    public final String a;
    public Integer b;
    public TextView c;
    public FrameLayout d;
    public InterfaceC1665506Xi e;
    public Animator f;
    public C1666406Xr g;
    public CompositeDisposable h;
    public String i;
    public Disposable j;
    public CompositeDisposable k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C1718006hL f6278m;
    public boolean n;
    public int o;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f3d;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public VSRoomPlayTipsWidget() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPlayTipsWidget[");
        sb.append(hashCode());
        sb.append(']');
        this.a = StringBuilderCache.release(sb);
        this.h = new CompositeDisposable();
        this.i = "";
        this.k = new CompositeDisposable();
        this.o = 1;
    }

    public final void Jg() {
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyLJII;
        if (PadConfigUtils.LIZJ()) {
            PadOrientation value = null;
            C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null);
            if (c07jvLJIJI != null && (interfaceC1162704ZyLJII = c07jvLJIJI.LJII()) != null) {
                value = interfaceC1162704ZyLJII.getValue();
            }
            if (value == PadOrientation.LANDSCAPE) {
                C06XK c06xkProvideVSPlayerViewControlService = ((IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class)).provideVSPlayerViewControlService(this.dataCenter);
                if (c06xkProvideVSPlayerViewControlService != null) {
                    c06xkProvideVSPlayerViewControlService.setVisibilityStatus(true);
                }
                ALogger.d(this.a, "PadOrientation.LANDSCAPE,do show player control");
            }
        }
    }

    public final void Ig() {
        final TextView textView = this.c;
        if (textView != null && textView.getVisibility() != 8) {
            if (this.f != null) {
                ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(100L);
                duration.addUpdateListener(new AUListenerS189S0100000_1(textView, 35));
                TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.06Xh
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        UtilityKotlinExtentionsKt.LJIJJ(textView);
                        this.f = null;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        UtilityKotlinExtentionsKt.LJIJJ(textView);
                        this.f = null;
                    }
                });
                this.f = duration;
                duration.start();
            } else {
                UtilityKotlinExtentionsKt.LJIJJ(textView);
            }
        }
        FrameLayout frameLayout = this.d;
        if (frameLayout != null && frameLayout.getVisibility() != 8) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            UtilityKotlinExtentionsKt.LJIJJ(frameLayout);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C06XK c06xkProvideVSPlayerViewControlService;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtLIZIZ;
        Disposable disposable;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtLIZIZ = c07jvLJIJI.LIZIZ()) != null && this.o == interfaceC1162204ZtLIZIZ.getValue().intValue() && (disposable = this.j) != null) {
            disposable.dispose();
        }
        this.k.clear();
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            c06xkProvideVSPlayerViewControlService.LJ(PlayerViewControl.KEY.PlayTip);
        }
        this.l = false;
    }

    /* renamed from: com.bytedance.android.livesdk.chatroom.progressbar.VSRoomPlayTipsWidget$onLoad$4, reason: invalid class name */
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<C1483580obJ, Unit> {
        public AnonymousClass4(Object obj) {
            super(1, obj, VSRoomPlayTipsWidget.class, "onLiveInputEvent", "onLiveInputEvent(Lcom/bytedance/android/livesdk/chatroom/event/LiveInputEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C1483580obJ c1483580obJ) {
            invoke2(c1483580obJ);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C1483580obJ p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((VSRoomPlayTipsWidget) this.receiver).onLiveInputEvent(p0);
        }
    }

    public final void onLiveInputEvent(C1483580obJ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.n = event.LIZIZ;
        ViewGroup containerView = this.containerView;
        Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
        UtilityKotlinExtentionsKt.LJJIFFI(containerView, !this.n);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008e  */
    @Override // X.InterfaceC1668106Yi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean canControlByPlayer(com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl.KEY r8) {
        /*
            r7 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl$KEY r0 = com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl.KEY.PlayTip
            r2 = 1
            if (r8 != r0) goto La5
            java.lang.Class<com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService> r0 = com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService r1 = (com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService) r1
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r7.dataCenter
            X.06XK r0 = r1.provideVSPlayerViewControlService(r0)
            if (r0 == 0) goto L8a
            boolean r0 = r0.getVisibilityStatus()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
        L22:
            java.lang.Class<com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService> r0 = com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService r1 = (com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService) r1
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r7.dataCenter
            com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService r1 = r1.provideVSProgressService(r0)
            java.lang.String r5 = "dataCenter"
            r6 = 0
            if (r1 == 0) goto L88
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r7.dataCenter
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            X.06hL r0 = r1.provideContext(r0)
            if (r0 == 0) goto L88
            X.04Zt r0 = r0.ql1()
            if (r0 == 0) goto L88
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r2) goto L88
            r3 = 1
        L53:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r7.dataCenter
            X.07PA r0 = X.C07NN.LIZLLL(r0)
            boolean r0 = r0.ch()
            if (r0 != 0) goto L86
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r7.dataCenter
            X.07PA r1 = X.C07NN.LIZLLL(r0)
            com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum r0 = com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum.ALL
            boolean r0 = r1.Gg(r0)
            if (r0 != 0) goto L86
            r1 = 0
        L6e:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r7.dataCenter
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            boolean r0 = com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt.LIZLLL(r0, r2)
            if (r0 == 0) goto L8c
            if (r3 != 0) goto L8e
            if (r1 == 0) goto La5
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto La5
            return r6
        L86:
            r1 = 1
            goto L6e
        L88:
            r3 = 0
            goto L53
        L8a:
            r4 = 0
            goto L22
        L8c:
            if (r3 == 0) goto La5
        L8e:
            X.06hL r0 = r7.f6278m
            if (r0 == 0) goto La5
            X.04Zt r0 = r0.rl1()
            if (r0 == 0) goto La5
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r0 = r0 ^ 1
            return r0
        La5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.progressbar.VSRoomPlayTipsWidget.canControlByPlayer(com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl$KEY):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        int iIntValue;
        C1718006hL c1718006hLProvideContext;
        C1666406Xr c1666406XrProvideVSPlayTipsContext;
        InterfaceC1616790s4A<String> interfaceC1616790s4AZk1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        PublishSubject publishSubjectOnEvent2;
        Disposable disposableSubscribe2;
        Integer num;
        C07JV c07jvLJIJI;
        C1613106De c1613106De;
        long j;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJIL;
        C06XK c06xkProvideVSPlayerViewControlService;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtLIZIZ;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tipWidget start to load, dataCenter:");
        sb.append(this.dataCenter.hashCode());
        ALogger.i(str, StringBuilderCache.release(sb));
        this.k = new CompositeDisposable();
        String str2 = null;
        C07JV c07jvLJIJI2 = AnonymousClass0701.LJIJI(this.dataCenter, null);
        if (c07jvLJIJI2 != null && (interfaceC1162204ZtLIZIZ = c07jvLJIJI2.LIZIZ()) != null) {
            iIntValue = interfaceC1162204ZtLIZIZ.getValue().intValue();
        } else {
            iIntValue = 1;
        }
        this.o = iIntValue;
        this.e = ((IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class)).provideVSPlayerTipService(this.dataCenter);
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService = ((IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class)).provideVSProgressService(this.dataCenter);
        if (iPlayerProgressServiceProvideVSProgressService != null) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(dataCenter);
        } else {
            c1718006hLProvideContext = null;
        }
        this.f6278m = c1718006hLProvideContext;
        InterfaceC1665506Xi interfaceC1665506Xi = this.e;
        if (interfaceC1665506Xi != null) {
            c1666406XrProvideVSPlayTipsContext = interfaceC1665506Xi.provideVSPlayTipsContext();
        } else {
            c1666406XrProvideVSPlayTipsContext = null;
        }
        this.g = c1666406XrProvideVSPlayTipsContext;
        this.c = (TextView) findViewById(R.id._3e8_res_0x7f0abf28);
        this.d = (FrameLayout) findViewById(R.id.fj__res_0x7f0a284e);
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            PlayerViewControl.KEY key = PlayerViewControl.KEY.PlayTip;
            PlayerViewControl.Type type = PlayerViewControl.Type.BOTTOM;
            PlayerViewControl.Style style = PlayerViewControl.Style.ATTACH;
            ViewGroup containerView = this.containerView;
            Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
            c06xkProvideVSPlayerViewControlService.LIZLLL(15.0f, containerView, this, key, style, type, true, false, false);
        }
        int iHashCode = this.dataCenter.hashCode();
        Integer num2 = this.b;
        String strLJJIII = "";
        if (num2 == null || num2.intValue() != iHashCode) {
            String str3 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dataCenter has change from [");
            sb2.append(this.b);
            sb2.append("] to [");
            sb2.append(iHashCode);
            sb2.append("],tipWidget dispose");
            ALogger.w(str3, StringBuilderCache.release(sb2));
            this.i = "";
            Ig();
            this.b = Integer.valueOf(iHashCode);
            this.h.dispose();
            this.h = new CompositeDisposable();
            C1666406Xr c1666406Xr = this.g;
            if (c1666406Xr != null) {
                InterfaceC1616790s4A<C1665706Xk> interfaceC1616790s4AAl1 = c1666406Xr.al1();
                if (interfaceC1616790s4AAl1 != null && (publishSubjectOnEvent2 = interfaceC1616790s4AAl1.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent2.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 221), 131))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe2, this.h);
                }
                C1666406Xr c1666406Xr2 = this.g;
                if (c1666406Xr2 != null && (interfaceC1616790s4AZk1 = c1666406Xr2.Zk1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AZk1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 222), 131))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.h);
                }
            }
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            num = (Integer) dataCenter2.get("data_first_show_play_from", (String) (-1));
        } else {
            num = null;
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.lambda$put$1("data_first_show_play_from", -1);
        }
        if (num != null && num.intValue() != -1 && num.intValue() == 1 && ((c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null)) == null || (interfaceC1162204ZtLJJIL = c07jvLJIJI.LJJIL()) == null || !interfaceC1162204ZtLJJIL.getValue().booleanValue())) {
            DataCenter dataCenter4 = this.dataCenter;
            if (dataCenter4 != null) {
                c1613106De = (C1613106De) dataCenter4.get("data_vs_highlight_tips_params", (String) null);
            } else {
                c1613106De = null;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            if (num.intValue() == 2) {
                objectRef.element = "from_history";
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11970d);
            } else if (num.intValue() == 1) {
                objectRef.element = "from_highlight";
                if (c1613106De != null) {
                    str2 = c1613106De.LIZ;
                }
                if (TextUtils.isEmpty(str2) || c1613106De == null || (strLJJIII = c1613106De.LIZ) == null) {
                    strLJJIII = "正在播放精彩看点片段";
                }
            }
            InterfaceC1665506Xi interfaceC1665506XiProvideVSPlayerTipService = ((IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class)).provideVSPlayerTipService(this.dataCenter);
            if (interfaceC1665506XiProvideVSPlayerTipService != null) {
                interfaceC1665506XiProvideVSPlayerTipService.hidePlayerTip((String) objectRef.element);
                String str4 = (String) objectRef.element;
                Intrinsics.checkNotNull(strLJJIII);
                interfaceC1665506XiProvideVSPlayerTipService.showPlayerTip(str4, strLJJIII, false);
            }
            if (c1613106De != null && c1613106De.LIZIZ > 0 && c1613106De != null) {
                j = c1613106De.LIZIZ;
            } else {
                j = 8000;
            }
            this.j = Observable.timer(j, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, (VSRoomPlayTipsWidget) objectRef, (Ref.ObjectRef<String>) 32), 131));
        }
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1483580obJ.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new AnonymousClass4(this), 131)), this.k);
    }
}
