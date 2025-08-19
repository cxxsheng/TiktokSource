package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AnZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194301AnZ {
    public final List<C2195261Ap7> LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public /* synthetic */ C2194301AnZ() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2194301AnZ) {
            return CheckNpe.checkEqual(((C2194301AnZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MusicCardPlaylistItemData:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2194301AnZ(List<? extends C2195261Ap7> dataList, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.LIZ = dataList;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
