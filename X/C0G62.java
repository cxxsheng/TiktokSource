package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G62, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G62 {
    public final String LIZ;
    public final Class<?> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0G62) {
            return CheckNpe.checkEqual(((C0G62) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DataSessionPool$SessionReference:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('_');
        sb.append(this.LIZIZ.getCanonicalName());
        return StringBuilderCache.release(sb);
    }

    public C0G62(String sessionId, Class<?> type) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = sessionId;
        this.LIZIZ = type;
    }
}
