package X;

import android.os.Bundle;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RRO, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RRO implements C0RRQ {
    public final List<C0RRQ> LIZ = new ArrayList();

    @Override // X.C0RRQ
    public final void LIZ(int i) {
        Iterator<C0RRQ> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(i);
        }
    }

    @Override // X.C0RRQ
    public final void LJI(List<? extends Effect> propList, List<String> tabNameList, List<Integer> imprPositionList) {
        Intrinsics.checkNotNullParameter(propList, "propList");
        Intrinsics.checkNotNullParameter(tabNameList, "tabNameList");
        Intrinsics.checkNotNullParameter(imprPositionList, "imprPositionList");
        Iterator<C0RRQ> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJI(propList, tabNameList, imprPositionList);
        }
    }

    @Override // X.C0RRQ
    public final void LJII(int i, Bundle bundle, String str, Function1 effectProvider) {
        Intrinsics.checkNotNullParameter(effectProvider, "effectProvider");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((C0RRQ) it.next()).LJII(i, bundle, str, effectProvider);
        }
    }
}
