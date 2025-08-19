package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C491001ov {

    @SerializedName("configs")
    public final List<C2014807o7> LIZ;

    public final List<C2014807o7> LIZ() {
        return this.LIZ;
    }

    public C491001ov() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CertFaceCycleUiConfig:%s", this.LIZ);
    }

    public C491001ov(List<C2014807o7> configs) {
        Intrinsics.checkNotNullParameter(configs, "configs");
        this.LIZ = configs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C491001ov)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C491001ov) obj).LIZ}, new Object[]{this.LIZ});
    }
}
