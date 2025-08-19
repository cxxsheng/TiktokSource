package X;

import com.ss.android.ugc.aweme.homepage.tab.mob.Entrance;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1INm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2386471INm {
    public final Entrance LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2386471INm) {
            return CheckNpe.checkEqual(((C2386471INm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomePageEntranceTimeEvent:%s,%s,%s", LIZ());
    }

    public C2386471INm(Entrance entrance, String tabId, long j) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.LIZ = entrance;
        this.LIZIZ = tabId;
        this.LIZJ = j;
    }
}
