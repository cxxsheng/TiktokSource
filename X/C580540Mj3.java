package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mj3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580540Mj3 {

    @SerializedName("ladder_frequency")
    public List<C580550Mj4> LIZ = CollectionsKt__CollectionsKt.emptyList();

    public final List<C580550Mj4> LIZ() {
        return this.LIZ;
    }

    public final void LIZIZ(List<C580550Mj4> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZ = list;
    }
}
