package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QkS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683330QkS {
    public final Context LIZ;
    public final ShortVideoContext LIZIZ;
    public final InterfaceC683350QkU LIZJ;
    public final Function0<Boolean> LIZLLL;
    public final long LJ;
    public long LJFF;
    public InterfaceC683340QkT LJI;
    public final int LJII;
    public final Lazy LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Integer] */
    public C683330QkS(FragmentActivity context, ShortVideoContext shortVideoContext, InterfaceC683350QkU exitApiComponent, Function0 temporaryDisable) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(exitApiComponent, "exitApiComponent");
        Intrinsics.checkNotNullParameter(temporaryDisable, "temporaryDisable");
        this.LIZ = context;
        this.LIZIZ = shortVideoContext;
        this.LIZJ = exitApiComponent;
        this.LIZLLL = temporaryDisable;
        this.LJ = System.currentTimeMillis();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Integer.valueOf(R.string.__res_0x7f114f97);
        }
        this.LJII = ((Number) callScope.getCallResult().value).intValue();
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1239));
    }
}
