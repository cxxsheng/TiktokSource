package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14vv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20466014vv {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final JSONObject LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20466014vv) {
            return CheckNpe.checkEqual(((C20466014vv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Data:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20466014vv() {
        this("", "", 0L, 0L, -1L, null);
    }

    public C20466014vv(String bizLine, String action, long j, long j2, long j3, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(bizLine, "bizLine");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = bizLine;
        this.LIZIZ = action;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = jSONObject;
    }
}
