package X;

import android.animation.Animator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS433S0000000_20;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0X6T, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X6T {
    public final Function2<C0X6T, Integer, Boolean> LIZ;
    public final Lazy<Animator> LIZIZ;
    public int LIZJ;
    public long LIZLLL;

    public final void LIZ() {
        if (this.LIZIZ.isInitialized()) {
            this.LIZIZ.getValue().cancel();
        }
    }

    public final boolean LIZIZ() {
        if (this.LIZIZ.isInitialized() && this.LIZIZ.getValue().isStarted()) {
            return true;
        }
        return false;
    }

    public /* synthetic */ C0X6T(Function0 function0) {
        this(function0, AFLambdaS433S0000000_20.get$arr$(5));
    }

    public final void LIZJ(int i) {
        int i2 = i | this.LIZJ;
        this.LIZJ = i2;
        if (this.LIZ.invoke(this, Integer.valueOf(i2)).booleanValue()) {
            if (this.LIZLLL != -1) {
                this.LIZIZ.getValue().setStartDelay(this.LIZLLL);
            }
            this.LIZIZ.getValue().start();
        }
    }

    public C0X6T(Function0 lazyCreator, Function2 canStart) {
        Intrinsics.checkNotNullParameter(canStart, "canStart");
        Intrinsics.checkNotNullParameter(lazyCreator, "lazyCreator");
        this.LIZ = canStart;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(lazyCreator, (Function0<? extends JSONObject>) 110));
        this.LIZLLL = -1L;
    }
}
