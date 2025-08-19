package X;

import com.bytedance.android.ad.preload.model.generic.GenericAdPreloadSessionConfig$2;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* renamed from: X.0qqb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1569940qqb {
    public final String LIZ;
    public final Function1<C1569840qqR, Unit> LIZIZ;
    public final List<InterfaceC1570100qqr> LIZJ;
    public final InterfaceC1570080qqp LIZLLL;
    public final Function1<Continuation<? super Deferred<Unit>>, Object> LJ;
    public final Function0<Unit> LJFF;
    public final Function0<Unit> LJI;
    public final Function0<Unit> LJII;

    public C1569940qqb(Function1 sendReport, List customizedChecker, C1569990qqg c1569990qqg, Function0 onLoad) {
        GenericAdPreloadSessionConfig$2 genericAdPreloadSessionConfig$2 = new GenericAdPreloadSessionConfig$2(null);
        AFLambdaS329S0000000_31 onClear = AFLambdaS329S0000000_31.get$arr$(7);
        AFLambdaS329S0000000_31 onRelease = AFLambdaS329S0000000_31.get$arr$(8);
        Intrinsics.checkNotNullParameter(sendReport, "sendReport");
        Intrinsics.checkNotNullParameter(customizedChecker, "customizedChecker");
        Intrinsics.checkNotNullParameter(onLoad, "onLoad");
        Intrinsics.checkNotNullParameter(onClear, "onClear");
        Intrinsics.checkNotNullParameter(onRelease, "onRelease");
        this.LIZ = "ad_good_detail_preload";
        this.LIZIZ = sendReport;
        this.LIZJ = customizedChecker;
        this.LIZLLL = c1569990qqg;
        this.LJ = genericAdPreloadSessionConfig$2;
        this.LJFF = onLoad;
        this.LJI = onClear;
        this.LJII = onRelease;
    }
}
