package com.bytedance.android.livesdk.interactivity.like.view;

import X.C04YG;
import X.C0XNL;
import X.C0ZOT;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C1634230sWI;
import X.C1709406fx;
import X.C1709506fy;
import X.C1709906g2;
import X.C2359291HGy;
import X.C274780Aj3;
import X.CountDownTimerC1611470rva;
import X.CountDownTimerC1611480rvb;
import X.InterfaceC1162204Zt;
import X.InterfaceC1609530rsS;
import X.InterfaceC1611490rvc;
import X.InterfaceC1611510rve;
import X.InterfaceC918970Zue;
import Y.AActionS592S0100000_32;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import android.content.Context;
import android.os.CountDownTimer;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.commonui.LIVE_LANDSCAPE_OPT_CONFIG_V2;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LiveOnMeasureOptConfig;
import com.bytedance.android.livesdk.interactivity.api.like.utils.UserInfoDiggBridge;
import com.bytedance.android.livesdk.interactivity.like.view.DiggCountFlipperLayout;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS132S0101000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DiggCountFlipperLayout extends FrameLayout {
    public final ArrayList<View> A;
    public final ArrayList<ArrayList<View>> B;
    public Function1<? super String, Unit> C;
    public final View a;
    public final View b;
    public final View c;
    public final String d;
    public final View e;
    public final InterfaceC1611490rvc f;
    public boolean g;
    public int h;
    public CompositeDisposable i;
    public CountDownTimerC1611470rva j;
    public int k;
    public final HashMap<View, Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public TranslateAnimation f6629m;
    public TranslateAnimation n;
    public String o;
    public final LiveOnMeasureOptConfig p;
    public boolean q;
    public CountDownTimerC1611480rvb r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f6630t;
    public final TextView u;
    public final TextView v;
    public TextView w;
    public InterfaceC1609530rsS x;
    public final ArrayList<View> y;
    public final ArrayList<View> z;

    public final int getFlipCount() {
        return this.h;
    }

    public final void LIZLLL() {
        if (this.k == 1) {
            C0ZOT.LIZIZ("onAppointmentExpireWithCertDigg, is digging");
        } else {
            C0ZOT.LIZIZ("onAppointmentExpireWithCertDigg, change to cert");
            LJIIJ(true, false, true);
        }
    }

    public final void LJ() {
        if (this.k == 1) {
            C0ZOT.LIZIZ("onAppointmentExpireWithCertDigg, is digging");
        } else {
            C0ZOT.LIZIZ("onAppointmentExpireWithCertDigg, change to digg");
            LJIIIZ(true, true, true);
        }
    }

    public final void LJIIJJI() {
        if (this.s != 1) {
            return;
        }
        C0ZOT.LIZIZ("startAppointmentTimerIfPending, start pending timer");
        CountDownTimerC1611480rvb countDownTimerC1611480rvb = this.r;
        if (countDownTimerC1611480rvb != null) {
            CallbackContextCarrier.captureAndSet(countDownTimerC1611480rvb);
            countDownTimerC1611480rvb.start();
        }
        this.s = 2;
        InterfaceC1611490rvc interfaceC1611490rvc = this.f;
        if (interfaceC1611490rvc != null) {
            interfaceC1611490rvc.LJI();
        }
    }

    public final void LJII() {
        int i = this.k;
        if (i == 0 || 2 == i) {
            if (Intrinsics.areEqual(this.d, "flip_appointment_cert_digg")) {
                int i2 = this.k;
                if (i2 == 2) {
                    LJIIIZ(true, false, true);
                } else if (i2 == 0) {
                    LJIIIZ(true, true, false);
                }
            } else {
                LJIIIZ(true, true, true);
            }
            this.k = 1;
        }
        CountDownTimerC1611470rva countDownTimerC1611470rva = this.j;
        if (countDownTimerC1611470rva != null) {
            countDownTimerC1611470rva.cancel();
            CallbackContextCarrier.captureAndSet(countDownTimerC1611470rva);
            countDownTimerC1611470rva.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        HashMap<View, Boolean> map;
        super.onDetachedFromWindow();
        if (LIVE_LANDSCAPE_OPT_CONFIG_V2.INSTANCE.getValue().LIZ()) {
            Iterator<View> it = this.y.iterator();
            while (it.hasNext()) {
                View next = it.next();
                HashMap<View, Boolean> map2 = this.l;
                if (map2 == null || map2.get(next) == null || ((map = this.l) != null && Intrinsics.areEqual(map.get(next), Boolean.FALSE))) {
                    LJI(1, next);
                }
            }
        }
        CompositeDisposable compositeDisposable = this.i;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        CountDownTimerC1611470rva countDownTimerC1611470rva = this.j;
        if (countDownTimerC1611470rva != null) {
            countDownTimerC1611470rva.cancel();
        }
        this.j = null;
        CountDownTimerC1611480rvb countDownTimerC1611480rvb = this.r;
        if (countDownTimerC1611480rvb != null) {
            countDownTimerC1611480rvb.cancel();
        }
        this.r = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0rva] */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk1;
        Observable<Long> observableOnValueChanged;
        Disposable disposableSubscribe;
        TextView textViewLIZIZ;
        boolean zLIZLLL;
        long jLJFF;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk12;
        Observable<Long> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk13;
        Observable<Long> observableOnValueChanged3;
        Disposable disposableSubscribe3;
        ViewGroup viewGroup;
        TextView textViewLIZIZ2;
        boolean zLIZLLL2;
        long jLJFF2;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk14;
        Observable<Long> observableOnValueChanged4;
        Disposable disposableSubscribe4;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        ViewGroup viewGroup4;
        super.onAttachedToWindow();
        this.j = new CountDownTimer() { // from class: X.0rva
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ();
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
            }

            public final void LIZ() {
                if (Intrinsics.areEqual(this.LIZ.d, "flip_appointment_cert_digg")) {
                    DiggCountFlipperLayout diggCountFlipperLayout = this.LIZ;
                    int i = diggCountFlipperLayout.s;
                    if (i == 2) {
                        C0ZOT.LIZIZ("digg time out, showAppointmentOrCert, appointmentCountdownTimerState == TIMER_STATE_RUNNING");
                        diggCountFlipperLayout.LJIIIIZZ(true, true, false);
                        return;
                    } else if (i == 1) {
                        C0ZOT.LIZIZ("digg time out, showAppointmentOrCert, appointmentCountdownTimerState == TIMER_STATE_PENDING");
                        diggCountFlipperLayout.LJIIJJI();
                        diggCountFlipperLayout.LJIIIIZZ(true, true, false);
                        return;
                    } else {
                        C0ZOT.LIZIZ("digg time out, showAppointmentOrCert, show cert");
                        diggCountFlipperLayout.LJIIJ(true, true, false);
                        return;
                    }
                }
                if (Intrinsics.areEqual(this.LIZ.d, "flip_appointment_digg")) {
                    DiggCountFlipperLayout diggCountFlipperLayout2 = this.LIZ;
                    int i2 = diggCountFlipperLayout2.s;
                    if (i2 == 2) {
                        C0ZOT.LIZIZ("digg time out, showAppointmentOrDigg, appointmentCountdownTimerState == TIMER_STATE_RUNNING");
                        diggCountFlipperLayout2.LJIIIIZZ(true, true, true);
                        return;
                    } else {
                        if (i2 == 1) {
                            C0ZOT.LIZIZ("digg time out, showAppointmentOrDigg, appointmentCountdownTimerState == TIMER_STATE_PENDING");
                            diggCountFlipperLayout2.LJIIJJI();
                            diggCountFlipperLayout2.LJIIIIZZ(true, true, true);
                            return;
                        }
                        C0ZOT.LIZIZ("digg time out, showAppointmentOrDigg, do nothing");
                        return;
                    }
                }
                this.LIZ.LJIIJ(true, true, true);
            }

            {
                super(2000L, 2000L);
            }
        };
        this.i = new CompositeDisposable();
        TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 2, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        this.f6629m = translateAnimation;
        TranslateAnimation translateAnimation2 = new TranslateAnimation(0, 0.0f, 0, 0.0f, 1, 0.0f, 2, -1.0f);
        translateAnimation2.setDuration(300L);
        translateAnimation2.setFillAfter(true);
        this.n = translateAnimation2;
        Iterator<View> it = this.y.iterator();
        while (it.hasNext()) {
            View next = it.next();
            ViewParent parent = next.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup4 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup4, next);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 16;
            addView(next, layoutParams);
            if (Intrinsics.areEqual(this.d, "flip_extra")) {
                next.setVisibility(8);
            }
        }
        Iterator<View> it2 = this.A.iterator();
        while (it2.hasNext()) {
            View next2 = it2.next();
            ViewParent parent2 = next2.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup3 = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, next2);
            }
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 16;
            addView(next2, layoutParams2);
        }
        String str = this.d;
        switch (str.hashCode()) {
            case -2118222249:
                if (str.equals("flip_appointment_digg")) {
                    C0ZOT.LIZIZ("flip type is FLIP_APPOINTMENT_DIGG");
                    InterfaceC1611490rvc interfaceC1611490rvc = this.f;
                    if (interfaceC1611490rvc != null) {
                        textViewLIZIZ2 = interfaceC1611490rvc.LIZIZ();
                    } else {
                        textViewLIZIZ2 = null;
                    }
                    this.w = textViewLIZIZ2;
                    if (textViewLIZIZ2 != null) {
                        ViewParent parent3 = textViewLIZIZ2.getParent();
                        if ((parent3 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent3) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, textViewLIZIZ2);
                        }
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams3.gravity = 16;
                        addView(textViewLIZIZ2, layoutParams3);
                        textViewLIZIZ2.setVisibility(8);
                    }
                    InterfaceC1611490rvc interfaceC1611490rvc2 = this.f;
                    if (interfaceC1611490rvc2 != null) {
                        zLIZLLL2 = interfaceC1611490rvc2.LIZLLL();
                    } else {
                        zLIZLLL2 = false;
                    }
                    InterfaceC1611490rvc interfaceC1611490rvc3 = this.f;
                    if (interfaceC1611490rvc3 != null) {
                        jLJFF2 = interfaceC1611490rvc3.LJFF();
                    } else {
                        jLJFF2 = 0;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("configAppointmentCertDiggFlip, flipWhenInit = ");
                    sb.append(zLIZLLL2);
                    sb.append(", flipTime = ");
                    sb.append(jLJFF2);
                    C0ZOT.LIZIZ(StringBuilderCache.release(sb));
                    if (zLIZLLL2 && jLJFF2 > 0) {
                        Iterator<View> it3 = this.y.iterator();
                        while (it3.hasNext()) {
                            it3.next().setVisibility(8);
                        }
                        Iterator<View> it4 = this.z.iterator();
                        while (it4.hasNext()) {
                            it4.next().setVisibility(8);
                        }
                        LIZJ(jLJFF2 * 1000, true, new ALambdaS863S0100000_32(this, 281));
                        C1709906g2.k.getClass();
                        C1709906g2 c1709906g2LIZ = C1709406fx.LIZ();
                        if (c1709906g2LIZ != null && (interfaceC1162204ZtZk14 = c1709906g2LIZ.Zk1()) != null && (observableOnValueChanged4 = interfaceC1162204ZtZk14.onValueChanged()) != null && (disposableSubscribe4 = observableOnValueChanged4.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 791), 356))) != null) {
                            LIZ(disposableSubscribe4);
                        }
                        LJIIIIZZ(false, true, true);
                        break;
                    } else {
                        C0ZOT.LIZIZ("configAppointmentCertDiggFlip, load no appointment");
                        Iterator<View> it5 = this.y.iterator();
                        while (it5.hasNext()) {
                            it5.next().setVisibility(8);
                        }
                        LJIIIZ(false, true, true);
                        break;
                    }
                }
                break;
            case -1446375826:
                if (str.equals("flip_appointment_cert_digg")) {
                    C0ZOT.LIZIZ("flip type is FLIP_APPOINTMENT_CERT_DIGG");
                    InterfaceC1611490rvc interfaceC1611490rvc4 = this.f;
                    if (interfaceC1611490rvc4 != null) {
                        textViewLIZIZ = interfaceC1611490rvc4.LIZIZ();
                    } else {
                        textViewLIZIZ = null;
                    }
                    this.w = textViewLIZIZ;
                    if (textViewLIZIZ != null) {
                        ViewParent parent4 = textViewLIZIZ.getParent();
                        if ((parent4 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent4) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, textViewLIZIZ);
                        }
                        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams4.gravity = 16;
                        addView(textViewLIZIZ, layoutParams4);
                        textViewLIZIZ.setVisibility(8);
                    }
                    InterfaceC1611490rvc interfaceC1611490rvc5 = this.f;
                    if (interfaceC1611490rvc5 != null) {
                        zLIZLLL = interfaceC1611490rvc5.LIZLLL();
                    } else {
                        zLIZLLL = false;
                    }
                    InterfaceC1611490rvc interfaceC1611490rvc6 = this.f;
                    if (interfaceC1611490rvc6 != null) {
                        jLJFF = interfaceC1611490rvc6.LJFF();
                    } else {
                        jLJFF = 0;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("configAppointmentCertDiggFlip, flipWhenInit = ");
                    sb2.append(zLIZLLL);
                    sb2.append(", flipTime = ");
                    sb2.append(jLJFF);
                    C0ZOT.LIZIZ(StringBuilderCache.release(sb2));
                    if (zLIZLLL && jLJFF > 0) {
                        Iterator<View> it6 = this.y.iterator();
                        while (it6.hasNext()) {
                            it6.next().setVisibility(8);
                        }
                        Iterator<View> it7 = this.z.iterator();
                        while (it7.hasNext()) {
                            it7.next().setVisibility(8);
                        }
                        LIZJ(jLJFF * 1000, true, new ALambdaS863S0100000_32(this, 280));
                        C1709906g2.k.getClass();
                        C1709906g2 c1709906g2LIZ2 = C1709406fx.LIZ();
                        if (c1709906g2LIZ2 != null && (interfaceC1162204ZtZk13 = c1709906g2LIZ2.Zk1()) != null && (observableOnValueChanged3 = interfaceC1162204ZtZk13.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged3.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 789), 356))) != null) {
                            LIZ(disposableSubscribe3);
                        }
                        LJIIIIZZ(false, true, true);
                        break;
                    } else {
                        C0ZOT.LIZIZ("configAppointmentCertDiggFlip, load no appointment");
                        C1709906g2.k.getClass();
                        C1709906g2 c1709906g2LIZ3 = C1709406fx.LIZ();
                        if (c1709906g2LIZ3 != null && (interfaceC1162204ZtZk12 = c1709906g2LIZ3.Zk1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtZk12.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 790), 356))) != null) {
                            LIZ(disposableSubscribe2);
                        }
                        LJIIJ(false, true, true);
                        break;
                    }
                }
                break;
            case -1008619738:
                if (str.equals("origin")) {
                    Iterator<View> it8 = this.z.iterator();
                    while (it8.hasNext()) {
                        it8.next().setVisibility(8);
                    }
                    LJIIJ(false, true, true);
                    break;
                }
                break;
            case -246442216:
                if (str.equals("flip_active")) {
                    C1709906g2.k.getClass();
                    C1709906g2 c1709906g2LIZ4 = C1709406fx.LIZ();
                    if (c1709906g2LIZ4 != null && (interfaceC1162204ZtZk1 = c1709906g2LIZ4.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 792), 356))) != null) {
                        LIZ(disposableSubscribe);
                    }
                    LJIIJ(false, true, true);
                    break;
                }
                break;
            case 108960:
                if (str.equals("new")) {
                    Iterator<View> it9 = this.y.iterator();
                    while (it9.hasNext()) {
                        it9.next().setVisibility(8);
                    }
                    LJIIIZ(false, true, true);
                    break;
                }
                break;
            case 3145837:
                if (str.equals("flip")) {
                    ((InterfaceC918970Zue) C1631590sS2.LIZIZ(0L, 5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS592S0100000_32(this, 37)).map(new AFunctionS464S0100000_32((Function1) new ALambdaS916S0100000_32(this, 793), 34)).as(C1634230sWI.LIZJ(this))).LIZIZ();
                    break;
                }
                break;
            case 1243296190:
                if (str.equals("flip_extra")) {
                    ((InterfaceC918970Zue) C1631590sS2.LIZIZ(0L, 5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS592S0100000_32(this, 36)).map(new AFunctionS464S0100000_32((Function1) new ALambdaS132S0101000_32(this, this.B.size(), 17), 34)).as(C1634230sWI.LIZJ(this))).LIZIZ();
                    break;
                }
                break;
        }
    }

    public final void setAnchor(boolean z) {
        this.g = z;
    }

    public final void setCanFlip(boolean z) {
        this.q = z;
    }

    public final void setFlipCount(int i) {
        this.h = i;
    }

    public final void LIZ(Disposable disposable) {
        CompositeDisposable compositeDisposable = this.i;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposable);
        }
    }

    public final void setContentDescriptionAction(Function1<? super String, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.C = action;
    }

    public final void setFlipCount(InterfaceC1609530rsS flipListener) {
        Intrinsics.checkNotNullParameter(flipListener, "flipListener");
        this.x = flipListener;
    }

    public final void LJIILIIL(int i) {
        TextView textView = this.f6630t;
        if (textView != null) {
            textView.setTextColor(i);
        }
        TextView textView2 = this.u;
        if (textView2 != null) {
            textView2.setTextColor(i);
        }
        TextView textView3 = this.v;
        if (textView3 != null) {
            textView3.setTextColor(i);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.lik.v.DiggCountFlipperLayout", "com_bytedance_android_livesdk_interactivity_like_view_DiggCountFlipperLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIILJJIL(String countString) {
        Function1<? super String, Unit> function1;
        CharSequence text;
        TextView textView;
        Intrinsics.checkNotNullParameter(countString, "countString");
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119535, countString);
        Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
        this.o = strLJJIIJ;
        if (this.p.getDiggCountOnMeasureOpt()) {
            String str = this.o;
            TextView textView2 = this.f6630t;
            if (textView2 != null) {
                text = textView2.getText();
            } else {
                text = null;
            }
            if (!Intrinsics.areEqual(str, text) && (textView = this.f6630t) != null) {
                textView.setText(this.o);
            }
        } else {
            TextView textView3 = this.f6630t;
            if (textView3 != null) {
                textView3.setText(this.o);
            }
        }
        TextView textView4 = this.u;
        if (textView4 != null) {
            textView4.setText(countString);
        }
        if (this.k == 1 && (function1 = this.C) != null) {
            function1.invoke(this.o);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(X.C2572509vs r15) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.like.view.DiggCountFlipperLayout.LJIIL(X.09vs):void");
    }

    public final void LJFF(int i, View view) {
        LJI(i, view);
        view.setTag(R.id._1ep_res_0x7f0ab27d, null);
        view.setTag(R.id._1eo_res_0x7f0ab27c, null);
    }

    public final void LJI(int i, View view) {
        Map map;
        Integer num;
        Object tag = view.getTag(R.id._1ep_res_0x7f0ab27d);
        Object tag2 = view.getTag(R.id._1eo_res_0x7f0ab27c);
        Object tag3 = view.getTag(R.id._1el_res_0x7f0ab279);
        Object tag4 = view.getTag(R.id._1em_res_0x7f0ab27a);
        Object tag5 = view.getTag(R.id._1eq_res_0x7f0ab27e);
        boolean z = tag instanceof String;
        if (z || (tag2 instanceof Integer) || (tag3 instanceof String) || (tag4 instanceof String)) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (z && tag != null) {
                linkedHashMap.put("tag_type", tag);
            }
            if ((tag2 instanceof Integer) && (num = (Integer) tag2) != null) {
                num.intValue();
                linkedHashMap.put("tag_name", String.valueOf(((Number) tag2).intValue()));
            }
            if ((tag4 instanceof String) && tag4 != null) {
                linkedHashMap.put("tag_detail", tag4);
            }
            if ((tag3 instanceof String) && tag3 != null) {
                linkedHashMap.put("EVENT_ORIGIN_FEATURE", tag3);
            }
            if ((tag5 instanceof Map) && (map = (Map) tag5) != null) {
                linkedHashMap.putAll(map);
            }
            linkedHashMap.put("tag_order", String.valueOf(i));
            iLiveLoggerLIZLLL.sendLog("livesdk_tag_show", linkedHashMap, C274780Aj3.class, Room.class);
            this.l.put(view, Boolean.TRUE);
        }
    }

    public final void LJIILL(String countStr, String descText) {
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(countStr, "countStr");
        Intrinsics.checkNotNullParameter(descText, "descText");
        if (this.h % 2 == 1) {
            TextView textView3 = this.u;
            if (textView3 != null) {
                textView3.setText(countStr);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("  diggCountView  : ");
                sb.append(countStr);
                ALogger.d("Flip", StringBuilderCache.release(sb));
            }
            TextView textView4 = this.v;
            if (textView4 != null) {
                textView4.setText(descText);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("  diggDescriptionView  : ");
                sb2.append(descText);
                ALogger.d("Flip", StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        View view = this.b;
        if ((view instanceof TextView) && (textView2 = (TextView) view) != null) {
            textView2.setText(countStr);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("  countView  : ");
            sb3.append(countStr);
            ALogger.d("Flip", StringBuilderCache.release(sb3));
        }
        View view2 = this.c;
        if (!(view2 instanceof TextView) || (textView = (TextView) view2) == null) {
            return;
        }
        textView.setText(descText);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("  descriptionView  : ");
        sb4.append(descText);
        ALogger.d("Flip", StringBuilderCache.release(sb4));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0rvb] */
    public final void LIZJ(final long j, boolean z, final Function0<Unit> function0) {
        CountDownTimerC1611480rvb countDownTimerC1611480rvb = this.r;
        if (countDownTimerC1611480rvb != null) {
            countDownTimerC1611480rvb.cancel();
        }
        this.r = new CountDownTimer(j, this, function0) { // from class: X.0rvb
            public final /* synthetic */ DiggCountFlipperLayout LIZ;
            public final /* synthetic */ Function0<Unit> LIZIZ;
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ();
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j2) {
            }

            public final void LIZ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("appointment time out, type = ");
                sb.append(this.LIZ.d);
                C0ZOT.LIZIZ(StringBuilderCache.release(sb));
                this.LIZ.s = 3;
                this.LIZIZ.invoke();
                InterfaceC1611490rvc interfaceC1611490rvc = this.LIZ.f;
                if (interfaceC1611490rvc != null) {
                    interfaceC1611490rvc.LIZ();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(j, j);
                this.LIZ = this;
                this.LIZIZ = function0;
            }
        };
        if (z) {
            C0ZOT.LIZIZ("createAppointmentTimer, start");
            CountDownTimerC1611480rvb countDownTimerC1611480rvb2 = this.r;
            if (countDownTimerC1611480rvb2 != null) {
                CallbackContextCarrier.captureAndSet(countDownTimerC1611480rvb2);
                countDownTimerC1611480rvb2.start();
            }
            this.s = 2;
            InterfaceC1611490rvc interfaceC1611490rvc = this.f;
            if (interfaceC1611490rvc != null) {
                interfaceC1611490rvc.LJI();
                return;
            }
            return;
        }
        C0ZOT.LIZIZ("createAppointmentTimer, pending");
        this.s = 1;
    }

    public final void LIZIZ(boolean z, boolean z2, boolean z3) {
        if (Intrinsics.areEqual(this.d, "flip_appointment_cert_digg")) {
            if (!z) {
                Iterator<View> it = this.z.iterator();
                while (it.hasNext()) {
                    View next = it.next();
                    next.clearAnimation();
                    UtilityKotlinExtentionsKt.LJIJI(next);
                }
            } else {
                Iterator<View> it2 = this.z.iterator();
                while (it2.hasNext()) {
                    UtilityKotlinExtentionsKt.LJIL(it2.next());
                }
            }
            if (!z2) {
                Iterator<View> it3 = this.y.iterator();
                while (it3.hasNext()) {
                    View next2 = it3.next();
                    next2.clearAnimation();
                    UtilityKotlinExtentionsKt.LJIJI(next2);
                }
            } else {
                Iterator<View> it4 = this.y.iterator();
                while (it4.hasNext()) {
                    UtilityKotlinExtentionsKt.LJIL(it4.next());
                }
            }
            if (!z3) {
                TextView textView = this.w;
                if (textView != null) {
                    textView.clearAnimation();
                }
                TextView textView2 = this.w;
                if (textView2 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView2);
                    return;
                }
                return;
            }
            TextView textView3 = this.w;
            if (textView3 == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIL(textView3);
        }
    }

    public final void LJIIIIZZ(boolean z, boolean z2, boolean z3) {
        InterfaceC1611510rve interfaceC1611510rve;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAppointmentView, isNeedFlip = ");
        sb.append(z);
        C0ZOT.LIZIZ(StringBuilderCache.release(sb));
        if (z) {
            LIZIZ(z2, z3, true);
            if (z2) {
                Iterator<View> it = this.z.iterator();
                while (it.hasNext()) {
                    it.next().startAnimation(this.n);
                }
            }
            if (z3) {
                Iterator<View> it2 = this.y.iterator();
                while (it2.hasNext()) {
                    it2.next().startAnimation(this.n);
                }
            }
            TextView textView = this.w;
            if (textView != null) {
                textView.startAnimation(this.f6629m);
            }
        }
        InterfaceC1611490rvc interfaceC1611490rvc = this.f;
        if (interfaceC1611490rvc != null) {
            interfaceC1611490rvc.LIZJ("appointment");
        }
        TextView textView2 = this.w;
        if (textView2 != null) {
            InterfaceC1611510rve.LIZ.getClass();
            Object tag = textView2.getTag(R.id._1en_res_0x7f0ab27b);
            if ((tag instanceof InterfaceC1611510rve) && (interfaceC1611510rve = (InterfaceC1611510rve) tag) != null) {
                interfaceC1611510rve.onShow();
            }
            textView2.setVisibility(0);
            if (!LIVE_LANDSCAPE_OPT_CONFIG_V2.INSTANCE.getValue().LIZ()) {
                LJFF(1, textView2);
            }
        }
        this.k = 2;
    }

    public final void LJIIIZ(boolean z, boolean z2, boolean z3) {
        int i;
        InterfaceC1611510rve interfaceC1611510rve;
        TextView textView;
        if (z) {
            LIZIZ(true, z2, z3);
            Iterator<View> it = this.z.iterator();
            while (it.hasNext()) {
                it.next().startAnimation(this.f6629m);
            }
            if (z2) {
                Iterator<View> it2 = this.y.iterator();
                while (it2.hasNext()) {
                    it2.next().startAnimation(this.n);
                }
            }
            if (z3 && (textView = this.w) != null) {
                textView.startAnimation(this.n);
            }
        }
        InterfaceC1611490rvc interfaceC1611490rvc = this.f;
        if (interfaceC1611490rvc != null) {
            interfaceC1611490rvc.LIZJ("digg");
        }
        Iterator<View> it3 = this.z.iterator();
        while (it3.hasNext()) {
            View next = it3.next();
            InterfaceC1611510rve.LIZ.getClass();
            Object tag = next.getTag(R.id._1en_res_0x7f0ab27b);
            if ((tag instanceof InterfaceC1611510rve) && (interfaceC1611510rve = (InterfaceC1611510rve) tag) != null) {
                interfaceC1611510rve.onShow();
            }
            next.setVisibility(0);
            if (!z) {
                i = 1;
            } else {
                i = 2;
            }
            LJFF(i, next);
        }
        this.k = 1;
    }

    public final void LJIIJ(boolean z, boolean z2, boolean z3) {
        InterfaceC1611510rve interfaceC1611510rve;
        TextView textView;
        if (z) {
            LIZIZ(z2, true, z3);
            if (z2) {
                Iterator<View> it = this.z.iterator();
                while (it.hasNext()) {
                    it.next().startAnimation(this.n);
                }
            }
            if (z3 && (textView = this.w) != null) {
                textView.startAnimation(this.n);
            }
            Iterator<View> it2 = this.y.iterator();
            while (it2.hasNext()) {
                it2.next().startAnimation(this.f6629m);
            }
        }
        InterfaceC1611490rvc interfaceC1611490rvc = this.f;
        if (interfaceC1611490rvc != null) {
            interfaceC1611490rvc.LIZJ("cert");
        }
        Iterator<View> it3 = this.y.iterator();
        while (it3.hasNext()) {
            View next = it3.next();
            InterfaceC1611510rve.LIZ.getClass();
            Object tag = next.getTag(R.id._1en_res_0x7f0ab27b);
            if ((tag instanceof InterfaceC1611510rve) && (interfaceC1611510rve = (InterfaceC1611510rve) tag) != null) {
                interfaceC1611510rve.onShow();
            }
            next.setVisibility(0);
            if (!LIVE_LANDSCAPE_OPT_CONFIG_V2.INSTANCE.getValue().LIZ()) {
                LJFF(1, next);
            }
        }
        this.k = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiggCountFlipperLayout(Context context, View view, View view2, View view3, String str, View view4, InterfaceC1611490rvc interfaceC1611490rvc, int i) {
        String idStr;
        TextView textView;
        TextView textView2;
        TextView textView3;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        User owner;
        super(context);
        View view5 = view2;
        View view6 = view3;
        InterfaceC1611490rvc interfaceC1611490rvc2 = interfaceC1611490rvc;
        View view7 = view4;
        String flipType = str;
        View view8 = (i & 2) != 0 ? null : view;
        view5 = (i & 4) != 0 ? null : view5;
        view6 = (i & 8) != 0 ? null : view6;
        flipType = (i & 16) != 0 ? "" : flipType;
        view7 = (i & 32) != 0 ? null : view7;
        interfaceC1611490rvc2 = (i & 64) != 0 ? null : interfaceC1611490rvc2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flipType, "flipType");
        this.a = view8;
        this.b = view5;
        this.c = view6;
        this.d = flipType;
        this.e = view7;
        this.f = interfaceC1611490rvc2;
        Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        if (currentRoom != null && (owner = currentRoom.getOwner()) != null) {
            idStr = owner.getIdStr();
        } else {
            idStr = null;
        }
        this.g = Intrinsics.areEqual(idStr, ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        this.l = new HashMap<>();
        this.o = "";
        LiveOnMeasureOptConfig value = LiveInfraSettingKeys.LIVE_ON_MEASURE_OPT_CONFIG.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LiveOnMeasureOptConfig liveOnMeasureOptConfig = value;
        this.p = liveOnMeasureOptConfig;
        int iLIZIZ = (int) C1621630sBy.LIZIZ(66.0f);
        this.q = true;
        if (view8 != null) {
            textView = new TextView(context);
            textView.setVisibility(8);
            textView.setTextSize(1, 8.0f);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#b3ffffff"));
            textView.setMaxLines(1);
            textView.setSingleLine(true);
            textView.setTag(R.id._1ep_res_0x7f0ab27d, "like_cnt");
            InterfaceC1611510rve.LIZ.getClass();
            textView.setTag(R.id._1en_res_0x7f0ab27b, new InterfaceC1611510rve() { // from class: X.0rvd
                @Override // X.InterfaceC1611510rve
                public final void onShow() {
                    DiggCountFlipperLayout diggCountFlipperLayout = this.LIZIZ;
                    Function1<? super String, Unit> function1 = diggCountFlipperLayout.C;
                    if (function1 != null) {
                        function1.invoke(diggCountFlipperLayout.o);
                    }
                }
            });
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(liveOnMeasureOptConfig.getDiggCountOnMeasureOpt() ? iLIZIZ : -2, -2);
            layoutParams.gravity = 16;
            addView(textView, layoutParams);
        } else {
            textView = null;
        }
        this.f6630t = textView;
        if (view5 != null) {
            textView2 = new TextView(context);
            textView2.setVisibility(8);
            textView2.setTextSize(1, 12.0f);
            if (this.g) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
            } else {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#b3ffffff"));
            }
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            textView2.setTag(R.id._1ep_res_0x7f0ab27d, "like_cnt");
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 16;
            addView(textView2, layoutParams2);
        } else {
            textView2 = null;
        }
        this.u = textView2;
        if (view6 != null) {
            textView3 = new TextView(context);
            textView3.setVisibility(8);
            textView3.setTextSize(1, 10.0f);
            if (this.g) {
                C1709906g2 c1709906g2LIZ = C1709506fy.LIZ(C04YG.LIZLLL(RoomContext.R9, null, 0L, 3));
                if (c1709906g2LIZ != null && (interfaceC1162204ZtCl1 = c1709906g2LIZ.cl1()) != null && interfaceC1162204ZtCl1.getValue().booleanValue()) {
                    textView3.setTextColor(UserInfoDiggBridge.e);
                } else {
                    textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#EAE9E9"));
                }
            } else {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#b3ffffff"));
            }
            textView3.setMaxLines(1);
            textView3.setSingleLine(true);
            textView3.setText(R.string.__res_0x7f119536);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams3.gravity = 16;
            addView(textView3, layoutParams3);
        } else {
            textView3 = null;
        }
        this.v = textView3;
        ArrayList<View> arrayList = new ArrayList<>();
        if (view8 != null) {
            arrayList.add(view8);
        }
        if (view5 != null) {
            arrayList.add(view5);
        }
        if (view6 != null) {
            arrayList.add(view6);
        }
        this.y = arrayList;
        ArrayList<View> arrayList2 = new ArrayList<>();
        if (textView != null) {
            arrayList2.add(textView);
        }
        if (textView2 != null) {
            arrayList2.add(textView2);
        }
        if (textView3 != null) {
            arrayList2.add(textView3);
        }
        this.z = arrayList2;
        ArrayList<View> arrayList3 = new ArrayList<>();
        if (view7 != null) {
            arrayList3.add(view7);
        }
        this.A = arrayList3;
        ArrayList<ArrayList<View>> arrayList4 = new ArrayList<>();
        if (arrayList3.size() > 0) {
            arrayList4.add(arrayList3);
        }
        if (arrayList.size() > 0) {
            arrayList4.add(arrayList);
        }
        if (arrayList2.size() > 0) {
            arrayList4.add(arrayList2);
        }
        this.B = arrayList4;
    }
}
