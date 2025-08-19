package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GSS, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GSS {

    @SerializedName("add_portrait_confirm_times")
    public final int LIZ;

    @SerializedName("show_portrait_manager_entry_effect_block_list")
    public final List<String> LIZIZ;

    public final int LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C0GSS() {
        this(3, CollectionsKt__CollectionsKt.emptyList());
    }

    public C0GSS(int i, List<String> effectBlockList) {
        Intrinsics.checkNotNullParameter(effectBlockList, "effectBlockList");
        this.LIZ = i;
        this.LIZIZ = effectBlockList;
    }
}
