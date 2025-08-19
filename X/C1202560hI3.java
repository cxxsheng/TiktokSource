package X;

import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hI3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202560hI3 {
    public final EnterMobParams LIZ;
    public final C1202540hI1 LIZIZ;
    public final C1202610hI8 LIZJ;
    public final C1203920hKF LIZLLL;
    public final C1202690hIG LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1202560hI3) {
            return CheckNpe.checkEqual(((C1202560hI3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchAiPageConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C1202560hI3(EnterMobParams enterMobParams, C1202540hI1 enterParams, C1202610hI8 enterConfig, C1203920hKF searchMaskParams, C1202690hIG searchVideoParams) {
        Intrinsics.checkNotNullParameter(enterMobParams, "enterMobParams");
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        Intrinsics.checkNotNullParameter(enterConfig, "enterConfig");
        Intrinsics.checkNotNullParameter(searchMaskParams, "searchMaskParams");
        Intrinsics.checkNotNullParameter(searchVideoParams, "searchVideoParams");
        this.LIZ = enterMobParams;
        this.LIZIZ = enterParams;
        this.LIZJ = enterConfig;
        this.LIZLLL = searchMaskParams;
        this.LJ = searchVideoParams;
    }
}
