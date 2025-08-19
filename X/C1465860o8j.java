package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o8j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465860o8j {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final boolean LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public C1465860o8j(int i, long j, String appVersion, String appdId, String schema, String name, String sourceType, String iconUrl, boolean z) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(appdId, "appdId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        this.LIZ = j;
        this.LIZIZ = appVersion;
        this.LIZJ = appdId;
        this.LIZLLL = schema;
        this.LJ = name;
        this.LJFF = i;
        this.LJI = z;
        this.LJII = sourceType;
        this.LJIIIIZZ = iconUrl;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1465860o8j(long j, String str, String str2, String str3, String str4, int i, boolean z, String str5, String str6, int i2) {
        String str7 = str5;
        int i3 = i;
        String str8 = str3;
        String str9 = str2;
        String str10 = str;
        String str11 = str4;
        long j2 = (i2 & 1) != 0 ? 0L : j;
        str10 = (i2 & 2) != 0 ? "" : str10;
        str9 = (i2 & 4) != 0 ? "" : str9;
        str8 = (i2 & 8) != 0 ? "" : str8;
        str11 = (i2 & 16) != 0 ? "" : str11;
        this((i2 & 32) != 0 ? 0 : i3, j2, str10, str9, str8, str11, (i2 & 128) != 0 ? "collection" : str7, (i2 & 256) == 0 ? str6 : "", (i2 & 64) == 0 ? z : false);
    }
}
