package X;

import android.net.Uri;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0qcp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561400qcp {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("url")
    public final String LIZIZ;

    @SerializedName("cache_key")
    public final String LIZJ;

    @SerializedName("expires")
    public final int LIZLLL;

    @SerializedName("download_timeout")
    public final int LJ;

    @Expose(deserialize = false, serialize = false)
    public byte[] LJFF;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C1561400qcp() {
        this(null, null, null, 0, 0);
    }

    public final Uri LIZJ() {
        String str = this.LIZIZ;
        if (str == null) {
            return null;
        }
        return Uri.parse(str);
    }

    public C1561400qcp(String str, String str2, String str3, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
