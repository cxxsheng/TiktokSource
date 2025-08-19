package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS155S1100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nEV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1431000nEV {
    public final PluginContext LIZ;
    public int LIZIZ;
    public final HashMap<Integer, Long> LIZJ;

    public C1431000nEV(PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.LIZ = pluginContext;
        this.LIZJ = new HashMap<>();
    }

    public final void LIZ(String stopReason) {
        Intrinsics.checkNotNullParameter(stopReason, "stopReason");
        Observable.just(Long.valueOf(System.nanoTime())).subscribeOn(Schedulers.io()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS155S1100000_30(this, stopReason, 5), 298));
    }
}
