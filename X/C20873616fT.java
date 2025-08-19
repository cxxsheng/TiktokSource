package X;

import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16fT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20873616fT {
    public final InterfaceC20901816k1 LIZ;
    public final InterfaceC20864216dx LIZIZ;
    public final List<Integer> LIZJ;
    public final Map<Integer, InterfaceC20873716fU> LIZLLL;

    public C20873616fT(InterfaceC20901816k1 interfaceC20901816k1, InterfaceC20864216dx listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = interfaceC20901816k1;
        this.LIZIZ = listener;
        this.LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{4, 64, 128});
        final int[] iArr = new int[0];
        this.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to(4, new C20873916fW(2)), TuplesKt.to(64, new C20873916fW(2)), TuplesKt.to(128, new C20873916fW(2)), TuplesKt.to(2, new InterfaceC20873716fU(iArr) { // from class: X.16fV
            public final int[] LIZ;

            {
                Intrinsics.checkNotNullParameter(iArr, "modes");
                this.LIZ = iArr;
            }

            @Override // X.InterfaceC20873716fU
            public final boolean LIZ(int i) {
                return !ArraysKt___ArraysKt.contains(this.LIZ, i);
            }
        }));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r9, int r10) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20873616fT.LIZ(int, int):void");
    }
}
