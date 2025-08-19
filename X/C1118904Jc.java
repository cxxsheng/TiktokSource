package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Jc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1118904Jc {
    public final C078C LIZ;
    public String LIZIZ;

    public final boolean LIZIZ() {
        C078C c078c = this.LIZ;
        if (c078c == null || !c078c.Yb()) {
            return false;
        }
        return true;
    }

    public final boolean LIZJ() {
        C078C c078c = this.LIZ;
        if (c078c != null) {
            return c078c.ac();
        }
        return true;
    }

    public final void LIZLLL() {
        if (!LIZIZ()) {
            return;
        }
        if (Intrinsics.areEqual(this.LIZIZ, "start") || Intrinsics.areEqual(this.LIZIZ, "part_finish")) {
            this.LIZIZ = "init";
        }
    }

    public final boolean LIZ() {
        if (!LIZIZ() || !LIZJ() || Intrinsics.areEqual(this.LIZIZ, "start") || Intrinsics.areEqual(this.LIZIZ, "part_finish")) {
            return true;
        }
        return false;
    }

    public C1118904Jc(C078C externalConfigJudger) {
        Intrinsics.checkNotNullParameter(externalConfigJudger, "externalConfigJudger");
        this.LIZ = externalConfigJudger;
        this.LIZIZ = "init";
    }
}
