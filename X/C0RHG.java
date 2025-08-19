package X;

import androidx.fragment.app.Fragment;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RHG, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RHG implements InterfaceC1825350xUY<C1369710lde, Fragment> {
    public final Function1<String, InterfaceC1825340xUX<C1369710lde, Fragment>> LIZ;
    public final HashMap<String, InterfaceC1825340xUX<C1369710lde, Fragment>> LIZIZ = new HashMap<>();

    /* JADX WARN: Multi-variable type inference failed */
    public C0RHG(Function1<? super String, ? extends InterfaceC1825340xUX<C1369710lde, ? extends Fragment>> function1) {
        this.LIZ = function1;
    }

    @Override // X.InterfaceC1825350xUY
    public final InterfaceC1825340xUX<C1369710lde, Fragment> get(String str) {
        InterfaceC1825340xUX<C1369710lde, Fragment> interfaceC1825340xUXInvoke;
        InterfaceC1825340xUX<C1369710lde, Fragment> interfaceC1825340xUX = this.LIZIZ.get(str);
        if (interfaceC1825340xUX == null) {
            Function1<String, InterfaceC1825340xUX<C1369710lde, Fragment>> function1 = this.LIZ;
            if (function1 == null || (interfaceC1825340xUXInvoke = function1.invoke(str)) == null) {
                return new C1825310xUU();
            }
            return interfaceC1825340xUXInvoke;
        }
        return interfaceC1825340xUX;
    }

    public final void LIZ(String category, InterfaceC1825340xUX<C1369710lde, ? extends Fragment> categoryView) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(categoryView, "categoryView");
        this.LIZIZ.put(category, categoryView);
    }
}
