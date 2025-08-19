package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.common;

import X.AbstractC1443570nYm;
import X.AbstractC1456330ntM;
import X.C08US;
import X.C1456250ntE;
import X.C1456350ntO;
import X.C1457080nuZ;
import X.C1458660nx7;
import X.C1458690nxA;
import X.C1458720nxD;
import X.C1627510sLS;
import X.C183P;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1458260nwT;
import X.InterfaceC1458670nx8;
import Y.ACListenerS59S0100000_22;
import Y.ACListenerS67S0100000_30;
import Y.AConsumerS117S0100000_30;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.MenuType;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.view.FullPanelView;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.touch.FullPanelTouchListener;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class FullExpandedView implements InterfaceC1458670nx8 {
    public int A;
    public int B;
    public int C;
    public FullPanelTouchListener D;
    public boolean E;
    public final Context a;
    public final ViewGravity b;
    public final int c;
    public final C1458660nx7 d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5580m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final C1457080nuZ f5581t;
    public AbstractC1456330ntM u;
    public Disposable v;
    public final Lazy w;
    public final CompositeDisposable x;
    public final CompositeDisposable y;
    public final CompositeDisposable z;

    public final View LIZ() {
        View view = (View) this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(view, "<get-backgroundView>(...)");
        return view;
    }

    public final View LIZIZ() {
        View view = (View) this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(view, "<get-contentView>(...)");
        return view;
    }

    public final View LIZLLL() {
        return (View) this.e.getValue();
    }

    public final TextView LJFF() {
        return (TextView) this.f5580m.getValue();
    }

    public final ImageView LJI() {
        return (ImageView) this.q.getValue();
    }

    public final ImageView LJII() {
        return (ImageView) this.p.getValue();
    }

    public final FrameLayout LJIIIIZZ() {
        return (FrameLayout) this.s.getValue();
    }

    public final boolean LJIIIZ() {
        if (LJIIIIZZ().getChildCount() != 0) {
            return true;
        }
        return false;
    }

    public final void LJIIJ() {
        LJIJI(ViewSize.LJ);
        this.d.g.setVisibility(8);
    }

    public final View LJIIZILJ() {
        View view = (View) this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(view, "<get-tempBackgroundView>(...)");
        return view;
    }

    public final FullPanelView LJ() {
        if (LIZLLL() instanceof FullPanelView) {
            View viewLIZLLL = LIZLLL();
            Intrinsics.checkNotNull(viewLIZLLL, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.view.FullPanelView");
            return (FullPanelView) viewLIZLLL;
        }
        return null;
    }

    public final float LIZJ() {
        int iLIZ;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyCl1;
        Integer value;
        C1457080nuZ c1457080nuZ = this.f5581t;
        if (c1457080nuZ != null && (interfaceC1162704ZyCl1 = c1457080nuZ.cl1()) != null && (value = interfaceC1162704ZyCl1.getValue()) != null) {
            iLIZ = value.intValue();
        } else {
            iLIZ = FloatWindowSetting.LIZLLL().LIZ();
        }
        return iLIZ;
    }

    public final void LJIILIIL() {
        this.C = 0;
        Disposable disposable = this.v;
        if (disposable != null) {
            disposable.dispose();
        }
        ((ImageView) this.j.getValue()).setImageResource(R.drawable.__res_0x7f08699a);
        ((View) this.l.getValue()).setVisibility(8);
        LJFF().setVisibility(0);
        LJI().setVisibility(8);
        LJII().setVisibility(8);
    }

    public final void LJIIL() {
        ViewSize viewSize = ViewSize.LJ;
        LJIJI(C1458690nxA.LIZ());
        this.d.g.setVisibility(0);
        if (FloatWindowSetting.LJI()) {
            LJIIJJI(LIZJ());
        } else {
            LIZIZ().setAlpha(1.0f);
            LIZ().setAlpha(1.0f);
        }
        ((View) this.h.getValue()).setVisibility(0);
        ((ImageView) this.g.getValue()).setVisibility(0);
        View view = (View) this.i.getValue();
        if (view != null) {
            view.setVisibility(0);
        }
        ((ImageView) this.f.getValue()).setVisibility(8);
    }

    public final void LJIILL() {
        InterfaceC1162704Zy interfaceC1162704Zy;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162704Zy interfaceC1162704Zy2;
        Observable observableOnValueChanged2;
        Disposable disposableSubscribe2;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C1456250ntE c1456250ntE;
        int i;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        C1456250ntE c1456250ntE2;
        int i2;
        this.z.clear();
        C1457080nuZ c1457080nuZ = this.f5581t;
        if (c1457080nuZ != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c1457080nuZ.p.LIZ(c1457080nuZ, C1457080nuZ.E[14])) != null && (c1456250ntE2 = (C1456250ntE) interfaceC1162304Zu2.getValue()) != null) {
            if (c1456250ntE2.LIZIZ != 0 && (i2 = c1456250ntE2.LIZ) >= 2 && this.C == this.c) {
                if (this.B != i2 || LJII().getVisibility() == 8) {
                    C1456350ntO.LJIILL(c1456250ntE2.LIZ);
                }
                LJII().setImageResource(c1456250ntE2.LIZIZ);
                LJII().setVisibility(0);
            } else {
                LJII().setVisibility(8);
            }
            this.B = c1456250ntE2.LIZ;
        }
        C1457080nuZ c1457080nuZ2 = this.f5581t;
        if (c1457080nuZ2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1457080nuZ2.q.LIZ(c1457080nuZ2, C1457080nuZ.E[15])) != null && (c1456250ntE = (C1456250ntE) interfaceC1162304Zu.getValue()) != null) {
            if (c1456250ntE.LIZIZ != 0 && (i = c1456250ntE.LIZ) >= 3 && this.C == this.c) {
                if (this.A != i || LJI().getVisibility() == 8) {
                    C1456350ntO.LJIILJJIL(c1456250ntE.LIZ);
                }
                LJI().setImageResource(c1456250ntE.LIZIZ);
                LJI().setVisibility(0);
            } else {
                LJI().setVisibility(8);
            }
            this.A = c1456250ntE.LIZ;
        }
        C1457080nuZ c1457080nuZ3 = this.f5581t;
        if (c1457080nuZ3 != null && (interfaceC1162704Zy2 = (InterfaceC1162704Zy) c1457080nuZ3.p.LIZ(c1457080nuZ3, C1457080nuZ.E[14])) != null && (observableOnValueChanged2 = interfaceC1162704Zy2.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 69), 44))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.z);
        }
        C1457080nuZ c1457080nuZ4 = this.f5581t;
        if (c1457080nuZ4 != null && (interfaceC1162704Zy = (InterfaceC1162704Zy) c1457080nuZ4.q.LIZ(c1457080nuZ4, C1457080nuZ.E[15])) != null && (observableOnValueChanged = interfaceC1162704Zy.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 70), 44))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.z);
        }
    }

    public final void LJIJ(C1458720nxD position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.d.LJ(position);
    }

    public final void LJIIJJI(float f) {
        float f2 = 1 - (f / 100);
        ((View) this.g.getValue()).setAlpha(f2);
        if (FloatWindowSetting.LJI()) {
            ((View) this.i.getValue()).setAlpha(f2);
        }
    }

    public final void LJIILJJIL(BroadcastPauseEvent broadcastPauseEvent) {
        int i = broadcastPauseEvent.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.C = this.c;
                    Disposable disposable = this.v;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.v = Observable.interval(1L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 71), 44));
                    LJIILL();
                    ((ImageView) this.j.getValue()).setImageResource(R.drawable.__res_0x7f086999);
                    ((View) this.l.getValue()).setVisibility(0);
                    LJFF().setVisibility(8);
                    return;
                }
                return;
            }
            if (LJFF().getVisibility() != 0) {
                LJIILIIL();
            }
            if (!FloatWindowSetting.LJFF() && !FloatWindowSetting.LJI()) {
                TextView textViewLJFF = LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("直播暂停，");
                sb.append(broadcastPauseEvent.LIZIZ);
                sb.append("后将断播");
                textViewLJFF.setText(StringBuilderCache.release(sb));
                return;
            }
            TextView textViewLJFF2 = LJFF();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(broadcastPauseEvent.LIZIZ);
            sb2.append("后将断播");
            textViewLJFF2.setText(StringBuilderCache.release(sb2));
            return;
        }
        LJIILIIL();
    }

    public final void LJIILLIIL(AbstractC1456330ntM message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!this.E) {
            if (message.LJFF().getLevel() == 1) {
                this.u = message;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showSpecialMessage isVisible:");
            sb.append(this.E);
            sb.append(", ");
            sb.append(message.LJFF().getLevel());
            FloatWindowDebugLog.LIZIZ("FullExpandedView", StringBuilderCache.release(sb));
            return;
        }
        if (this.d.LJI() != MenuType.MESSAGE && message.LJFF().getLevel() != 1) {
            this.u = message;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showSpecialMessage cur type:");
            sb2.append(this.d.LJI());
            sb2.append(", message level: ");
            sb2.append(message.LJFF().getLevel());
            FloatWindowDebugLog.LIZIZ("FullExpandedView", StringBuilderCache.release(sb2));
            return;
        }
        if (Intrinsics.areEqual(message, this.u) && LJIIIZ()) {
            FloatWindowDebugLog.LIZIZ("FullExpandedView", "showSpecialMessage same message ");
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" showSpecialMessage ");
        sb3.append(message.LJFF());
        FloatWindowDebugLog.LIZIZ("FullExpandedView", StringBuilderCache.release(sb3));
        FrameLayout frameLayoutLJIIIIZZ = LJIIIIZZ();
        if (frameLayoutLJIIIIZZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayoutLJIIIIZZ);
        }
        this.u = message;
        final BaseMessageView baseMessageViewLIZ = C08US.LIZ(this.a, message, 3);
        if (baseMessageViewLIZ != null) {
            baseMessageViewLIZ.setVisibility(8);
            FrameLayout frameLayoutLJIIIIZZ2 = LJIIIIZZ();
            if (frameLayoutLJIIIIZZ2 != null) {
                frameLayoutLJIIIIZZ2.setVisibility(0);
            }
            LJIIIIZZ().addView(baseMessageViewLIZ);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(baseMessageViewLIZ, "translationY", -100.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(800L);
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.08fo
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    baseMessageViewLIZ.setVisibility(0);
                }
            });
            objectAnimatorOfFloat.start();
        }
    }

    public final void LJIJI(ViewSize size) {
        String value;
        InterfaceC1162704Zy<BroadcastPauseEvent> interfaceC1162704ZyGl1;
        Observable<AbstractC1443570nYm<BroadcastPauseEvent>> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<String> interfaceC1162204ZtAl1;
        Observable<String> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt<String> interfaceC1162204ZtDl1;
        Observable<String> observableOnValueChanged3;
        Disposable disposableSubscribe3;
        InterfaceC1162204Zt<String> interfaceC1162204ZtAl12;
        String value2;
        InterfaceC1162204Zt<String> interfaceC1162204ZtDl12;
        InterfaceC1162704Zy<BroadcastPauseEvent> interfaceC1162704ZyGl12;
        BroadcastPauseEvent value3;
        Intrinsics.checkNotNullParameter(size, "size");
        this.d.LJFF(size);
        if (Intrinsics.areEqual(size, ViewSize.LJ) && this.E) {
            this.E = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(" onHide");
            FloatWindowDebugLog.LIZIZ("FullExpandedView", StringBuilderCache.release(sb));
            Iterator it = ((ArrayList) this.d.g.h).iterator();
            while (it.hasNext()) {
                ((InterfaceC1458260nwT) it.next()).onHide();
            }
            Disposable disposable = this.v;
            if (disposable != null) {
                disposable.dispose();
            }
            this.x.clear();
            this.z.clear();
        }
        ViewSize viewSize = ViewSize.LJ;
        if (Intrinsics.areEqual(size, C1458690nxA.LIZ()) && !this.E) {
            this.E = true;
            ((TextView) this.l.getValue()).setTypeface(Typeface.DEFAULT_BOLD);
            LJFF().setTypeface(Typeface.DEFAULT_BOLD);
            ((TextView) this.o.getValue()).setTypeface(Typeface.DEFAULT_BOLD);
            ((TextView) this.n.getValue()).setTypeface(Typeface.DEFAULT_BOLD);
            FloatWindowSetting.LJIIIIZZ((TextView) this.l.getValue());
            FloatWindowSetting.LJIIIIZZ(LJFF());
            FloatWindowSetting.LJIIIIZZ((TextView) this.o.getValue());
            FloatWindowSetting.LJIIIIZZ((TextView) this.n.getValue());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.b);
            sb2.append(" onShow");
            FloatWindowDebugLog.LIZIZ("FullExpandedView", StringBuilderCache.release(sb2));
            this.d.g.onShow();
            this.x.clear();
            C1457080nuZ c1457080nuZ = this.f5581t;
            if (c1457080nuZ != null && (interfaceC1162704ZyGl12 = c1457080nuZ.gl1()) != null && (value3 = interfaceC1162704ZyGl12.getValue()) != null) {
                LJIILJJIL(value3);
            }
            C1457080nuZ c1457080nuZ2 = this.f5581t;
            String str = "0";
            if (c1457080nuZ2 == null || (interfaceC1162204ZtDl12 = c1457080nuZ2.dl1()) == null || (value = interfaceC1162204ZtDl12.getValue()) == null) {
                value = "0";
            }
            TextView textView = (TextView) this.o.getValue();
            if (textView != null) {
                textView.setText(value);
            }
            C1457080nuZ c1457080nuZ3 = this.f5581t;
            if (c1457080nuZ3 != null && (interfaceC1162204ZtAl12 = c1457080nuZ3.al1()) != null && (value2 = interfaceC1162204ZtAl12.getValue()) != null) {
                str = value2;
            }
            TextView textView2 = (TextView) this.n.getValue();
            if (textView2 != null) {
                textView2.setText(str);
            }
            C1457080nuZ c1457080nuZ4 = this.f5581t;
            if (c1457080nuZ4 != null && (interfaceC1162204ZtDl1 = c1457080nuZ4.dl1()) != null && (observableOnValueChanged3 = interfaceC1162204ZtDl1.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged3.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 66), 44))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe3, this.x);
            }
            C1457080nuZ c1457080nuZ5 = this.f5581t;
            if (c1457080nuZ5 != null && (interfaceC1162204ZtAl1 = c1457080nuZ5.al1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtAl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 67), 44))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.x);
            }
            C1457080nuZ c1457080nuZ6 = this.f5581t;
            if (c1457080nuZ6 != null && (interfaceC1162704ZyGl1 = c1457080nuZ6.gl1()) != null && (observableOnValueChanged = interfaceC1162704ZyGl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 68), 44))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.x);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.k.getValue(), new ACListenerS67S0100000_30(this, 2));
            if (!FloatWindowSetting.LJI()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.r.getValue(), new ACListenerS59S0100000_22(this, 3));
            } else {
                LJIIJJI(LIZJ());
            }
            LJIILL();
            AbstractC1456330ntM abstractC1456330ntM = this.u;
            if (abstractC1456330ntM != null) {
                LJIILLIIL(abstractC1456330ntM);
            }
        }
    }

    public FullExpandedView(FragmentActivity context, ViewGravity gravity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        this.a = context;
        this.b = gravity;
        this.c = 1;
        this.d = new C1458660nx7(context, gravity);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 49));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 58));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 45));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 47));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 46));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 53));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 52));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 51));
        this.f5580m = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 54));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 44));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 48));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 56));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 55));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 50));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 57));
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C1457080nuZ.class);
        Intrinsics.checkNotNull(c1627510sLSLJFF, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.FloatWindowDataContext");
        this.f5581t = (C1457080nuZ) c1627510sLSLJFF;
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(3));
        this.x = new CompositeDisposable();
        this.y = new CompositeDisposable();
        this.z = new CompositeDisposable();
        this.C = 0;
    }
}
