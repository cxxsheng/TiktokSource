package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0qIu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1549050qIu {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL = "";

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1549050qIu) {
            return CheckNpe.checkEqual(((C1549050qIu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContainerError:%s,%s,%s,%s", LIZ());
    }

    public final C1549040qIt LIZIZ() {
        Map<String, Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("container_load_error_code", Integer.valueOf(this.LIZ)), TuplesKt.to("container_load_error_msg", this.LIZIZ));
        C1549040qIt c1549040qIt = new C1549040qIt(new ArrayList());
        if (mapMapOf != null) {
            c1549040qIt.LIZ.add(mapMapOf);
        }
        return c1549040qIt;
    }

    public C1549050qIu(int i, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
