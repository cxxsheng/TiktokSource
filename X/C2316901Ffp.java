package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ffp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2316901Ffp {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final int LJI;
    public final boolean LJII;

    public C2316901Ffp(String topAccessKey, String topSecretKey, String topSessionToken, String spaceName, String uploadDomain) {
        Intrinsics.checkNotNullParameter(topAccessKey, "topAccessKey");
        Intrinsics.checkNotNullParameter(topSecretKey, "topSecretKey");
        Intrinsics.checkNotNullParameter(topSessionToken, "topSessionToken");
        Intrinsics.checkNotNullParameter(spaceName, "spaceName");
        Intrinsics.checkNotNullParameter(uploadDomain, "uploadDomain");
        this.LIZ = topAccessKey;
        this.LIZIZ = topSecretKey;
        this.LIZJ = topSessionToken;
        this.LIZLLL = spaceName;
        this.LJ = uploadDomain;
        this.LJFF = 1;
        this.LJI = 0;
        this.LJII = true;
    }
}
