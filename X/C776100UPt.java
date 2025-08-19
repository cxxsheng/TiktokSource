package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UPt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776100UPt {
    public final List<String> LIZ;
    public final List<Integer> LIZIZ;

    public C776100UPt() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776100UPt) {
            return CheckNpe.checkEqual(((C776100UPt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Config:%s,%s", LIZ());
    }

    public C776100UPt(Object obj) {
        List<String> blockDevices = CollectionsKt__CollectionsKt.emptyList();
        List<Integer> blockedApis = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(blockDevices, "blockDevices");
        Intrinsics.checkNotNullParameter(blockedApis, "blockedApis");
        this.LIZ = blockDevices;
        this.LIZIZ = blockedApis;
    }
}
