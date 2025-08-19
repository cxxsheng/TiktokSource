package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Fi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21040717Fi {

    @SerializedName("router_rules")
    public List<C21040817Fj> LIZ = CollectionsKt__CollectionsKt.emptyList();

    public final List<C21040817Fj> LIZ() {
        return this.LIZ;
    }

    public final void LIZIZ(List<C21040817Fj> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZ = list;
    }
}
