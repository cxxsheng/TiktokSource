package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Udr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781160Udr {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("delay")
    public final long LIZIZ;

    @SerializedName("type_list")
    public final List<String> LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C781160Udr) {
            return CheckNpe.checkEqual(((C781160Udr) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PadReplaceUnreadConfig:%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZJ;
    }

    public C781160Udr() {
        this(false, 30000L, CollectionsKt__CollectionsKt.emptyList());
    }

    public C781160Udr(boolean z, long j, List<String> typeList) {
        Intrinsics.checkNotNullParameter(typeList, "typeList");
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = typeList;
    }
}
