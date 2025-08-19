package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Gc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C346701Gc {

    @SerializedName("rule_index")
    public int LIZ;

    @SerializedName("select_gift_ids")
    public List<Integer> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C346701Gc) {
            return CheckNpe.checkEqual(((C346701Gc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CounterSetting:%s,%s", LIZ());
    }

    public C346701Gc() {
        this(1, CollectionsKt__CollectionsKt.emptyList());
    }

    public C346701Gc(int i, List<Integer> selectGiftIds) {
        Intrinsics.checkNotNullParameter(selectGiftIds, "selectGiftIds");
        this.LIZ = i;
        this.LIZIZ = selectGiftIds;
    }
}
