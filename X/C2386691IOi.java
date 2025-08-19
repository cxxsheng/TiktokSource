package X;

import Y.AComparatorS100S0000000_52;
import androidx.compose.runtime.ComposeRuntimeError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IOi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2386691IOi {
    public static final C1992807kZ LIZ;
    public static final C1992807kZ LIZIZ;
    public static final C1992807kZ LIZJ;
    public static final C1992807kZ LIZLLL;
    public static final C1992807kZ LJ;
    public static final AComparatorS100S0000000_52 LJFF = new AComparatorS100S0000000_52(0);

    /* JADX WARN: Type inference failed for: r0v0, types: [X.07kZ] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.07kZ] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.07kZ] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.07kZ] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.07kZ] */
    static {
        final String str = "provider";
        LIZ = new Object(str) { // from class: X.07kZ
            public final String LIZ;

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("OpaqueKey:%s", this.LIZ);
            }

            {
                this.LIZ = str;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1992807kZ)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C1992807kZ) obj).LIZ}, new Object[]{this.LIZ});
            }
        };
        LIZIZ = new Object(str) { // from class: X.07kZ
            public final String LIZ;

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("OpaqueKey:%s", this.LIZ);
            }

            {
                this.LIZ = str;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1992807kZ)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C1992807kZ) obj).LIZ}, new Object[]{this.LIZ});
            }
        };
        final String str2 = "compositionLocalMap";
        LIZJ = new Object(str2) { // from class: X.07kZ
            public final String LIZ;

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("OpaqueKey:%s", this.LIZ);
            }

            {
                this.LIZ = str2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1992807kZ)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C1992807kZ) obj).LIZ}, new Object[]{this.LIZ});
            }
        };
        final String str3 = "providers";
        LIZLLL = new Object(str3) { // from class: X.07kZ
            public final String LIZ;

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("OpaqueKey:%s", this.LIZ);
            }

            {
                this.LIZ = str3;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1992807kZ)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C1992807kZ) obj).LIZ}, new Object[]{this.LIZ});
            }
        };
        final String str4 = "reference";
        LJ = new Object(str4) { // from class: X.07kZ
            public final String LIZ;

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("OpaqueKey:%s", this.LIZ);
            }

            {
                this.LIZ = str4;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1992807kZ)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C1992807kZ) obj).LIZ}, new Object[]{this.LIZ});
            }
        };
    }

    public static final void LJII(boolean z) {
        if (z) {
            return;
        }
        "Check failed".toString();
        LIZIZ("Check failed");
        throw null;
    }

    public static final void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (");
        sb.append(str);
        sb.append("). Please report to Google or use https://goo.gle/compose-feedback");
        throw new ComposeRuntimeError(StringBuilderCache.release(sb));
    }

    public static final int LIZLLL(int i, List list) {
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            int iCompare = Intrinsics.compare(((C1IPK) arrayList.get(i3)).LIZIZ, i);
            if (iCompare < 0) {
                i2 = i3 + 1;
            } else if (iCompare > 0) {
                size = i3 - 1;
            } else {
                return i3;
            }
        }
        return -(i2 + 1);
    }

    public static final void LIZJ(C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
        int i = c2386701IOj.LJIIZILJ;
        int i2 = c2386701IOj.LJIJ;
        while (i < i2) {
            Object objLJJ = c2386701IOj.LJJ(i);
            if (objLJJ instanceof InterfaceC2386321IMx) {
                c2386301IMv.LIZ((InterfaceC2386321IMx) objLJJ);
            }
            int iLJJIJIIJI = c2386701IOj.LJJIJIIJI(c2386701IOj.LJIIL(i), c2386701IOj.LIZIZ);
            int i3 = i + 1;
            int iLJ = c2386701IOj.LJ(c2386701IOj.LJIIL(i3), c2386701IOj.LIZIZ);
            for (int i4 = iLJJIJIIJI; i4 < iLJ; i4++) {
                int i5 = i4 - iLJJIJIIJI;
                Object obj = c2386701IOj.LIZJ[c2386701IOj.LJFF(i4)];
                if (obj instanceof C1IPT) {
                    InterfaceC2386311IMw interfaceC2386311IMw = ((C1IPT) obj).LIZ;
                    if (!(interfaceC2386311IMw instanceof C1IPX)) {
                        LJFF(c2386701IOj, i, i5, obj);
                        c2386301IMv.LJ(interfaceC2386311IMw);
                    }
                } else if (obj instanceof C1IOV) {
                    LJFF(c2386701IOj, i, i5, obj);
                    C1IOV c1iov = (C1IOV) obj;
                    C1IOY c1ioy = c1iov.LIZIZ;
                    if (c1ioy != null) {
                        c1ioy.LJIILL();
                    }
                    c1iov.LIZIZ = null;
                    c1iov.LJFF = null;
                    c1iov.LJI = null;
                }
            }
            i = i3;
        }
    }

    public static final void LJ(C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
        int iLJ = c2386701IOj.LJ(c2386701IOj.LJIIL(c2386701IOj.LJIIZILJ), c2386701IOj.LIZIZ);
        int[] iArr = c2386701IOj.LIZIZ;
        int i = c2386701IOj.LJIIZILJ;
        C1IOT c1iot = new C1IOT(iLJ, c2386701IOj.LJ(c2386701IOj.LJIIL(i + c2386701IOj.LJIILIIL(i)), iArr), c2386701IOj);
        while (c1iot.hasNext()) {
            Object next = c1iot.next();
            if (next instanceof InterfaceC2386321IMx) {
                c2386301IMv.LJFF((InterfaceC2386321IMx) next);
            }
            if (next instanceof C1IPT) {
                c2386301IMv.LJ(((C1IPT) next).LIZ);
            }
            if (next instanceof C1IOV) {
                C1IOV c1iov = (C1IOV) next;
                C1IOY c1ioy = c1iov.LIZIZ;
                if (c1ioy != null) {
                    c1ioy.LJIILL();
                }
                c1iov.LIZIZ = null;
                c1iov.LJFF = null;
                c1iov.LJI = null;
            }
        }
        c2386701IOj.LJJIII();
    }

    public static final void LIZ(C2386681IOh c2386681IOh, List<Object> list, int i) {
        if (c2386681IOh.LJIIIIZZ(i)) {
            ((ArrayList) list).add(c2386681IOh.LJIIJ(i));
            return;
        }
        int iLJII = i + 1;
        int iLJII2 = i + c2386681IOh.LJII(i);
        while (iLJII < iLJII2) {
            LIZ(c2386681IOh, list, iLJII);
            iLJII += c2386681IOh.LJII(iLJII);
        }
    }

    public static final void LJI(int i, int i2, List list) {
        int iLIZLLL = LIZLLL(i, list);
        if (iLIZLLL < 0) {
            iLIZLLL = -(iLIZLLL + 1);
        }
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (iLIZLLL < arrayList.size() && ((C1IPK) arrayList.get(iLIZLLL)).LIZIZ < i2) {
                arrayList.remove(iLIZLLL);
            } else {
                return;
            }
        }
    }

    public static final void LJFF(C2386701IOj c2386701IOj, int i, int i2, Object obj) {
        C0F5S.LIZ.getClass();
        if (obj == c2386701IOj.LJJIIZ(i, i2, C0F5X.LIZIZ)) {
            return;
        }
        "Slot table is out of sync".toString();
        LIZIZ("Slot table is out of sync");
        throw null;
    }
}
