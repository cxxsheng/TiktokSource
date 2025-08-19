package X;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0ac3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945880ac3 implements InterfaceC1441250nV2<Object> {
    public final /* synthetic */ Function0<Unit> LIZ;
    public final /* synthetic */ Function2<List<Object>, Boolean, Unit> LIZIZ;
    public final /* synthetic */ Function1<Throwable, Unit> LIZJ;

    @Override // X.InterfaceC1441250nV2
    public final void onLoading() {
        this.LIZ.invoke();
    }

    @Override // X.InterfaceC1441250nV2
    public final void onError(Throwable th) {
        this.LIZJ.invoke(th);
    }

    @Override // X.InterfaceC1441250nV2
    public final void LIZ(List<Object> list, boolean z) {
        this.LIZIZ.invoke(list, Boolean.valueOf(z));
    }

    public C945880ac3(Function0 function0, Function1 function1, Function2 function2) {
        this.LIZ = function0;
        this.LIZIZ = function2;
        this.LIZJ = function1;
    }
}
