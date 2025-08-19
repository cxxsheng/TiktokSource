package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0g6O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1156890g6O<T> {
    public Function1<? super Integer, Unit> LIZ;
    public Function0<Unit> LIZIZ;
    public Function1<? super C1156840g6J, Unit> LIZJ;

    public abstract boolean LIZ();

    public abstract String LIZJ();

    public abstract void LJ(C1156790g6E c1156790g6E);

    public void LJFF() {
    }

    public void LIZLLL() {
        Function1<? super Integer, Unit> function1 = this.LIZ;
        if (function1 != null) {
            function1.invoke(100);
        }
        Function0<Unit> function0 = this.LIZIZ;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("doWhenReady");
        }
        function0.invoke();
    }

    public final void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ());
        sb.append("WaitTask");
        C1160410gC4.LIZJ(StringBuilderCache.release(sb), str);
    }
}
