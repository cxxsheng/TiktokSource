package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HpZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457180HpZ {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("file_list")
    public final List<String> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C457180HpZ) {
            return CheckNpe.checkEqual(((C457180HpZ) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SnapBoostPreloadConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C457180HpZ() {
        this(false, CollectionsKt__CollectionsKt.emptyList());
    }

    public C457180HpZ(boolean z, List<String> fileList) {
        Intrinsics.checkNotNullParameter(fileList, "fileList");
        this.LIZ = z;
        this.LIZIZ = fileList;
    }
}
