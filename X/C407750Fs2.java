package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fs2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407750Fs2 {

    @SerializedName("biz_list")
    public final List<String> LIZ;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C407750Fs2() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EditKitOperationTransferBizListData:%s", this.LIZ);
    }

    public C407750Fs2(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407750Fs2)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C407750Fs2) obj).LIZ}, new Object[]{this.LIZ});
    }
}
