package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0v9S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735390v9S {

    @SerializedName("sticker_list")
    public List<C1734760v8R> LIZ;

    @SerializedName("has_more")
    public boolean LIZIZ;

    @SerializedName("next_cursor")
    public int LIZJ;

    @SerializedName("source")
    public int LIZLLL;

    @SerializedName("total")
    public int LJ;

    public final void LIZLLL() {
        this.LIZJ = 0;
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final List<C1734760v8R> LIZJ() {
        return this.LIZ;
    }

    public final void LJ(List<C1734760v8R> list) {
        this.LIZ = list;
    }
}
