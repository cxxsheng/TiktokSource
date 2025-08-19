package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nfj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447880nfj {

    @SerializedName("has_change_resolution")
    public boolean LIZIZ;

    @SerializedName("resolution_list")
    public List<C0ACJ> LIZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("current_resolution_key")
    public String LIZJ = "";

    public final String LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C0ACJ> LIZJ() {
        return this.LIZ;
    }

    public final void LJ(boolean z) {
        this.LIZIZ = z;
    }

    public final void LIZLLL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    public final void LJFF(List<C0ACJ> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZ = list;
    }
}
