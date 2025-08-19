package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Na, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1893507Na {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1893507Na(long j, String str, String str2, boolean z, String str3, int i) {
        String str4;
        boolean z2 = z;
        if ((i & 8) != 0) {
            str4 = "";
        } else {
            str4 = null;
        }
        this(j, str, str2, str4, (i & 16) == 0 ? str3 : null, (i & 32) != 0 ? false : z2);
    }

    public C1893507Na(long j, String ticketOwnerId, String jumpUrl, String ticketTypeStr, String str, boolean z) {
        Intrinsics.checkNotNullParameter(ticketOwnerId, "ticketOwnerId");
        Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
        Intrinsics.checkNotNullParameter(ticketTypeStr, "ticketTypeStr");
        this.LIZ = j;
        this.LIZIZ = ticketOwnerId;
        this.LIZJ = jumpUrl;
        this.LIZLLL = str;
        this.LJ = z;
    }
}
