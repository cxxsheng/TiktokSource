package com.bytedance.alligator.tools.now.camera.utils;

import X.C1771850w6G;
import X.C1795780wir;
import Y.AConsumerS122S0100000_35;
import android.util.Log;
import com.bytedance.alligator.tools.now.camera.shoot.NowCameraController;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStageKt;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentStageChangeEvent;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class NowCameraPageLeakCheck {
    public static MomentPageStage LIZ;
    public static MomentPageStage LIZIZ;
    public static Disposable LIZJ;
    public static final CompositeDisposable LIZLLL = new CompositeDisposable();
    public static boolean LJ;

    public static void LIZ(MomentStageChangeEvent momentStageChangeEvent, WeakReference cameraController, WeakReference viewModel) {
        Intrinsics.checkNotNullParameter(momentStageChangeEvent, "momentStageChangeEvent");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (LIZ != null) {
            momentStageChangeEvent.getTo();
        }
        if (!MomentPageStageKt.isCameraStage(momentStageChangeEvent.getTo())) {
            LIZ = momentStageChangeEvent.getFrom();
            LIZIZ = momentStageChangeEvent.getTo();
            Disposable disposable = LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposableSubscribe = Observable.timer(C1795780wir.LIZ().LJIIIIZZ().LIZ(), TimeUnit.SECONDS).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS122S0100000_35(new ALambdaS508S0200000_35(cameraController, (WeakReference<NowCameraController>) viewModel, (WeakReference<NowCameraStageViewModel>) 11), 7), new AConsumerS122S0100000_35((NowCameraPageLeakCheck$pagePageEvent$2) new Function1<Throwable, Unit>() { // from class: com.bytedance.alligator.tools.now.camera.utils.NowCameraPageLeakCheck$pagePageEvent$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("NowCameraPageLeakCheck isCameraRunning:");
                    sb.append(Log.getStackTraceString(th));
                    C1771850w6G.LJII(StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            }, 7));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            LIZLLL.add(disposableSubscribe);
            LIZJ = disposableSubscribe;
        }
    }
}
