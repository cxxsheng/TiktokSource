package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import X.C1610470rty;
import X.C1610520ru3;
import X.C1963307fo;
import Y.AActionS592S0100000_32;
import Y.AConsumerS119S0100000_32;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class AudienceMoreShareGuider {
    public final View LIZ;
    public final View LIZIZ;
    public final String LIZJ;
    public final C1610520ru3 LIZLLL;
    public final CompositeDisposable LJ;
    public int LJFF;
    public boolean LJI;
    public final PluginProperty<Long> LJII;

    public final void LIZIZ() {
        getClass();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        RxUtilKt.LIZIZ(Observable.timer(15L, timeUnit).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, ReportExperiment.MASK_REPORT), 155)), this.LJ);
        getClass();
        getClass();
        getClass();
        RxUtilKt.LIZIZ(Observable.timer(21L, timeUnit).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 241), 155)), this.LJ);
    }

    public static void LIZ(int i, View view) {
        view.setAlpha((i * 1.0f) / 255);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ru3] */
    public AudienceMoreShareGuider(LottieAnimationView mOldView, View mNewView) {
        Intrinsics.checkNotNullParameter(mOldView, "mOldView");
        Intrinsics.checkNotNullParameter(mNewView, "mNewView");
        this.LIZ = mOldView;
        this.LIZIZ = mNewView;
        this.LIZJ = "AudienceMoreShareGuider";
        this.LIZLLL = new Object() { // from class: X.0ru3
        };
        this.LJ = new CompositeDisposable();
        this.LJFF = 1;
        this.LJII = new PluginProperty<>("live_last_share_guide_show_time", 0L);
    }

    public final void LIZJ(View view, View view2) {
        ALambdaS255S0300000_32 aLambdaS255S0300000_32 = new ALambdaS255S0300000_32(view2, this, view, 22);
        ManyAnimator.Companion.getClass();
        ManyAnimator.Controller controllerLIZIZ = C1963307fo.LIZIZ(aLambdaS255S0300000_32, C1610470rty.LIZ());
        RxUtilKt.LIZIZ(Disposables.LIZ(new AActionS592S0100000_32(controllerLIZIZ, 20)), this.LJ);
        controllerLIZIZ.LIZJ();
    }
}
