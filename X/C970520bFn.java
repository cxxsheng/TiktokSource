package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970520bFn {
    public final Map<String, Object> LIZ;
    public final Map<String, Object> LIZIZ;

    public C970520bFn() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C970520bFn) {
            return CheckNpe.checkEqual(((C970520bFn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SourceTraceData:%s,%s", LIZ());
    }

    public /* synthetic */ C970520bFn(int i) {
        this(new LinkedHashMap(), new LinkedHashMap());
    }

    public C970520bFn(Map<String, Object> sourceParams, Map<String, Object> normalParams) {
        Intrinsics.checkNotNullParameter(sourceParams, "sourceParams");
        Intrinsics.checkNotNullParameter(normalParams, "normalParams");
        this.LIZ = sourceParams;
        this.LIZIZ = normalParams;
    }
}
