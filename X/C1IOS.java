package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.1IOS, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IOS implements Iterable<Object>, KMappedMarker {
    public int b;
    public int d;
    public int e;
    public boolean f;
    public int g;
    public HashMap<C1GOJ, C1GVF> i;
    public int[] a = new int[0];
    public Object[] c = new Object[0];
    public ArrayList<C1GOJ> h = new ArrayList<>();

    @Override // java.lang.Iterable
    public final Iterator<Object> iterator() {
        return new C1IOQ(0, this.b, this);
    }

    public final C2386681IOh LIZLLL() {
        if (!this.f) {
            this.e++;
            return new C2386681IOh(this);
        }
        "Cannot read while a writer is pending".toString();
        throw new IllegalStateException("Cannot read while a writer is pending");
    }

    public final C2386701IOj LJ() {
        if (!this.f) {
            if (this.e <= 0) {
                this.f = true;
                this.g++;
                return new C2386701IOj(this);
            }
            "Cannot start a writer when a reader is pending".toString();
            C2386691IOi.LIZIZ("Cannot start a writer when a reader is pending");
            throw null;
        }
        "Cannot start a writer when another writer is pending".toString();
        C2386691IOi.LIZIZ("Cannot start a writer when another writer is pending");
        throw null;
    }

    public final boolean LJI(C1GOJ c1goj) {
        int iLJI;
        int i = c1goj.LIZ;
        if (i != Integer.MIN_VALUE && (iLJI = C2386821IOv.LJI(this.h, i, this.b)) >= 0 && Intrinsics.areEqual(this.h.get(iLJI), c1goj)) {
            return true;
        }
        return false;
    }

    public final int LIZ(C1GOJ c1goj) {
        if (!this.f) {
            int i = c1goj.LIZ;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            "Anchor refers to a group that was removed".toString();
            throw new IllegalArgumentException("Anchor refers to a group that was removed");
        }
        "Use active SlotWriter to determine anchor location instead".toString();
        C2386691IOi.LIZIZ("Use active SlotWriter to determine anchor location instead");
        throw null;
    }
}
