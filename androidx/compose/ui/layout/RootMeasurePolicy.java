package androidx.compose.ui.layout;

import X.C0F3U;
import X.C0F42;
import X.C0F43;
import X.C0F7S;
import X.C0FCX;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* loaded from: classes54.dex */
public final class RootMeasurePolicy extends C0F7S {
    public static final RootMeasurePolicy LIZIZ = new RootMeasurePolicy();

    public RootMeasurePolicy() {
        super("Undefined intrinsics block and it is required");
    }

    @Override // X.C0FH2
    public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, List<? extends C0F3U> list, long j) {
        if (list.isEmpty()) {
            return interfaceC387420F0v.LJJIL(C0F43.LJIIIZ(j), C0F43.LJIIIIZZ(j), MapsKt__MapsKt.emptyMap(), AFLambdaS360S0000000_8.get$arr$(64));
        }
        if (list.size() == 1) {
            C0FCX c0fcxLJJI = list.get(0).LJJI(j);
            return interfaceC387420F0v.LJJIL(C0F42.LJFF(c0fcxLJJI.a, j), C0F42.LJ(c0fcxLJJI.b, j), MapsKt__MapsKt.emptyMap(), new ALambdaS892S0100000_8(c0fcxLJJI, 69));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(list.get(i).LJJI(j));
        }
        int size2 = arrayList.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i2 = 0; i2 < size2; i2++) {
            C0FCX c0fcx = (C0FCX) arrayList.get(i2);
            iMax = Math.max(c0fcx.a, iMax);
            iMax2 = Math.max(c0fcx.b, iMax2);
        }
        return interfaceC387420F0v.LJJIL(C0F42.LJFF(iMax, j), C0F42.LJ(iMax2, j), MapsKt__MapsKt.emptyMap(), new ALambdaS892S0100000_8(arrayList, (List<? extends C0FCX>) 70));
    }
}
