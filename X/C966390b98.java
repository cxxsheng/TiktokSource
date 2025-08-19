package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b98, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966390b98 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enable_all_label")
    public final boolean LIZIZ;

    @SerializedName("enable_labels")
    public final List<String> LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C966390b98) {
            return CheckNpe.checkEqual(((C966390b98) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ZAIDConfigModel:%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public C966390b98() {
        this(false, false, CollectionsKt__CollectionsKt.emptyList());
    }

    public C966390b98(boolean z, boolean z2, List<String> enableLabels) {
        Intrinsics.checkNotNullParameter(enableLabels, "enableLabels");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = enableLabels;
    }
}
