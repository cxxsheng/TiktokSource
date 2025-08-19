package X;

import com.bytedance.android.harmony.channel.js.model.MessageAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@JsonAdapter(MessageAdapter.class)
/* renamed from: X.17go, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21136717go {

    @SerializedName("operations")
    public List<? extends AbstractC21138917hA> LIZ = CollectionsKt__CollectionsKt.emptyList();

    public final List<AbstractC21138917hA> LIZ() {
        return this.LIZ;
    }

    public final void LIZIZ(List<? extends AbstractC21138917hA> list) {
        this.LIZ = list;
    }
}
