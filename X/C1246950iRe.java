package X;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iRe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246950iRe {
    public static final Map<String, InterfaceC1246960iRf<C1246920iRb>> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("android_id", new InterfaceC1246960iRf<C1246920iRb>() { // from class: X.0iRd
        @Override // X.InterfaceC1246960iRf
        public final boolean LIZ(C1246920iRb c1246920iRb) {
            Object[] objArr = c1246920iRb.LJ;
            if (objArr == null || objArr.length == 0 || objArr.length < 2 || !Intrinsics.areEqual(objArr[1], "android_id")) {
                return false;
            }
            return true;
        }
    }));
}
