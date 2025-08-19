package X;

import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NPp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC597700NPp {
    public final String LIZ;
    public final long LIZIZ;

    public Map<String, Object> LIZ() {
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, Object> LIZIZ() {
        return MapsKt__MapsKt.emptyMap();
    }

    public AbstractC597700NPp(String desc) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.LIZ = desc;
        this.LIZIZ = jCurrentTimeMillis;
    }
}
