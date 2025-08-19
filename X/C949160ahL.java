package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ahL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C949160ahL {
    public final C948750agg LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Long LJFF;
    public final String LJI;
    public final Boolean LJII;

    public C949160ahL(C948750agg data, boolean z, int i, String str, String str2, Long l, String str3, Boolean bool) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = l;
        this.LJI = str3;
        this.LJII = bool;
    }

    public /* synthetic */ C949160ahL(C948750agg c948750agg, boolean z, int i, String str, String str2, Long l, Boolean bool, int i2) {
        this(c948750agg, z, i, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : l, (String) null, (i2 & 128) != 0 ? null : bool);
    }
}
