package X;

import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;

/* renamed from: X.1IGD, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IGD {

    @SerializedName("resource_id")
    public final String LIZ;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String LIZIZ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1IGD() {
        this(null, null);
    }

    public C1IGD(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
