package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2063007vt {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("review_fp_list")
    public final List<String> LIZIZ;

    @SerializedName("block_config")
    public final Map<String, List<String>> LIZJ;

    @SerializedName("report_sample")
    public final int LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2063007vt) {
            return CheckNpe.checkEqual(((C2063007vt) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FileProviderGovernSettings$FileProviderGovernConfig:%s,%s,%s,%s", LIZJ());
    }

    public final Map<String, List<String>> LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final List<String> LJ() {
        return this.LIZIZ;
    }

    public C2063007vt() {
        this(false, CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), 100);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2063007vt(boolean z, List<String> review_fp_list, Map<String, ? extends List<String>> block_config, int i) {
        Intrinsics.checkNotNullParameter(review_fp_list, "review_fp_list");
        Intrinsics.checkNotNullParameter(block_config, "block_config");
        this.LIZ = z;
        this.LIZIZ = review_fp_list;
        this.LIZJ = block_config;
        this.LIZLLL = i;
    }
}
