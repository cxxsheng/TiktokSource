package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0FuV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409280FuV {
    public final String LIZ;
    public volatile int LIZIZ = 1;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C409280FuV) {
            return CheckNpe.checkEqual(((C409280FuV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FullPathParams:%s,%s,%s", LIZ());
    }

    public final Map<String, Object> LIZIZ() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("session_id", this.LIZ), TuplesKt.to("index", Integer.valueOf(this.LIZIZ)), TuplesKt.to("global_task_id", this.LIZJ));
    }

    public C409280FuV(String str, String str2) {
        this.LIZ = str;
        this.LIZJ = str2;
    }
}
