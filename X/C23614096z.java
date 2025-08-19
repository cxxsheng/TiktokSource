package X;

import android.graphics.Shader;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.096z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23614096z {
    public final C02RG<Shader> LIZ = new C02RG<>(0);
    public final C02RG<Shader> LIZIZ = new C02RG<>(0);

    public final Shader LIZ(int i, boolean z, Function0<? extends Shader> factory) {
        C02RG c02rg;
        Object objRemove;
        Intrinsics.checkNotNullParameter(factory, "factory");
        if (z) {
            c02rg = this.LIZ;
        } else {
            c02rg = this.LIZIZ;
        }
        Object objValueOf = Integer.valueOf(i);
        c02rg.getClass();
        if (objValueOf == null) {
            objRemove = factory.invoke();
        } else {
            objRemove = c02rg.a.remove(objValueOf);
            if (objRemove == null) {
                objRemove = factory.invoke();
                c02rg.LIZ(objValueOf, objRemove);
            } else {
                c02rg.LIZ(objValueOf, objRemove);
            }
        }
        return (Shader) objRemove;
    }
}
