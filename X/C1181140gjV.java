package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0gjV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1181140gjV {

    @SerializedName("open")
    public final boolean LIZ;

    @SerializedName("tag_white_list")
    public final List<String> LIZIZ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C1181140gjV() {
        this(false, new ArrayList());
    }

    public C1181140gjV(boolean z, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
