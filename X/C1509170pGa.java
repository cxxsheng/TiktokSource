package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1509170pGa {
    public final String LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;

    public final C1509150pGY LIZ() {
        return new C1509150pGY(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ);
    }

    public C1509170pGa(String status, String socketTaskID) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(socketTaskID, "socketTaskID");
        this.LIZ = status;
        this.LIZIZ = socketTaskID;
        this.LIZJ = "unknow error";
    }
}
