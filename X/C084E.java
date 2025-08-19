package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.084E, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C084E {

    @SerializedName("poi_craftsman_redirect_enabled")
    public final Boolean LIZ;

    @SerializedName("poi_craftsman_redirect_play_type_list")
    public final ArrayList<String> LIZIZ;

    @SerializedName("poi_craftsman_show_dialog_play_type_list")
    public final ArrayList<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C084E)) {
            return false;
        }
        C084E c084e = (C084E) obj;
        return Intrinsics.areEqual(this.LIZ, c084e.LIZ) && Intrinsics.areEqual(this.LIZIZ, c084e.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c084e.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        ArrayList<String> arrayList = this.LIZIZ;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<String> arrayList2 = this.LIZJ;
        return iHashCode2 + (arrayList2 != null ? arrayList2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CraftsmanConfig(isOpen=");
        sb.append(this.LIZ);
        sb.append(", redirectPlayTypeList=");
        sb.append(this.LIZIZ);
        sb.append(", showDialogPlayTypeList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<String> LIZ() {
        return this.LIZIZ;
    }

    public final ArrayList<String> LIZIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZJ() {
        return this.LIZ;
    }

    public C084E() {
        this(Boolean.FALSE, CollectionsKt__CollectionsKt.arrayListOf("scan_craftsman_identity_code", "scan_craftsman_transaction_code"), CollectionsKt__CollectionsKt.arrayListOf("scan_craftsman_identity_code", "scan_craftsman_transaction_code"));
    }

    public C084E(Boolean bool, ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        this.LIZ = bool;
        this.LIZIZ = arrayList;
        this.LIZJ = arrayList2;
    }
}
