package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0at0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956390at0 implements InterfaceC956410at2 {
    @Override // X.InterfaceC956410at2
    public final void LIZIZ(Context context, InterfaceC956450at6 interfaceC956450at6, ArrayList<InterfaceC1510040pHz> arrayList) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC956410at2
    public final void LIZJ(Map map, C2323751Fqs key) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // X.InterfaceC956410at2
    public final void LIZLLL(C2323751Fqs key, InterfaceC956240asl interfaceC956240asl) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // X.InterfaceC956410at2
    public final boolean LJFF(C2323751Fqs c2323751Fqs, String str) {
        return false;
    }

    @Override // X.InterfaceC956410at2
    public final void LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC956410at2
    public final void release() {
    }

    @Override // X.InterfaceC956410at2
    public final InterfaceC956240asl LIZ(C956230ask template, String data, Context context, C955860as9 c955860as9, InterfaceC2323641Fqh interfaceC2323641Fqh) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(context, "context");
        return new C956340asv(new View(context));
    }

    @Override // X.InterfaceC956410at2
    public final InterfaceC956240asl LJ(C956230ask template, String data, ViewGroup viewGroup, C955860as9 c955860as9, InterfaceC2323641Fqh interfaceC2323641Fqh) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return new C956340asv(viewGroup);
    }
}
