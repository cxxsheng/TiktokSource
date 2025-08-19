package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pD5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507000pD5 {
    public final String LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;

    public final C1506930pCy LIZ() {
        return new C1506930pCy(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ);
    }

    public C1507000pD5(String status, String socketTaskID) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(socketTaskID, "socketTaskID");
        this.LIZ = status;
        this.LIZIZ = socketTaskID;
        this.LIZJ = "unknow error";
    }
}
