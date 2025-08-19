package X;

import com.relax.runtime.gen.CommonCallback;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0af6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final /* synthetic */ class C947770af6 implements CommonCallback {
    public final /* synthetic */ Function1 LIZ;

    public /* synthetic */ C947770af6(Function1 function1) {
        this.LIZ = function1;
    }

    @Override // com.relax.runtime.gen.CommonCallback
    public final void invoke(Object obj) {
        Function1 function1 = this.LIZ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.relax.relaxframework.TapEvent{ com.relax.relaxframework.RelaxFrameworkKt.CommonEvent_Tap }");
        function1.invoke(obj);
    }
}
