package com.bytedance.android.ec.hybrid.ui;

import X.C0O5J;
import X.C0O5L;
import X.C0O5M;
import Y.AUListenerS199S0100000_14;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes7.dex */
public final class ECMallHoleOverMaskLayer extends DialogFragment {
    public final C0O5J config;
    public final Lazy overLayer$delegate;

    public final C0O5J getConfig() {
        return this.config;
    }

    private final C0O5M getOverLayer() {
        return (C0O5M) this.overLayer$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C0O5M overLayer = getOverLayer();
        View view = overLayer.g;
        C0O5L c0o5l = overLayer.f;
        if (view != null && c0o5l != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(view.getViewTreeObserver(), c0o5l);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0O5L, android.view.ViewTreeObserver$OnPreDrawListener] */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setDimAmount(0.0f);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(17);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = UIUtils.getScreenWidth(window.getContext());
            int screenHeight = UIUtils.getScreenHeight(window.getContext());
            attributes.height = screenHeight;
            window.setLayout(attributes.width, screenHeight);
        }
        final C0O5M overLayer = getOverLayer();
        C0O5J config = this.config;
        overLayer.getClass();
        Intrinsics.checkNotNullParameter(config, "config");
        final View view = config.LIZIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = view.getHeight();
        overLayer.g = view;
        overLayer.LIZ(view);
        View view2 = overLayer.g;
        C0O5L c0o5l = overLayer.f;
        if (view2 != null && c0o5l != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(view2.getViewTreeObserver(), c0o5l);
        }
        ?? r1 = new ViewTreeObserver.OnPreDrawListener() { // from class: X.0O5L
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                int height = view.getHeight();
                Ref.IntRef intRef2 = intRef;
                if (height != intRef2.element) {
                    intRef2.element = height;
                    overLayer.LIZ(view);
                }
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        };
        overLayer.f = r1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(view.getViewTreeObserver(), r1);
        try {
            overLayer.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(config.LIZ);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.ui.ECHoleOverMaskView", "incon", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (config.LIZJ != null) {
            overLayer.c = Float.valueOf(ECDensityUtil.INSTANCE.getDp(Integer.valueOf(r0.intValue())));
        }
        int i = config.LJ;
        if (i > 0) {
            overLayer.j = ECDensityUtil.INSTANCE.getDp(Integer.valueOf(i));
        }
        ValueAnimator valueAnimator = this.config.LIZLLL;
        if (valueAnimator != null) {
            C0O5M overLayer2 = getOverLayer();
            overLayer2.getClass();
            ValueAnimator valueAnimator2 = overLayer2.i;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            overLayer2.i = valueAnimator;
            valueAnimator.addUpdateListener(new AUListenerS199S0100000_14(overLayer2, 0));
            valueAnimator.start();
        }
    }

    public ECMallHoleOverMaskLayer(C0O5J config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.overLayer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 40));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    public final void startOverMaskAnimation(ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (!isAdded()) {
            return;
        }
        C0O5M overLayer = getOverLayer();
        overLayer.getClass();
        ValueAnimator valueAnimator = overLayer.i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        overLayer.i = animation;
        animation.addUpdateListener(new AUListenerS199S0100000_14(overLayer, 0));
        animation.start();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        return getOverLayer();
    }
}
