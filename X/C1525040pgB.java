package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0pgB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1525040pgB extends C1522510pc6 {

    @SerializedName("enable_handle_redirect")
    public boolean LIZ;

    @SerializedName("black_list")
    public List<String> LIZIZ;

    @SerializedName("white_list")
    public List<String> LIZJ;

    @SerializedName("intercept_external_main_frame")
    public boolean LIZLLL;

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final List<String> LIZLLL() {
        return this.LIZJ;
    }

    public C1525040pgB() {
        this(false, null, null, false);
    }

    public C1525040pgB(boolean z, List<String> list, List<String> list2, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = z2;
    }
}
