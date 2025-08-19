package X;

import Y.AActionS583S0100000_19;
import Y.AConsumerS137S0100000_50;
import Y.AFunctionS481S0100000_50;
import android.view.View;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fj9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318961Fj9 {
    public static final int LIZ = ViewConfiguration.get(C1740710vI2.LIZJ()).getScaledTouchSlop();

    public static Observable LIZ(View watched, long j) {
        Intrinsics.checkNotNullParameter(watched, "watched");
        ViewOnTouchListenerC2318951Fj8 viewOnTouchListenerC2318951Fj8 = new ViewOnTouchListenerC2318951Fj8(j, 300L);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(watched, viewOnTouchListenerC2318951Fj8);
        Observable<R> observableSwitchMap = viewOnTouchListenerC2318951Fj8.c.doOnNext(new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(viewOnTouchListenerC2318951Fj8, 155), 37)).switchMap(new AFunctionS481S0100000_50(new ALambdaS934S0100000_50(viewOnTouchListenerC2318951Fj8, 156), 4));
        Intrinsics.checkNotNullExpressionValue(observableSwitchMap, "switchMap(...)");
        Observable observableDoOnDispose = observableSwitchMap.doOnDispose(new AActionS583S0100000_19(watched, 99));
        Intrinsics.checkNotNullExpressionValue(observableDoOnDispose, "doOnDispose(...)");
        return observableDoOnDispose;
    }
}
