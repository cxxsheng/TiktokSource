package X;

import X.C0QIS;
import X.C1450890nka;
import X.C1450940nkf;
import X.C1451120nkx;
import X.C1451130nky;
import X.C1452290nmq;
import X.C1452300nmr;
import X.C1452540nnF;
import X.C1452660nnR;
import X.C1454530nqS;
import X.C1456350ntO;
import X.C1457430nv8;
import X.C2359291HGy;
import X.C934340aJR;
import X.InterfaceC1452630nnO;
import X.InterfaceC1452640nnP;
import Y.AConsumerS117S0100000_30;
import android.R;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.monitor.game.FloatWindowTrace;
import com.bytedance.android.live.broadcast.bgbroadcast.game.Command;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.floatwindow.DummyViewStateListener;
import com.bytedance.android.livesdk.floatwindow.LiveFloatView;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindowManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0nmq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452290nmq extends C1452490nnA implements InterfaceC1452640nnP, InterfaceC1452680nnT {
    public final Context a;
    public final InterfaceC1452000nmN b;
    public final Room c;
    public final C1452540nnF d;
    public final String e;
    public LiveFloatWindow f;
    public C1451960nmJ g;
    public boolean h;
    public boolean i;
    public boolean j;
    public Disposable k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f3359m;
    public RunnableC1452460nn7 n;

    @Override // X.InterfaceC1452640nnP
    public final boolean LJI() {
        return true;
    }

    @Override // X.InterfaceC1452640nnP
    public final LiveFloatWindow LJIIJ() {
        return this.f;
    }

    @Override // X.InterfaceC1452680nnT
    public final void LJIIL() {
        LJIJI(false);
    }

    @Override // X.InterfaceC1452640nnP
    public final void dismiss() {
        LiveFloatWindow liveFloatWindow = this.f;
        if (liveFloatWindow != null) {
            liveFloatWindow.dismiss();
        }
    }

    @Override // X.InterfaceC1452640nnP
    public final void hide() {
        LiveFloatWindow liveFloatWindow = this.f;
        if (liveFloatWindow != null) {
            liveFloatWindow.hide();
        }
    }

    @Override // X.InterfaceC1452640nnP
    public final void onRegister() {
        C1452540nnF c1452540nnF = this.d;
        if (c1452540nnF != null) {
            c1452540nnF.LIZ(this);
        }
    }

    @Override // X.InterfaceC1452640nnP
    public final int getWidth() {
        C1451960nmJ c1451960nmJ = this.g;
        if (c1451960nmJ != null) {
            return c1451960nmJ.getIconWidth();
        }
        return 0;
    }

    @Override // X.InterfaceC1452640nnP
    public final boolean isShowing() {
        C1451960nmJ c1451960nmJ = this.g;
        if (c1451960nmJ == null || c1451960nmJ.j.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1452640nnP
    public final void show() {
        LiveFloatWindow liveFloatWindow = this.f;
        if (liveFloatWindow != null) {
            liveFloatWindow.show();
        }
        if (this.j) {
            LJIJJLI(true);
            this.j = false;
            C1452540nnF c1452540nnF = this.d;
            if (c1452540nnF != null) {
                c1452540nnF.LJFF(null);
            }
        }
    }

    public final void LJIJ() {
        int iLJFF;
        InterfaceC1452670nnS interfaceC1452670nnS;
        LinkedHashMap<String, InterfaceC1452640nnP> linkedHashMap;
        LiveFloatWindow liveFloatWindow = this.f;
        if (liveFloatWindow != null && !liveFloatWindow.isShowing()) {
            return;
        }
        C1451960nmJ c1451960nmJ = this.g;
        if (c1451960nmJ != null) {
            c1451960nmJ.setAlpha(0.5f);
        }
        LiveFloatWindow liveFloatWindow2 = this.f;
        if (liveFloatWindow2 != null) {
            C1452540nnF c1452540nnF = this.d;
            InterfaceC1452640nnP interfaceC1452640nnP = null;
            if (c1452540nnF != null && (linkedHashMap = c1452540nnF.LJI) != null) {
                interfaceC1452640nnP = linkedHashMap.get("tray_view");
            }
            if ((interfaceC1452640nnP instanceof InterfaceC1452670nnS) && (interfaceC1452670nnS = (InterfaceC1452670nnS) interfaceC1452640nnP) != null) {
                iLJFF = interfaceC1452670nnS.LJFF();
            } else {
                iLJFF = 0;
            }
            LJIJJ(liveFloatWindow2, liveFloatWindow2.getX(), iLJFF);
            LJIJI(false);
        }
    }

    @Override // X.InterfaceC1452680nnT
    public final void LJII(boolean z) {
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        if (z) {
            this.k = Observable.timer(ImSdkSlowDbOpCostLimitSettings.DEFAULT, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30(this, 62), RxUtil.LIZIZ);
        }
    }

    public final void LJIJJLI(boolean z) {
        LiveFloatView floatView;
        LiveFloatView floatView2;
        if (z) {
            LiveFloatWindow liveFloatWindow = this.f;
            if (liveFloatWindow != null && (floatView2 = liveFloatWindow.getFloatView()) != null) {
                floatView2.updateWH(UtilityKotlinExtentionsKt.LJIIJ(C1451960nmJ.n), UtilityKotlinExtentionsKt.LJIIJ(C1451960nmJ.o));
                return;
            }
            return;
        }
        LiveFloatWindow liveFloatWindow2 = this.f;
        if (liveFloatWindow2 == null || (floatView = liveFloatWindow2.getFloatView()) == null) {
            return;
        }
        floatView.updateWH(UtilityKotlinExtentionsKt.LJIIJ(42), UtilityKotlinExtentionsKt.LJIIJ(C1451960nmJ.f3355m));
    }

    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void LIZIZ(Command cmd) {
        LinkedHashMap<String, InterfaceC1452640nnP> linkedHashMap;
        InterfaceC1452640nnP interfaceC1452640nnP;
        LinkedHashMap<String, InterfaceC1452640nnP> linkedHashMap2;
        InterfaceC1452640nnP interfaceC1452640nnP2;
        String str;
        InterfaceC1452670nnS interfaceC1452670nnS;
        LinkedHashMap<String, InterfaceC1452640nnP> linkedHashMap3;
        LiveFloatView floatView;
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        int i = C1452360nmx.LIZ[cmd.ordinal()];
        int i2 = 0;
        InterfaceC1452640nnP interfaceC1452640nnP3 = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    if (i == 5) {
                        LiveFloatWindow liveFloatWindow = this.f;
                        if (liveFloatWindow != null && (floatView = liveFloatWindow.getFloatView()) != null) {
                            C1452540nnF c1452540nnF = this.d;
                            if (c1452540nnF != null) {
                                i2 = c1452540nnF.LIZJ;
                            }
                            floatView.updateY(i2);
                        }
                        C1452550nnG currentState = cmd.getCurrentState();
                        if (currentState != null) {
                            str = currentState.LIZ;
                        } else {
                            str = null;
                        }
                        if (TextUtils.equals(str, "snappedState")) {
                            C1452540nnF c1452540nnF2 = this.d;
                            if (c1452540nnF2 != null && (linkedHashMap3 = c1452540nnF2.LJI) != null) {
                                interfaceC1452640nnP3 = linkedHashMap3.get("tray_view");
                            }
                            if ((interfaceC1452640nnP3 instanceof InterfaceC1452670nnS) && (interfaceC1452670nnS = (InterfaceC1452670nnS) interfaceC1452640nnP3) != null) {
                                interfaceC1452670nnS.LJIILL(cmd);
                            }
                            LJIJ();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (isShowing()) {
                    LJIJI(false);
                }
                LJII(true);
                return;
            }
            C1452550nnG currentState2 = cmd.getCurrentState();
            if (currentState2 != null) {
                interfaceC1452640nnP3 = currentState2.LIZ;
            }
            if (!Intrinsics.areEqual(interfaceC1452640nnP3, "floatingState") || !isShowing()) {
                return;
            }
            LJIJI(false);
            return;
        }
        C1452550nnG currentState3 = cmd.getCurrentState();
        if (currentState3 != null) {
            interfaceC1452640nnP3 = currentState3.LIZ;
        }
        if (!Intrinsics.areEqual(interfaceC1452640nnP3, "floatingState")) {
            return;
        }
        C1452540nnF c1452540nnF3 = this.d;
        if (c1452540nnF3 != null && (linkedHashMap2 = c1452540nnF3.LJI) != null && (interfaceC1452640nnP2 = linkedHashMap2.get("game_promote_view")) != null && interfaceC1452640nnP2.isShowing()) {
            return;
        }
        C1452540nnF c1452540nnF4 = this.d;
        if (c1452540nnF4 != null && (linkedHashMap = c1452540nnF4.LJI) != null && (interfaceC1452640nnP = linkedHashMap.get("game_play_together_view")) != null && interfaceC1452640nnP.isShowing()) {
            return;
        }
        LJIJI(!isShowing());
        LJII(isShowing());
    }

    public final void LJIJI(boolean z) {
        LinkedHashMap<String, InterfaceC1452640nnP> linkedHashMap;
        C08U8 c08u8;
        boolean z2;
        C1451960nmJ c1451960nmJ = this.g;
        Boolean boolValueOf = null;
        if (c1451960nmJ != null) {
            if (c1451960nmJ.j.getVisibility() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolValueOf = Boolean.valueOf(z2);
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.valueOf(z))) {
            return;
        }
        if (z) {
            C1451960nmJ c1451960nmJ2 = this.g;
            if (c1451960nmJ2 != null) {
                c1451960nmJ2.j.setVisibility(0);
                if (C078B.LIZ.getValue().booleanValue() && (c08u8 = c1451960nmJ2.k) != null && !c08u8.LLLLIL(4)) {
                    c1451960nmJ2.c.setVisibility(0);
                }
            }
            LJIJJLI(true);
            C1452540nnF c1452540nnF = this.d;
            if (c1452540nnF != null && (linkedHashMap = c1452540nnF.LJI) != null && linkedHashMap.get("game_promote_view") != null) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C934340aJR.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("current_page", "gamelive_recording"))));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                C934340aJR.LIZLLL(true, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "promote_icon", null, null, 56);
            }
            C1456350ntO.LJIIIZ("open", "function_page");
            return;
        }
        C1451960nmJ c1451960nmJ3 = this.g;
        if (c1451960nmJ3 != null) {
            c1451960nmJ3.j.setVisibility(8);
            c1451960nmJ3.c.setVisibility(8);
            c1451960nmJ3.b.setBackground(c1451960nmJ3.getResources().getDrawable(R.color.transparent));
        }
        LJIJJLI(false);
    }

    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void LJIILIIL(C1452550nnG currentState, C1452550nnG newState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        super.LJIILIIL(currentState, newState);
        String str = currentState.LIZ;
        if (Intrinsics.areEqual(str, "snappedState")) {
            C1451960nmJ c1451960nmJ = this.g;
            if (c1451960nmJ != null) {
                c1451960nmJ.setAlpha(1.0f);
            }
            this.n = new RunnableC1452460nn7(this);
            return;
        }
        if (!Intrinsics.areEqual(str, "floatingState")) {
            return;
        }
        Disposable disposable = this.l;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.k;
        if (disposable2 == null) {
            return;
        }
        disposable2.dispose();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
    
        switch(r1.hashCode()) {
            case -1622908857: goto L16;
            case -1283337053: goto L22;
            case 997561073: goto L23;
            case 1349587470: goto L19;
            case 1783167276: goto L26;
            case 2100296770: goto L29;
            default: goto L13;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005a, code lost:
    
        if (r1.equals("control_view") != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0063, code lost:
    
        if (r1.equals("tray_view") == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
    
        r1 = "function_window";
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
    
        r1.equals("msg_view");
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0074, code lost:
    
        if (r1.equals("game_promote_view") != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007d, code lost:
    
        if (r1.equals("game_play_together_view") != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0086, code lost:
    
        if (r1.equals("link_mic_view") != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0089, code lost:
    
        r1 = "other";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(java.lang.String r6, kotlin.jvm.functions.Function1<? super java.util.Map<java.lang.String, java.lang.String>, kotlin.Unit> r7) {
        /*
            r5 = this;
            X.0nnF r0 = r5.d
            if (r0 == 0) goto L35
            java.util.LinkedHashMap<java.lang.String, X.0nnP> r0 = r0.LJI
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r2 = r0.iterator()
        Le:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L8c
            java.lang.Object r1 = r2.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r0 = r1.getValue()
            X.0nnP r0 = (X.InterfaceC1452640nnP) r0
            boolean r0 = r0.isShowing()
            if (r0 == 0) goto Le
            java.lang.Object r1 = r1.getKey()
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L35
        L2e:
            int r0 = r1.hashCode()
            switch(r0) {
                case -1622908857: goto L54;
                case -1283337053: goto L68;
                case 997561073: goto L6e;
                case 1349587470: goto L5d;
                case 1783167276: goto L77;
                case 2100296770: goto L80;
                default: goto L35;
            }
        L35:
            java.lang.String r1 = "message_window"
        L37:
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.String r0 = "window_type"
            r4.put(r0, r1)
            r7.invoke(r4)
            com.bytedance.android.livesdk.log.ILiveLogger r3 = X.C2359291HGy.LIZLLL()
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r1 = 0
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = com.bytedance.android.livesdkapi.depend.model.live.Room.class
            r2[r1] = r0
            r3.sendLog(r6, r4, r2)
            return
        L54:
            java.lang.String r0 = "control_view"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L65
            goto L35
        L5d:
            java.lang.String r0 = "tray_view"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L35
        L65:
            java.lang.String r1 = "function_window"
            goto L37
        L68:
            java.lang.String r0 = "msg_view"
            r1.equals(r0)
            goto L35
        L6e:
            java.lang.String r0 = "game_promote_view"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L89
            goto L35
        L77:
            java.lang.String r0 = "game_play_together_view"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L89
            goto L35
        L80:
            java.lang.String r0 = "link_mic_view"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L89
            goto L35
        L89:
            java.lang.String r1 = "other"
            goto L37
        L8c:
            java.lang.String r1 = ""
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1452290nmq.LJIIZILJ(java.lang.String, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0246  */
    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(X.C1452550nnG r13, X.C1452550nnG r14) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1452290nmq.LJIILJJIL(X.0nnG, X.0nnG):void");
    }

    public final void LJIJJ(final LiveFloatWindow liveFloatWindow, int i, int i2) {
        ValueAnimator valueAnimatorOfInt = ObjectAnimator.ofInt(i, i2);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.setDuration(200L).start();
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0nn1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
                LiveFloatView floatView = liveFloatWindow.getFloatView();
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                floatView.updateX(((Integer) animatedValue).intValue());
                C1452540nnF c1452540nnF = this.d;
                if (c1452540nnF != null) {
                    c1452540nnF.LIZIZ();
                }
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0nnC
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                C1452540nnF c1452540nnF = this.a.d;
                if (c1452540nnF != null) {
                    c1452540nnF.LIZIZ();
                }
            }
        });
    }

    public C1452290nmq(FragmentActivity mActivity, InterfaceC1452000nmN mFragment, Room room, final C1452540nnF c1452540nnF) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        this.a = mActivity;
        this.b = mFragment;
        this.c = room;
        this.d = c1452540nnF;
        this.e = "sslocal://webcast_webview?&type=popup&gravity=bottom&disable_input_scroll=true&horizontal_width=375&use_player_bottom_height=1&show_close=0&height_percent=100&url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Fh5%2Fcommunity_anchor_h5_douyin%2Ftemplate%2Fpages%2Fquestion_feedback.html%3Fanchor_pannel_source%3Dass_ball";
        this.i = true;
        C1451960nmJ c1451960nmJ = new C1451960nmJ(this.a, this.b);
        this.g = c1451960nmJ;
        c1451960nmJ.setControlViewMenuListener(new InterfaceC1451940nmH() { // from class: com.bytedance.android.live.broadcast.bgbroadcast.game.window.LiveGameControlFloatWindow$createFloatWindow$1
            @Override // X.InterfaceC1451940nmH
            public final void LIZJ() {
                this.j = true;
            }

            @Override // X.InterfaceC1451940nmH
            public final void LIZIZ(int i, boolean z) {
                InterfaceC1452640nnP interfaceC1452640nnPRemove;
                if (i == 8) {
                    if (z) {
                        C1452540nnF c1452540nnF2 = c1452540nnF;
                        if (c1452540nnF2 != null) {
                            C1452290nmq c1452290nmq = this;
                            c1452540nnF2.LJIIIIZZ("game_promote_view", new C1452300nmr(c1452290nmq.a, c1452290nmq.c, c1452540nnF2));
                        }
                    } else {
                        C1452540nnF c1452540nnF3 = c1452540nnF;
                        if (c1452540nnF3 != null && (interfaceC1452640nnPRemove = c1452540nnF3.LJI.remove("game_promote_view")) != null) {
                            LiveFloatWindow liveFloatWindowLJIIJ = interfaceC1452640nnPRemove.LJIIJ();
                            if (liveFloatWindowLJIIJ != null) {
                                liveFloatWindowLJIIJ.dismiss();
                            }
                            interfaceC1452640nnPRemove.dismiss();
                            if (interfaceC1452640nnPRemove instanceof InterfaceC1452630nnO) {
                                ((ArrayList) c1452540nnF3.LJFF).remove(interfaceC1452640nnPRemove);
                            }
                        }
                    }
                }
                this.j = true;
            }

            @Override // X.InterfaceC1451940nmH
            public final void LIZ(int i, boolean z) {
                String str;
                Command command;
                this.getClass();
                if (i != 0) {
                    if (i != 2) {
                        if (i != 4) {
                            if (i != 8) {
                                if (i != 16) {
                                    if (i != 32) {
                                        str = "";
                                    } else {
                                        str = "question_feedback";
                                    }
                                } else {
                                    str = "play_together";
                                }
                            } else {
                                str = "game_promote";
                            }
                        } else {
                            str = "pause_live";
                        }
                    } else {
                        str = "live_room";
                    }
                } else {
                    str = "close_message";
                }
                boolean z2 = false;
                C2359291HGy.LIZLLL().sendLog("livesdk_live_take_floating_button_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("button_type", str)), Room.class);
                if (i == 8) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C934340aJR.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("current_page", "gamelive_recording"))));
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    C934340aJR.LIZLLL(false, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "promote_icon", null, null, 56);
                } else if (i != 0) {
                    if (i != 2) {
                        if (i != 4) {
                            if (i != 8) {
                                if (i != 16) {
                                    if (i != 32) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("onExtClick unKnown tag ");
                                        sb.append(i);
                                        ALogger.e("GameUiStateMachine", StringBuilderCache.release(sb));
                                        return;
                                    }
                                    Disposable disposable = this.f3359m;
                                    if (disposable != null) {
                                        disposable.dispose();
                                    }
                                    C1452290nmq c1452290nmq = this;
                                    c1452290nmq.f3359m = C1454530nqS.LIZ(c1452290nmq.a, new ALambdaS861S0100000_30(c1452290nmq, 99));
                                    return;
                                }
                                C1452540nnF c1452540nnF2 = c1452540nnF;
                                if (c1452540nnF2 == null) {
                                    return;
                                }
                                c1452540nnF2.LJIIJ(Command.CMD_CLICK_GAME_PLAY_TOGETHER_BTN);
                                return;
                            }
                        } else {
                            C0QIS c0qis = C0QIS.LIZ;
                            if (c0qis.getValue().LIZIZ() && Build.VERSION.SDK_INT >= c0qis.getValue().LIZ()) {
                                z2 = true;
                            }
                            if (z2) {
                                if (!z) {
                                    return;
                                }
                                RxBus.LIZJ().LIZ(new LiveEvent(75));
                                C1450890nka.LIZ("float_view_pause", null);
                                return;
                            }
                            C1450940nkf c1450940nkf = new C1450940nkf();
                            int i2 = !z ? 1 : 0;
                            c1450940nkf.LIZ = i2;
                            if (i2 == 0) {
                                C1450890nka.LIZ("float_view_pause", null);
                            }
                            RxBus.LIZJ().LIZ(c1450940nkf);
                            return;
                        }
                    } else {
                        Disposable disposable2 = this.f3359m;
                        if (disposable2 != null) {
                            disposable2.dispose();
                        }
                        C1452290nmq c1452290nmq2 = this;
                        c1452290nmq2.f3359m = C1454530nqS.LIZ(c1452290nmq2.a, new ALambdaS861S0100000_30(c1452290nmq2, 98));
                        return;
                    }
                } else {
                    if (z) {
                        command = Command.CMD_CLICK_MSG_BTN_CHECKED;
                    } else {
                        command = Command.CMD_CLICK_MSG_BTN_UNCHECKED;
                    }
                    C1452540nnF c1452540nnF3 = c1452540nnF;
                    if (c1452540nnF3 == null) {
                        return;
                    }
                    c1452540nnF3.LJIIJ(command);
                    return;
                }
                C1452540nnF c1452540nnF4 = c1452540nnF;
                if (c1452540nnF4 != null) {
                    c1452540nnF4.LJIIJ(Command.CMD_CLICK_GAME_PROMOTE_BTN);
                }
            }
        });
        LiveFloatWindowManager.Builder builderWith = LiveFloatWindowManager.with(C1621630sBy.LJI());
        builderWith.setView(this.g);
        builderWith.setTag("control_view");
        builderWith.setMoveType(2);
        builderWith.setWidth(C1621630sBy.LIZJ(C1451960nmJ.n));
        builderWith.setHeight(C1621630sBy.LIZJ(C1451960nmJ.o));
        builderWith.setMargin(0, 0);
        builderWith.setMoveStyle(300L, new AccelerateDecelerateInterpolator());
        builderWith.setDesktopShow(true);
        builderWith.setFlag(C1458730nxE.LIZIZ());
        builderWith.setTitle(C1458730nxE.LIZJ());
        builderWith.setViewStateListener(new DummyViewStateListener() { // from class: com.bytedance.android.live.broadcast.bgbroadcast.game.window.LiveGameControlFloatWindow$createFloatWindow$2
            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
            public final void onHide() {
                this.LJIIZILJ("livesdk_floating_window_status", AFLambdaS388S0000000_30.get$arr$(28));
            }

            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
            public final void onMoveStart() {
                C1452540nnF c1452540nnF2 = c1452540nnF;
                if (c1452540nnF2 != null) {
                    c1452540nnF2.LJIIJ(Command.CMD_DRAG_MOVE_START);
                }
            }

            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
            public final void onShow() {
                C1456350ntO.LJIIL("control_view");
                C1452290nmq c1452290nmq = this;
                c1452290nmq.LJIIZILJ("livesdk_floating_window_status", new ALambdaS914S0100000_30(c1452290nmq, 90));
            }

            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
            public final void onMoveEnd() {
                C1452540nnF c1452540nnF2 = c1452540nnF;
                if (c1452540nnF2 != null) {
                    c1452540nnF2.LJIIJ(Command.CMD_DRAG_MOVE_END);
                }
                if (!C1451130nky.LIZJ) {
                    C1451130nky.LIZJ = true;
                    C1451130nky.LIZ("ttlive_anchor_screenshot_float_ball_drag_all", true);
                } else {
                    C1451130nky.LIZJ = true;
                }
                if (!C1451120nkx.LIZLLL) {
                    C1451120nkx.LIZLLL = true;
                    C1451120nkx.LIZ("ttlive_anchor_gamelive_float_ball_drag_all", true);
                } else {
                    C1451120nkx.LIZLLL = true;
                }
                FloatWindowTrace.LJII(0, "game_float_window_drag_float_ball", "");
            }

            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
            public final void onClick() {
                InterfaceC1452640nnP interfaceC1452640nnP;
                LiveGameMsgFloatWindow liveGameMsgFloatWindow;
                LinkedHashMap<String, InterfaceC1452640nnP> linkedHashMap;
                C1452540nnF c1452540nnF2 = c1452540nnF;
                C1457430nv8 c1457430nv8 = null;
                if (c1452540nnF2 != null && (linkedHashMap = c1452540nnF2.LJI) != null) {
                    interfaceC1452640nnP = linkedHashMap.get("msg_view");
                } else {
                    interfaceC1452640nnP = null;
                }
                if ((interfaceC1452640nnP instanceof LiveGameMsgFloatWindow) && (liveGameMsgFloatWindow = (LiveGameMsgFloatWindow) interfaceC1452640nnP) != null) {
                    c1457430nv8 = liveGameMsgFloatWindow.i;
                }
                this.LJIIZILJ("livesdk_floating_window_status_click", new ALambdaS906S0100000_22(c1457430nv8, 53));
                C1452540nnF c1452540nnF3 = c1452540nnF;
                if (c1452540nnF3 != null) {
                    c1452540nnF3.LJIIJ(Command.CMD_CLICK_FLOAT_BALL);
                }
                if (!C1451130nky.LIZIZ) {
                    C1451130nky.LIZIZ = true;
                    C1451130nky.LIZ("ttlive_anchor_screenshot_float_ball_click_all", true);
                } else {
                    C1451130nky.LIZIZ = true;
                }
                if (!C1451120nkx.LIZJ) {
                    C1451120nkx.LIZJ = true;
                    C1451120nkx.LIZ("ttlive_anchor_gamelive_float_ball_click_all", true);
                } else {
                    C1451120nkx.LIZJ = true;
                }
                FloatWindowTrace.LJII(0, "game_float_window_click_float_ball", "");
            }

            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
            public final void onPosUpdate(int i, int i2) {
                C1452660nnR c1452660nnR = new C1452660nnR(true, i, i2);
                Command command = Command.CMD_DRAG_ONGOING;
                command.setParam(c1452660nnR);
                C1452540nnF c1452540nnF2 = c1452540nnF;
                if (c1452540nnF2 != null) {
                    c1452540nnF2.LJIIJ(command);
                }
            }
        });
        builderWith.build();
        this.f = (LiveFloatWindow) LiveFloatWindowManager.get("control_view");
    }
}
