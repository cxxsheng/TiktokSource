package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FlP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C403640FlP {
    public final List<C496640JSx> LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C403640FlP) {
            return CheckNpe.checkEqual(((C403640FlP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreloadDataListBean:%s,%s", LIZ());
    }

    public C403640FlP(List<C496640JSx> preloadDataList, String version) {
        Intrinsics.checkNotNullParameter(preloadDataList, "preloadDataList");
        Intrinsics.checkNotNullParameter(version, "version");
        this.LIZ = preloadDataList;
        this.LIZIZ = version;
    }
}
