package X;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0G5F, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G5F implements C0G5H<Object> {
    public final /* synthetic */ Function0<Unit> LIZ;
    public final /* synthetic */ Function2<List<Object>, Boolean, Unit> LIZIZ;
    public final /* synthetic */ Function1<Throwable, Unit> LIZJ;

    @Override // X.C0G5H
    public final void onLoading() {
        this.LIZ.invoke();
    }

    @Override // X.C0G5H
    public final void onError(Throwable th) {
        this.LIZJ.invoke(th);
    }

    @Override // X.C0G5H
    public final void LIZ(List<Object> list, boolean z) {
        this.LIZIZ.invoke(list, Boolean.valueOf(z));
    }

    public C0G5F(Function0 function0, Function1 function1, Function2 function2) {
        this.LIZ = function0;
        this.LIZIZ = function2;
        this.LIZJ = function1;
    }
}
