package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pgb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C655460Pgb {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;
    public final String LJII;

    public C655460Pgb(int i, long j, String jsonExtra, String fullLocalPath, String accompanimentTrackLocalPath, String midiLocalPath, String lrcLocalPath, String coverUrl) {
        Intrinsics.checkNotNullParameter(jsonExtra, "jsonExtra");
        Intrinsics.checkNotNullParameter(fullLocalPath, "fullLocalPath");
        Intrinsics.checkNotNullParameter(accompanimentTrackLocalPath, "accompanimentTrackLocalPath");
        Intrinsics.checkNotNullParameter(midiLocalPath, "midiLocalPath");
        Intrinsics.checkNotNullParameter(lrcLocalPath, "lrcLocalPath");
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        this.LIZ = j;
        this.LIZIZ = jsonExtra;
        this.LIZJ = fullLocalPath;
        this.LIZLLL = accompanimentTrackLocalPath;
        this.LJ = midiLocalPath;
        this.LJFF = lrcLocalPath;
        this.LJI = i;
        this.LJII = coverUrl;
    }
}
