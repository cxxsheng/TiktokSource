package X;

import X.AbstractC1829010xaS;
import android.util.SparseArray;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xXw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1827450xXw<VH extends AbstractC1829010xaS> {
    public static final /* synthetic */ int LIZJ = 0;
    public final SparseArray<Function1<ViewGroup, VH>> LIZ = new SparseArray<>();
    public final List<C1827460xXx<VH>> LIZIZ = new ArrayList();

    public final void LIZ(int i, Function2<? super Integer, ? super List<InterfaceC1829040xaV>, Boolean> matcher, Function1<? super ViewGroup, ? extends VH> factory) {
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        Intrinsics.checkNotNullParameter(factory, "factory");
        int size = ((ArrayList) this.LIZIZ).size();
        ((ArrayList) this.LIZIZ).add(size, new C1827460xXx(i, matcher, factory));
        if (this.LIZ.get(i) == null) {
            this.LIZ.put(i, factory);
        }
    }
}
