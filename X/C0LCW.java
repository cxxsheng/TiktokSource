package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0LCW, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LCW {

    @SerializedName("instance_sticker_add_type")
    public final String LIZ = "first";

    @SerializedName("support_global_sticker")
    public final List<String> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf("quick_flash");

    @SerializedName("support_instance_sticker")
    public final List<String> LIZJ = CollectionsKt__CollectionsKt.mutableListOf("hashtag", "poi", "mention", "custom");

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }
}
