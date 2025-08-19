package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0tHL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1663400tHL {

    @SerializedName("image_display_rule")
    public final int LIZ;

    @SerializedName("adjust_color")
    public final int LIZIZ;

    @SerializedName("enable_scenes")
    public final List<String> LIZJ;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public C1663400tHL() {
        this(0, 0, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_square", "homepage_hangout"}));
    }

    public C1663400tHL(int i, int i2, List<String> list) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = list;
    }
}
