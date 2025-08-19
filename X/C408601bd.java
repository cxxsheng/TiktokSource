package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01bd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C408601bd<T> {

    @SerializedName("mock_list_data")
    public final List<T> LIZ;

    public final List<T> LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MockListDataParamsBean:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C408601bd(List<? extends T> mockListData) {
        Intrinsics.checkNotNullParameter(mockListData, "mockListData");
        this.LIZ = mockListData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408601bd)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C408601bd) obj).LIZ}, new Object[]{this.LIZ});
    }
}
