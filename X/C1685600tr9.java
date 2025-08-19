package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelSmallWindowExp;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tr9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1685600tr9 implements InterfaceC934060aIz<C1701930uHU, C1685610trA> {
    public long LIZ;

    @Override // X.InterfaceC934060aIz
    public final Class<C1685610trA> LIZ() {
        return C1685610trA.class;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C1685610trA r7) {
        /*
            r6 = this;
            android.view.View r1 = r7.LIZ
            r5 = 0
            if (r1 == 0) goto L61
            r0 = 2131391392(0x7f0a73a0, float:1.8403382E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            if (r4 == 0) goto L62
            r0 = 2131391393(0x7f0a73a1, float:1.8403384E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            com.airbnb.lottie.LottieAnimationView r3 = (com.airbnb.lottie.LottieAnimationView) r3
        L17:
            if (r1 == 0) goto L5f
            r0 = 2131394724(0x7f0a80a4, float:1.841014E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            r0 = 2131391394(0x7f0a73a2, float:1.8403386E38)
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
        L27:
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r1 = r7.LIZIZ
            java.lang.Class<X.093s> r0 = X.C23529093s.class
            com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel r1 = X.C09CR.LIZ(r1, r0)
            X.093s r1 = (X.C23529093s) r1
            if (r4 == 0) goto L37
            r0 = 0
            r4.setVisibility(r0)
        L37:
            r0 = 8
            if (r2 == 0) goto L3e
            r2.setVisibility(r0)
        L3e:
            if (r5 == 0) goto L43
            r5.setVisibility(r0)
        L43:
            if (r3 == 0) goto L48
            r3.playAnimation()
        L48:
            if (r1 == 0) goto L53
            com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData<java.lang.Boolean> r1 = r1.n
            if (r1 == 0) goto L53
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.postValue(r0)
        L53:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL
            X.C1075370dyu.LIZ(r0)
            long r0 = java.lang.System.currentTimeMillis()
            r6.LIZ = r0
            return
        L5f:
            r2 = r5
            goto L27
        L61:
            r4 = r5
        L62:
            r3 = r5
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1685600tr9.LIZLLL(X.0trA):void");
    }

    public final void LIZJ(C1685610trA c1685610trA) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LottieAnimationView lottieAnimationView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        C09DR player;
        QArchLiveData<Boolean> qArchLiveData;
        View view = c1685610trA.LIZ;
        Context context = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rgh);
            lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rgi);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tjr);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rgj);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            lottieAnimationView = null;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        QUIManager qUIManager = c1685610trA.LIZIZ;
        C23529093s c23529093s = (C23529093s) C09CR.LIZ(qUIManager, C23529093s.class);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
        if (((Boolean) MLChannelSmallWindowExp.LIZ.getValue()).booleanValue() && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
        }
        if (c23529093s != null && (qArchLiveData = c23529093s.n) != null) {
            qArchLiveData.postValue(Boolean.FALSE);
        }
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(qUIManager);
        if (interfaceC1684230towLIZIZ != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null) {
            player.setSpeed(1.0f);
        }
        if (lottieAnimationView != null) {
            lottieAnimationView.pauseAnimation();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Aweme aweme = c1685610trA.LIZLLL;
        long j = jCurrentTimeMillis - this.LIZ;
        if (view != null) {
            context = view.getContext();
        }
        C1075370dyu.LIZIZ(j, context, aweme);
    }

    @Override // X.InterfaceC934060aIz
    public final C1701930uHU LIZIZ(C0M4N dispatcher, C1701930uHU data, C1685610trA c1685610trA) {
        final C1685610trA action = c1685610trA;
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(action, "action");
        Thread looperThread = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        Intrinsics.checkNotNullExpressionValue(looperThread, "getThread(...)");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MultiSpeedReducerKt$MultiSpeedReducer$1_process_mainHandler$iv");
        if (Intrinsics.areEqual(looperThread, ThreadMethodProxy.currentThread())) {
            if (action.LIZJ) {
                LIZLLL(action);
                return data;
            }
            LIZJ(action);
            return data;
        }
        transmitHandler.postDelayed(new Runnable() { // from class: X.0trB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1685610trA c1685610trA2 = action;
                if (c1685610trA2.LIZJ) {
                    this.LIZLLL(c1685610trA2);
                } else {
                    this.LIZJ(c1685610trA2);
                }
            }
        }, 0L);
        return data;
    }
}
