package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0bln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990360bln {

    @SerializedName("preload_schemas")
    public List<C990380blp> LIZ;

    @SerializedName("preload_config")
    public C990390blq LIZIZ;

    @SerializedName("cache_config")
    public C966490b9I LIZJ;

    public final C966490b9I LIZ() {
        return this.LIZJ;
    }

    public final C990390blq LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C990380blp> LIZJ() {
        return this.LIZ;
    }

    public C990360bln() {
        this(null, null, null);
    }

    public final void LIZLLL(C966490b9I c966490b9I) {
        this.LIZJ = c966490b9I;
    }

    public final void LJ(C990390blq c990390blq) {
        this.LIZIZ = c990390blq;
    }

    public final void LJFF(List<C990380blp> list) {
        this.LIZ = list;
    }

    public C990360bln(List<C990380blp> list, C990390blq c990390blq, C966490b9I c966490b9I) {
        this.LIZ = list;
        this.LIZIZ = c990390blq;
        this.LIZJ = c966490b9I;
    }
}
