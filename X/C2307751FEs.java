package X;

import Y.AObjectS293S0100000_50;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.property.CameraAppWidgetEffectPathExperiment;
import com.ss.android.ugc.aweme.services.bean.EffectPathCameraWidgetWhereToShowGuide;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FEs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307751FEs extends C0RQ2 implements ByteXGenericLifecycleObserver {
    public final FragmentActivity b;
    public final InterfaceC692890Qzs c;
    public int d;
    public CountDownTimer e;
    public final Lazy f;

    @Override // X.C0RQ2
    public final void LJ() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LJIIIIZZ();
    }

    public final void LJIIIIZZ() {
        CountDownTimer countDownTimer = this.e;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.e = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        CountDownTimer countDownTimer;
        CountDownTimer countDownTimer2 = this.e;
        if (countDownTimer2 != null && countDownTimer2.isRunning()) {
            CountDownTimer countDownTimer3 = this.e;
            if ((countDownTimer3 != null && countDownTimer3.isPaused()) || (countDownTimer = this.e) == null) {
                return;
            }
            countDownTimer.pause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        CountDownTimer countDownTimer;
        CountDownTimer countDownTimer2 = this.e;
        if (countDownTimer2 != null && countDownTimer2.isPaused() && (countDownTimer = this.e) != null) {
            countDownTimer.resume();
        }
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (session.LIZJ == RequestSource.UI_CLICK) {
            return true;
        }
        return false;
    }

    @Override // X.C0RQ2, X.InterfaceC700170RRs
    public final StickerHandleResponse LJJIJLIJ(C0RFV chain, C0R8K session) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (session instanceof C700320RSh) {
            LJIIIIZZ();
        }
        return super.LJJIJLIJ(chain, session);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        int iIntValue;
        Integer afterTryingEffectsSpecifiedSeconds;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        LJIIIIZZ();
        if (((IAVCameraService) this.f.getValue()).canAddCameraWidgetPop(this.b, "video_shoot_page", "effect", "try_effect") && !((Boolean) this.c.nA().getValue()).booleanValue() && (afterTryingEffectsSpecifiedSeconds = ((EffectPathCameraWidgetWhereToShowGuide) CameraAppWidgetEffectPathExperiment.LIZIZ.getValue()).getAfterTryingEffectsSpecifiedSeconds()) != null) {
            long jIntValue = afterTryingEffectsSpecifiedSeconds.intValue() * 1000;
            CountDownTimer countDownTimer = new CountDownTimer(jIntValue, jIntValue, new CountDownTimer.CountDownTimerListener() { // from class: X.1FEt
                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                public final void onStart() {
                }

                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                public final void onTick(long j) {
                }

                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                public final void onFinish() {
                    C2307751FEs c2307751FEs = this.a;
                    if (((IAVCameraService) c2307751FEs.f.getValue()).canAddCameraWidgetPop(c2307751FEs.b, "video_shoot_page", "effect", "try_effect")) {
                        ((IAVCameraService) c2307751FEs.f.getValue()).openAddCameraWidgetPop(c2307751FEs.b, "video_shoot_page", "effect", "try_effect");
                    }
                    this.a.LJIIIIZZ();
                }
            });
            this.e = countDownTimer;
            countDownTimer.start();
        }
        Integer afterTryingEffectsSpecifiedCount = ((EffectPathCameraWidgetWhereToShowGuide) CameraAppWidgetEffectPathExperiment.LIZIZ.getValue()).getAfterTryingEffectsSpecifiedCount();
        if (afterTryingEffectsSpecifiedCount == null || this.d >= (iIntValue = afterTryingEffectsSpecifiedCount.intValue()) || ((Boolean) this.c.nA().getValue()).booleanValue()) {
            return;
        }
        int i = this.d + 1;
        this.d = i;
        if (i == iIntValue && ((IAVCameraService) this.f.getValue()).canAddCameraWidgetPop(this.b, "video_shoot_page", "effect", "try_effect")) {
            ((IAVCameraService) this.f.getValue()).openAddCameraWidgetPop(this.b, "video_shoot_page", "effect", "try_effect");
        }
    }

    public C2307751FEs(AppCompatActivity activity, LifecycleOwner lifecycleOwner, InterfaceC692890Qzs recordControlApi) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        this.b = activity;
        this.c = recordControlApi;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(464));
        lifecycleOwner.getLifecycle().addObserver(this);
        recordControlApi.isRecording().observe(lifecycleOwner, new AObjectS293S0100000_50(this, 0));
        recordControlApi.s6().observe(lifecycleOwner, new AObjectS293S0100000_50(this, 1));
    }
}
