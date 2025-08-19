package X;

import Y.AConsumerS109S0100000_22;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZcZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C907760ZcZ {
    public static volatile Disposable LIZ;
    public static Disposable LIZIZ;
    public static volatile boolean LIZJ;
    public static volatile String LIZLLL = "";
    public static volatile boolean LJ;

    public static void LIZ() {
        String currentResolution;
        if (!C907770Zca.LIZ.getValue().booleanValue()) {
            return;
        }
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (((currentClient != null && currentClient.isPlaying()) || !C0ZLD.LIZ.getValue().booleanValue()) && LIZJ) {
            LIZJ = false;
            Disposable disposable = LIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            if (LJ) {
                ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
                if (currentClient2 != null) {
                    currentResolution = currentClient2.getCurrentResolution();
                } else {
                    currentResolution = null;
                }
                if (!Intrinsics.areEqual(currentResolution, LIZLLL)) {
                    ILivePlayerClient currentClient3 = LivePlatformPlayerManager.getCurrentClient();
                    if (currentClient3 != null) {
                        currentClient3.switchResolution(LIZLLL);
                    }
                    LJ = false;
                    Disposable disposable2 = LIZIZ;
                    if (disposable2 != null) {
                        disposable2.dispose();
                    }
                    LIZIZ = Observable.interval(700L, PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(123), 115));
                }
            }
        }
    }
}
