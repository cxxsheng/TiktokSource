package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;

/* renamed from: X.0Flr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C403920Flr {
    public final String LIZ = "https://aweme.snssdk.com/passport/device/link/";
    public final List<Pair<String, String>> LIZIZ;
    public final Map<String, String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C403920Flr) {
            return CheckNpe.checkEqual(((C403920Flr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RequestBundle:%s,%s,%s", LIZ());
    }

    public C403920Flr(List list, Map map) {
        this.LIZIZ = list;
        this.LIZJ = map;
    }
}
