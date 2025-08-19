package com.bytedance.android.livesdk.interactivity.quickcomment;

import X.AbstractC1583330rCC;
import X.C04NO;
import X.C0B2F;
import X.C1483580obJ;
import X.C1576630r1O;
import X.C1578210r3w;
import X.C1581840r9n;
import X.C1583360rCF;
import X.C1621630sBy;
import X.C1674706aM;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1575530qzc;
import X.InterfaceC1576870r1m;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1591810rPs;
import X.InterfaceC1616790s4A;
import X.InterfaceC1682006bX;
import X.InterfaceC1682106bY;
import X.InterfaceC1702406ep;
import X.InterfaceC2399091Ip6;
import Y.AActionS592S0100000_32;
import Y.AConsumerS119S0100000_32;
import Y.AUListenerS20S0201000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.IQuickCommentShowWord;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.event.BackRoomViewState;
import com.bytedance.android.livesdk.interactivity.common.business.quickcomment.QuickCommentView;
import com.bytedance.android.livesdk.interactivity.quickcomment.QuickCommentWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class QuickCommentWidget extends MiddlewareRoomRecyclableWidget implements InterfaceC2399091Ip6, InterfaceC1682006bX {
    public static final int h = C1621630sBy.LIZJ(36.0f);
    public static final int i = C1621630sBy.LIZJ(12.0f);
    public QuickCommentView a;
    public Animator b;
    public Animator c;
    public Animator d;
    public final AnimStateMachine e = new AnimStateMachine(this);
    public CompositeDisposable f;
    public boolean g;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4127;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1682006bX
    public final boolean vd() {
        QuickCommentView quickCommentView = this.a;
        if (quickCommentView != null) {
            return quickCommentView.d;
        }
        return false;
    }

    public final InterfaceC1575530qzc Jg() {
        InterfaceC1702406ep<InterfaceC1575530qzc> interfaceC1702406epDr;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(this.dataCenter, getRoomContext());
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epDr = interfaceC1583400rCJLIZ.Dr()) != null) {
            return interfaceC1702406epDr.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC2399091Ip6
    public final void N7() {
        View view = this.contentView;
        if (view != null) {
            Animator animator = this.b;
            if (animator != null) {
                animator.cancel();
            }
            Animator animator2 = this.c;
            if (animator2 != null) {
                animator2.start();
            }
            view.setVisibility(0);
            view.getLayoutParams().height = h;
        }
    }

    public final boolean th() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGw;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(this.dataCenter, getRoomContext());
        if (interfaceC1583400rCJLIZ != null && (interfaceC1162204ZtGw = interfaceC1583400rCJLIZ.Gw()) != null) {
            return interfaceC1162204ZtGw.getValue().booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC2399091Ip6
    public final void e1() {
        InterfaceC1162704Zy<BackRoomViewState> interfaceC1162704ZyWe1;
        BackRoomViewState value;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(this.dataCenter, this.dataContext);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1162704ZyWe1 = interfaceC1583400rCJLIZ.We1()) != null && (value = interfaceC1162704ZyWe1.getValue()) != null) {
            vh(value, 0L);
        }
        View view = this.contentView;
        if (view != null) {
            Animator animator = this.b;
            if (animator != null) {
                animator.end();
            }
            Animator animator2 = this.c;
            if (animator2 != null) {
                animator2.end();
            }
            view.setVisibility(0);
            view.getLayoutParams().height = h;
        }
        Kg();
    }

    @Override // X.InterfaceC2399091Ip6
    public final void h9() {
        InterfaceC1162704Zy<BackRoomViewState> interfaceC1162704ZyWe1;
        BackRoomViewState value;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(this.dataCenter, this.dataContext);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1162704ZyWe1 = interfaceC1583400rCJLIZ.We1()) != null && (value = interfaceC1162704ZyWe1.getValue()) != null) {
            vh(value, 0L);
        }
        View view = this.contentView;
        if (view != null) {
            Animator animator = this.c;
            if (animator != null) {
                animator.end();
            }
            Animator animator2 = this.b;
            if (animator2 != null) {
                animator2.start();
            }
            view.setVisibility(0);
            view.getLayoutParams().height = h;
        }
    }

    @Override // X.InterfaceC2399091Ip6
    public final void od() {
        View view = this.contentView;
        if (view != null) {
            Animator animator = this.b;
            if (animator != null) {
                animator.end();
            }
            Animator animator2 = this.c;
            if (animator2 != null) {
                animator2.end();
            }
            view.setVisibility(8);
            view.getLayoutParams().height = h;
        }
        Kg();
    }

    public final boolean uh() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IRoomAuthStatus roomAuthStatus;
        IRoomContextService roomContextService = getRoomContextService();
        if (roomContextService != null && (roomDataContext = roomContextService.getRoomDataContext(this.dataCenter, 0L)) != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null && (roomAuthStatus = value.getRoomAuthStatus()) != null && !roomAuthStatus.isEnableChat()) {
            return true;
        }
        return false;
    }

    public final void Kg() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<C04NO> interfaceC1702406epLLLFZ;
        InterfaceC1591810rPs roomDataContext2;
        InterfaceC1702406ep<C04NO> interfaceC1702406epLLLFZ2;
        QuickCommentView quickCommentView = this.a;
        if (quickCommentView != null) {
            IRoomContextService roomContextService = getRoomContextService();
            C04NO value = null;
            if (roomContextService != null && (roomDataContext = roomContextService.getRoomDataContext(this.dataCenter, 0L)) != null && (interfaceC1702406epLLLFZ = roomDataContext.LLLFZ()) != null && interfaceC1702406epLLLFZ.getValue() != null) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(quickCommentView, iArr);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("quickComment`s location is :");
                sb.append(iArr[0]);
                sb.append(' ');
                sb.append(iArr[1]);
                ALogger.d("QuickCommentView", StringBuilderCache.release(sb));
                IRoomContextService roomContextService2 = getRoomContextService();
                if (roomContextService2 != null && (roomDataContext2 = roomContextService2.getRoomDataContext(this.dataCenter, 0L)) != null && (interfaceC1702406epLLLFZ2 = roomDataContext2.LLLFZ()) != null) {
                    value = interfaceC1702406epLLLFZ2.getValue();
                }
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.live.vs.listener.IVsVideoListManager");
                value.tk();
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162704Zy<InterfaceC1682106bY> interfaceC1162704ZyUb;
        InterfaceC1682106bY value;
        QuickCommentView quickCommentView;
        Animator animator = this.b;
        if (animator != null) {
            animator.end();
        }
        Animator animator2 = this.c;
        if (animator2 != null) {
            animator2.end();
        }
        Animator animator3 = this.d;
        if (animator3 != null) {
            animator3.end();
        }
        CompositeDisposable compositeDisposable = this.f;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        if (this.g && (quickCommentView = this.a) != null) {
            ViewGroup.LayoutParams layoutParams = quickCommentView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            quickCommentView.setTranslationX(0.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(quickCommentView, layoutParams);
        }
        IRoomContextService roomContextService = getRoomContextService();
        if (roomContextService != null && (roomDataContext = roomContextService.getRoomDataContext(this.dataCenter, 0L)) != null && (interfaceC1162704ZyUb = roomDataContext.ub()) != null && (value = interfaceC1162704ZyUb.getValue()) != null) {
            value.LIZIZ(this);
        }
    }

    /* renamed from: com.bytedance.android.livesdk.interactivity.quickcomment.QuickCommentWidget$onLoad$5, reason: invalid class name */
    public /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1<C0B2F, Unit> {
        public AnonymousClass5(Object obj) {
            super(1, obj, QuickCommentWidget.class, "onBackRoomViewChangeEvent", "onBackRoomViewChangeEvent(Lcom/bytedance/android/livesdk/interactivity/api/quickcomment/event/BackRoomViewChangeEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0B2F c0b2f) {
            invoke2(c0b2f);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C0B2F c0b2f) {
            ((QuickCommentWidget) this.receiver).onBackRoomViewChangeEvent(c0b2f);
        }
    }

    public final Boolean Ig(Disposable disposable) {
        CompositeDisposable compositeDisposable = this.f;
        if (compositeDisposable != null) {
            return Boolean.valueOf(compositeDisposable.add(disposable));
        }
        return null;
    }

    public final void onBackRoomViewChangeEvent(C0B2F c0b2f) {
        if (c0b2f == null) {
            return;
        }
        vh(c0b2f.LIZ, c0b2f.LIZIZ);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (QuickCommentView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._4p9_res_0x7f0ac735);
    }

    public final void Lg(List<? extends IQuickCommentShowWord> list) {
        QuickCommentView quickCommentView;
        C1581840r9n c1581840r9n;
        AbstractC1583330rCC abstractC1583330rCC;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLLLII;
        C1578210r3w.LIZ("handleQuickCommentChanged");
        QuickCommentView quickCommentView2 = this.a;
        if (quickCommentView2 != null) {
            quickCommentView2.setQuickComment(list);
        }
        AnimStateMachine animStateMachine = this.e;
        IRoomContextService roomContextService = getRoomContextService();
        if ((roomContextService == null || (roomDataContext = roomContextService.getRoomDataContext(this.dataCenter, 0L)) == null || (interfaceC1162204ZtLLLII = roomDataContext.LLLII()) == null || !interfaceC1162204ZtLLLII.getValue().booleanValue()) && (quickCommentView = this.a) != null && (c1581840r9n = quickCommentView.b) != null && c1581840r9n.getItemCount() > 0) {
            abstractC1583330rCC = new AbstractC1583330rCC() { // from class: X.0rCE
            };
        } else {
            abstractC1583330rCC = new AbstractC1583330rCC() { // from class: X.0rCD
            };
        }
        animStateMachine.LIZ(abstractC1583330rCC);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162704Zy<InterfaceC1682106bY> interfaceC1162704ZyUb;
        InterfaceC1682106bY value;
        PropertyOwner propertyOwnerCd1;
        InterfaceC1616790s4A<C0B2F> interfaceC1616790s4AXN;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        CompositeDisposable compositeDisposable;
        InterfaceC1591810rPs roomDataContext2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLLLII;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe2;
        this.f = new CompositeDisposable();
        Disposable disposableSubscribe3 = RxBus.LIZJ().LIZIZ(C1483580obJ.class).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 900), 401));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        Ig(disposableSubscribe3);
        IRoomContextService roomContextService = getRoomContextService();
        if (roomContextService != null && (roomDataContext2 = roomContextService.getRoomDataContext(this.dataCenter, 0L)) != null && (interfaceC1162204ZtLLLII = roomDataContext2.LLLII()) != null && (observableOnValueChanged = interfaceC1162204ZtLLLII.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 901), 401))) != null) {
            Ig(disposableSubscribe2);
        }
        QuickCommentView quickCommentView = this.a;
        if (quickCommentView != null) {
            quickCommentView.setListener(new InterfaceC1576870r1m() { // from class: X.0r13
                @Override // X.InterfaceC1576870r1m
                public final void LIZ(QuickCommentView quickCommentView2) {
                }

                @Override // X.InterfaceC1576870r1m
                public final void LIZIZ(IQuickCommentShowWord content) {
                    Intrinsics.checkNotNullParameter(content, "content");
                    QuickCommentWidget quickCommentWidget = this.LIZ;
                    quickCommentWidget.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleSendQuickComment isDisableChat:");
                    sb.append(quickCommentWidget.uh());
                    sb.append(" isBannedTalk");
                    sb.append(quickCommentWidget.th());
                    sb.append(" isUnLogin");
                    sb.append(!((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isLogin());
                    C1578210r3w.LIZ(StringBuilderCache.release(sb));
                    if (!quickCommentWidget.uh() && !quickCommentWidget.th() && C07NN.LIZLLL(quickCommentWidget.dataCenter).hg(PaidInteractEntry.CONTROL_ENTRY_COMMENT)) {
                        if (!((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isLogin()) {
                            Bundle bundle = new Bundle();
                            IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
                            Context context = quickCommentWidget.getContext();
                            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
                            builder.setBundle(bundle);
                            builder.setEnterFrom("");
                            builder.setMsg(C1621630sBy.LJJIII(R.string.__res_0x7f11946d));
                            builder.setSource("comment_live");
                            builder.setFromType(-1);
                            Observable<IBaseUser> observableLogin = iMiddlewareUserCenterUser.login(context, builder.build());
                            Intrinsics.checkNotNullExpressionValue(observableLogin, "login(...)");
                            Disposable disposableSubscribe4 = observableLogin.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(quickCommentWidget, 897), 401), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(171), 401));
                            Intrinsics.checkNotNullExpressionValue(disposableSubscribe4, "subscribe(...)");
                            quickCommentWidget.Ig(disposableSubscribe4);
                            return;
                        }
                        InterfaceC1575530qzc interfaceC1575530qzcJg = quickCommentWidget.Jg();
                        if (interfaceC1575530qzcJg == null) {
                            return;
                        }
                        interfaceC1575530qzcJg.E00(content);
                    }
                }
            });
        }
        Disposable disposableLIZ = Disposables.LIZ(new AActionS592S0100000_32(this, 38));
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
        Ig(disposableLIZ);
        this.e.LIZ(new C1583360rCF());
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(this.dataCenter, this.dataContext);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1616790s4AXN = interfaceC1583400rCJLIZ.xN()) != null && (publishSubjectOnEvent = interfaceC1616790s4AXN.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS119S0100000_32((Function1) new AnonymousClass5(this), 401))) != null && (compositeDisposable = this.f) != null) {
            compositeDisposable.add(disposableSubscribe);
        }
        InterfaceC1575530qzc interfaceC1575530qzcJg = Jg();
        if (interfaceC1575530qzcJg != null && (propertyOwnerCd1 = interfaceC1575530qzcJg.cd1()) != null) {
            Disposable disposableSubscribe4 = propertyOwnerCd1.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 902), 401));
            if (disposableSubscribe4 != null) {
                Ig(disposableSubscribe4);
            }
            Lg((List) propertyOwnerCd1.c);
        }
        View contentView = this.contentView;
        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
        long j = C1576630r1O.LIZIZ;
        int i2 = h;
        ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS20S0201000_1(i2, valueAnimatorOfFloat, contentView, 1));
        AnimatorUtilsKt.doOnEnd(valueAnimatorOfFloat, new ALambdaS916S0100000_32(this, 898));
        this.b = valueAnimatorOfFloat;
        View contentView2 = this.contentView;
        Intrinsics.checkNotNullExpressionValue(contentView2, "contentView");
        ValueAnimator valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setDuration(j);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS20S0201000_1(i2, valueAnimatorOfFloat2, contentView2, 0));
        AnimatorUtilsKt.doOnEnd(valueAnimatorOfFloat2, new ALambdaS916S0100000_32(this, 899));
        this.c = valueAnimatorOfFloat2;
        IRoomContextService roomContextService2 = getRoomContextService();
        if (roomContextService2 != null && (roomDataContext = roomContextService2.getRoomDataContext(this.dataCenter, 0L)) != null && (interfaceC1162704ZyUb = roomDataContext.ub()) != null && (value = interfaceC1162704ZyUb.getValue()) != null) {
            value.LJI(this);
        }
    }

    public final void vh(final BackRoomViewState backRoomViewState, long j) {
        float f;
        final int width;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup == null) {
            return;
        }
        BackRoomViewState.ChangeType changeType = backRoomViewState.LIZ;
        BackRoomViewState.ChangeType changeType2 = BackRoomViewState.ChangeType.GONE;
        if (changeType == changeType2) {
            f = 0.0f;
        } else {
            f = (backRoomViewState.LIZIZ + 6.0f) - i;
        }
        if (changeType == changeType2) {
            width = viewGroup.getWidth();
        } else {
            width = viewGroup.getWidth() - ((int) ((backRoomViewState.LIZIZ + 6.0f) - i));
        }
        final QuickCommentView quickCommentView = this.a;
        if (quickCommentView != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(quickCommentView, "translationX", f);
            objectAnimatorOfFloat.setDuration(j);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0Bqr
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ViewGroup.LayoutParams layoutParams = quickCommentView.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    layoutParams.width = width;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(quickCommentView, layoutParams);
                    QuickCommentWidget quickCommentWidget = this;
                    if (backRoomViewState.LIZ == BackRoomViewState.ChangeType.GONE) {
                        z = true;
                    } else {
                        z = false;
                    }
                    quickCommentWidget.g = z;
                }
            });
            objectAnimatorOfFloat.start();
            this.d = objectAnimatorOfFloat;
        }
    }
}
