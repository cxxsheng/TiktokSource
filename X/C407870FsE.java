package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FsE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407870FsE {
    public List<C08P2> LIZ;
    public boolean LIZIZ;
    public long LIZJ;

    public C407870FsE() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C407870FsE) {
            return CheckNpe.checkEqual(((C407870FsE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowingGroupSystemListPayload:%s,%s,%s", LIZ());
    }

    public C407870FsE(Object obj) {
        List<C08P2> list = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
        this.LIZIZ = false;
        this.LIZJ = 0L;
    }
}
