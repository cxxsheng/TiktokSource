package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UeQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781510UeQ {
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C781510UeQ) {
            return CheckNpe.checkEqual(((C781510UeQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OptStrategyPreCacheModel:%s,%s,%s", LIZ());
    }

    public C781510UeQ(String page, String name, List<String> strategy) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.LIZ = page;
        this.LIZIZ = name;
        this.LIZJ = strategy;
    }
}
