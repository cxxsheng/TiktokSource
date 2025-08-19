package X;

import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lMK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1358970lMK implements InterfaceC1358980lML {
    public final /* synthetic */ Function1<C1358950lMI, View> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1358970lMK(Function1<? super C1358950lMI, ? extends View> function1) {
        this.LIZIZ = function1;
    }

    @Override // X.InterfaceC1624110sFy
    public final View LIZ(C1358950lMI params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZIZ.invoke(params);
    }
}
