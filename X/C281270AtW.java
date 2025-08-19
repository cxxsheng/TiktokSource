package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AtW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281270AtW {

    @SerializedName("source_list")
    public final List<C14IG> LIZ;

    public final List<C14IG> LIZ() {
        return this.LIZ;
    }

    public C281270AtW() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MLLocalForceInsertSourceWhiteList:%s", this.LIZ);
    }

    public C281270AtW(List<C14IG> sourceList) {
        Intrinsics.checkNotNullParameter(sourceList, "sourceList");
        this.LIZ = sourceList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C281270AtW)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C281270AtW) obj).LIZ}, new Object[]{this.LIZ});
    }
}
