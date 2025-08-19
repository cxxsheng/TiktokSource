package X;

import android.content.Context;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0neW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447130neW extends AbstractC1446310ndC {
    public final ViewGroup LIZ;
    public boolean LIZIZ;

    @Override // X.AbstractC1446310ndC, X.InterfaceC1446410ndM
    public final void onInterceptFinish() {
    }

    public C1447130neW(ViewGroup viewGroup) {
        this.LIZ = viewGroup;
    }

    @Override // X.InterfaceC1446410ndM
    public final void LIZIZ(final C1446400ndL c1446400ndL) {
        if (!C1606010rmm.LIZIZ.user().getCurUser().isWithCommercePermission()) {
            c1446400ndL.process();
            return;
        }
        Context activity = c1446400ndL.LIZJ.LIZ;
        this.LIZ.getHeight();
        Function1 function1 = new Function1() { // from class: X.0neX
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C1447130neW c1447130neW = this.a;
                InterfaceC1447010neK interfaceC1447010neK = c1446400ndL;
                Integer num = (Integer) obj;
                c1447130neW.getClass();
                if (num.intValue() == 0) {
                    c1447130neW.LIZIZ = true;
                    interfaceC1447010neK.request().LIZIZ.put("has_commerce_goods", "true");
                    interfaceC1447010neK.process();
                    return null;
                }
                num.intValue();
                return null;
            }
        };
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C1606010rmm.LIZIZ.user().getCurUser().isWithCommercePermission()) {
            function1.invoke(0);
        } else {
            function1.invoke(1);
        }
    }
}
