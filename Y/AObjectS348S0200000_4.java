package Y;

import X.C08VT;
import com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes45.dex */
public class AObjectS348S0200000_4 implements C08VT {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS348S0200000_4 aObjectS348S0200000_4, Object obj) {
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(obj, bool)) {
            ((AiEnhanceApplyComponent) aObjectS348S0200000_4.l0).z.removeObserver(aObjectS348S0200000_4);
            CancellableContinuation cancellableContinuation = (CancellableContinuation) aObjectS348S0200000_4.l1;
            Result.m1866constructorimpl(bool);
            cancellableContinuation.resumeWith(bool);
        }
    }

    public static final void onChanged$1(AObjectS348S0200000_4 aObjectS348S0200000_4, Object obj) {
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(obj, bool)) {
            ((AiEnhanceApplyComponent) aObjectS348S0200000_4.l0).A.removeObserver(aObjectS348S0200000_4);
            CancellableContinuation cancellableContinuation = (CancellableContinuation) aObjectS348S0200000_4.l1;
            Result.m1866constructorimpl(bool);
            cancellableContinuation.resumeWith(bool);
        }
    }

    public static final void onChanged$2(AObjectS348S0200000_4 aObjectS348S0200000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ThreadExtensionKt.LIZIZ(new ALambdaS529S0200000_4((Function1) aObjectS348S0200000_4.l0, (Function1<? super Effect, Unit>) aObjectS348S0200000_4.l1, (Function0<Unit>) 103));
        }
    }

    public AObjectS348S0200000_4(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
