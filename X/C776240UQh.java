package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UQh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776240UQh {

    @SerializedName("app_id_list")
    public final List<String> LIZ;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C776240UQh() {
        this(CollectionsKt__CollectionsJVMKt.listOf("5fdb0a4d615b6800a8fda7a7"));
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SettingsAudioRouteAppIdBlock$BlockConfig:%s", this.LIZ);
    }

    public C776240UQh(List<String> appIdList) {
        Intrinsics.checkNotNullParameter(appIdList, "appIdList");
        this.LIZ = appIdList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C776240UQh)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C776240UQh) obj).LIZ}, new Object[]{this.LIZ});
    }
}
