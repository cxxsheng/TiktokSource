package X;

import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12ml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19899612ml {
    public final String LIZ;
    public final JsonObject LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19899612ml) {
            return CheckNpe.checkEqual(((C19899612ml) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IPDetailPageCacheManager$CacheItem:%s,%s,%s", LIZ());
    }

    public C19899612ml(String awemeId, JsonObject data) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = awemeId;
        this.LIZIZ = data;
        this.LIZJ = jCurrentTimeMillis;
    }
}
