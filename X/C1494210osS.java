package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0osS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1494210osS {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("priority_urls")
    public List<String> LIZIZ = new ArrayList();

    @SerializedName("normal_urls")
    public List<String> LIZJ = new ArrayList();

    public final void LJ() {
        this.LIZ = false;
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public final void LIZLLL(C1494210osS other) {
        Intrinsics.checkNotNullParameter(other, "other");
        this.LIZ = other.LIZ;
        if (other.LIZ) {
            List<String> list = this.LIZIZ;
            if (list != null) {
                List<String> listEmptyList = other.LIZIZ;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                list.addAll(listEmptyList);
            }
            List<String> list2 = this.LIZJ;
            if (list2 != null) {
                List<String> listEmptyList2 = other.LIZJ;
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                list2.addAll(listEmptyList2);
            }
        }
    }
}
