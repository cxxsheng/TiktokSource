package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import io.reactivex.Observable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;

/* renamed from: X.0n1u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423190n1u {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        if (LiveEffectSettings.LIVE_ENABLE_ANCHOR_EFFECT_PREVIEW.getValue().booleanValue() && !InterfaceC1432320nGd.LJJIJIIJI.LIZ().booleanValue()) {
            Observable.timer(0L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(178), 360));
        }
    }
}
