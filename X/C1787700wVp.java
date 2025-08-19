package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wVp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1787700wVp implements InterfaceC348701Gw {
    public static final /* synthetic */ int LJII = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public long LIZLLL;
    public int LJ;
    public final int LJFF;
    public final String LJI;

    public C1787700wVp() {
        this(0, NitaOptAB.OPEN_ALL);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1787700wVp) {
            return CheckNpe.checkEqual(((C1787700wVp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PzComponentEntity:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1787700wVp(int i, int i2) {
        String str;
        String str2;
        int i3 = i;
        if ((i2 & 1) != 0) {
            str = "DEFAULT_COMPONENT_ID";
        } else {
            str = null;
        }
        if ((i2 & 2) != 0) {
            str2 = "DEFAULT_UID";
        } else {
            str2 = null;
        }
        this((i2 & 16) != 0 ? 0 : i3, str, 0L, str2, 0L, 0, (i2 & 64) != 0 ? "homepage" : null);
    }

    public C1787700wVp(int i, String componentId, long j, String uid, long j2, int i2, String domain) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(domain, "domain");
        this.LIZ = componentId;
        this.LIZIZ = uid;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = domain;
    }
}
