package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0TXh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752580TXh {

    @SerializedName("data")
    public final List<C752750TXy> LIZ;

    @SerializedName("time")
    public final Long LIZIZ;

    public final List<C752750TXy> LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LIZIZ;
    }

    public C752580TXh() {
        this(null, null);
    }

    public C752580TXh(List<C752750TXy> list, Long l) {
        this.LIZ = list;
        this.LIZIZ = l;
    }
}
