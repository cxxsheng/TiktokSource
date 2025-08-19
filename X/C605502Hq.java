package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Hq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C605502Hq {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("white_list")
    public final List<String> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C605502Hq) {
            return CheckNpe.checkEqual(((C605502Hq) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MigrationToUniformStyle:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C605502Hq() {
        this(false, CollectionsKt__CollectionsKt.emptyList());
    }

    public C605502Hq(boolean z, List<String> whiteList) {
        Intrinsics.checkNotNullParameter(whiteList, "whiteList");
        this.LIZ = z;
        this.LIZIZ = whiteList;
    }
}
