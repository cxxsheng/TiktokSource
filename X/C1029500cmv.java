package X;

import android.os.Bundle;
import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cmv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1029500cmv implements InterfaceC1303250juS, FunctionAdapter {
    public final /* synthetic */ Function0 a;

    public C1029500cmv(Function0 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC1303250juS) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return this.a;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // X.InterfaceC1303250juS
    public final /* synthetic */ Bundle saveState() {
        return (Bundle) this.a.invoke();
    }
}
