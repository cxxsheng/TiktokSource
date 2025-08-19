package com.bytedance.android.gamecp.common.utils;

import android.os.Looper;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;

/* loaded from: classes32.dex */
public final class UtilityKotlinExtentionsKt {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UtilityKotlinExtentionsKt_<clinit>_uiHandler");
        LIZ = transmitHandler;
    }

    public static final int LIZJ(int i) {
        return (int) LIZIZ(i);
    }

    public static final int LJ(int i) {
        return (int) LIZLLL(i);
    }

    public static final Sequence<View> LIZ(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        return SequencesKt__SequenceBuilderKt.sequence(new UtilityKotlinExtentionsKt$children$1(viewGroup, null));
    }

    public static final void LJIIIIZZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        UIUtils.setViewVisibility(view, 8);
    }

    public static final void LJIIIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        UIUtils.setViewVisibility(view, 4);
    }

    public static final void LJIIJ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        UIUtils.setViewVisibility(view, 0);
    }

    public static final float LIZIZ(float f) {
        return (HostProxy.getHostService().getHostContext().getAppContext().getResources().getDisplayMetrics().density * f) + 0.5f;
    }

    public static final float LIZLLL(float f) {
        return TypedValue.applyDimension(2, f, HostProxy.getHostService().getHostContext().getAppContext().getResources().getDisplayMetrics());
    }

    public static final ViewGroup LJFF(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            return (ViewGroup) parent;
        }
        return null;
    }

    public static final void LJIIJJI(View view, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public static final void LJIIL(View view, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        view.setVisibility(i);
    }

    public static final void LJI(long j, boolean z, boolean z2, final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (j <= 0) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && !z2) {
                action.invoke();
                return;
            } else if (z) {
                LIZ.postAtTime(new Runnable(action) { // from class: X.0ysy
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ Function0 a;

                    {
                        Intrinsics.checkNotNullParameter(action, "function");
                        this.a = action;
                    }

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.a.invoke();
                    }
                }, 2L);
                return;
            } else {
                LIZ.post(new Runnable(action) { // from class: X.0ysy
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ Function0 a;

                    {
                        Intrinsics.checkNotNullParameter(action, "function");
                        this.a = action;
                    }

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.a.invoke();
                    }
                });
                return;
            }
        }
        LIZ.postDelayed(new Runnable(action) { // from class: X.0ysy
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(action, "function");
                this.a = action;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        }, j);
    }
}
