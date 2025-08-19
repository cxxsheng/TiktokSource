package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03TA, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03TA {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("action_mask")
    public final List<C03TD> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C03TA) {
            return CheckNpe.checkEqual(((C03TA) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SequenceMobGenInfoProviderConfigData:%s,%s", LIZIZ());
    }

    public final List<C03TD> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C03TA() {
        this("", CollectionsKt__CollectionsKt.emptyList());
    }

    public C03TA(String providerName, List<C03TD> list) {
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = providerName;
        this.LIZIZ = list;
    }
}
