package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nx1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458600nx1 {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final Map<String, String> LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1458600nx1) {
            return CheckNpe.checkEqual(((C1458600nx1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PrivacyRemoteData:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1458600nx1(String eventType, String step, int i, String statusMsg, String biz, String sense, String type, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(sense, "sense");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = eventType;
        this.LIZIZ = step;
        this.LIZJ = i;
        this.LIZLLL = statusMsg;
        this.LJ = biz;
        this.LJFF = sense;
        this.LJI = type;
        this.LJII = params;
    }
}
