package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0c2u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000970c2u {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("channel_names")
    public List<String> LIZIZ;

    public final void LIZLLL() {
        this.LIZ = false;
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C1000970c2u() {
        this(false, null);
    }

    public final void LIZJ(List<String> list) {
        this.LIZIZ = list;
    }

    public C1000970c2u(boolean z, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
