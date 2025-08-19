package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0b5G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963990b5G {

    @SerializedName("need_filter")
    public final boolean LIZ;

    @SerializedName("notice_scenes")
    public final List<String> LIZIZ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C963990b5G() {
        this(false, null);
    }

    public C963990b5G(boolean z, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
