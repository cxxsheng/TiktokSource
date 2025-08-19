package X;

import com.google.gson.annotations.SerializedName;
import kotlin.Deprecated;

/* renamed from: X.0zOz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898780zOz {

    @SerializedName("file_path")
    public final String LIZ;

    @SerializedName("tos")
    public final String LIZIZ;

    @SerializedName("file_id")
    public String LIZJ;

    @SerializedName("file_hash")
    public String LIZLLL;

    @SerializedName("file_debug_info")
    public String LJ;

    public final String LIZ() {
        return this.LIZ;
    }

    @Deprecated(message = "不要用，直接崩溃")
    public C1898780zOz() {
        this(null, null);
    }

    public final void LIZIZ(String str) {
        this.LJ = str;
    }

    public final void LIZJ(String str) {
        this.LIZLLL = str;
    }

    public final void LIZLLL(String str) {
        this.LIZJ = str;
    }

    public C1898780zOz(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
