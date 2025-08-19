package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BQj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208861BQj {

    @SerializedName("tab_list")
    public final List<C2208841BQh> LIZ;

    @SerializedName("side_bar")
    public final C2208851BQi LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2208861BQj) {
            return CheckNpe.checkEqual(((C2208861BQj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MPFFragmentRecyclePitayaComponent$HomePageTabAndSideBarStatus:%s,%s", LIZ());
    }

    public C2208861BQj() {
        this(CollectionsKt__CollectionsKt.emptyList(), new C2208851BQi(null, null));
    }

    public C2208861BQj(List<C2208841BQh> tabStatusList, C2208851BQi sideBar) {
        Intrinsics.checkNotNullParameter(tabStatusList, "tabStatusList");
        Intrinsics.checkNotNullParameter(sideBar, "sideBar");
        this.LIZ = tabStatusList;
        this.LIZIZ = sideBar;
    }
}
