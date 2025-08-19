package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUE, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UUE {

    @SerializedName("enable_live_consult")
    public final boolean LIZ;

    @SerializedName("enable_company_chat")
    public final boolean LIZIZ;

    @SerializedName("enable_self_company")
    public final boolean LIZJ;

    @SerializedName("enable_group_types")
    public final List<Integer> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UUE)) {
            return false;
        }
        C0UUE c0uue = (C0UUE) obj;
        return this.LIZ == c0uue.LIZ && this.LIZIZ == c0uue.LIZIZ && this.LIZJ == c0uue.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0uue.LIZLLL);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        List<Integer> list = this.LIZLLL;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportTypeConfig(enableLiveConsult=");
        sb.append(this.LIZ);
        sb.append(", enableCompanyChat=");
        sb.append(this.LIZIZ);
        sb.append(", enableSelfCompany=");
        sb.append(this.LIZJ);
        sb.append(", enableGroupTypes=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public C0UUE() {
        this(false, false, false, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1, 3, 4, 7, 8, 9, 10, 11, 12, 14, 15, 16, 17, 21}));
    }

    public C0UUE(boolean z, boolean z2, boolean z3, List<Integer> list) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = list;
    }
}
