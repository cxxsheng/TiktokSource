package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dsm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1071570dsm {
    public final C1068860doP LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public C1071570dsm(C1068860doP pageData, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        this.LIZ = pageData;
        if (i != 1 && i != 2) {
            z = false;
        } else {
            z = true;
        }
        this.LIZIZ = z;
        this.LIZJ = i == 2;
    }
}
