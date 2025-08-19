package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EFk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2282451EFk {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public int LJ;
    public double LJFF;
    public double LJI;

    public C2282451EFk() {
        this(0);
    }

    public /* synthetic */ C2282451EFk(int i) {
        this("", "", "", 0L, 0, 0.0d, 0.0d);
    }

    public C2282451EFk(String city, String streetId, String streetName, long j, int i, double d, double d2) {
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(streetId, "streetId");
        Intrinsics.checkNotNullParameter(streetName, "streetName");
        this.LIZ = city;
        this.LIZIZ = streetId;
        this.LIZJ = streetName;
        this.LIZLLL = j;
        this.LJ = i;
        this.LJFF = d;
        this.LJI = d2;
    }
}
