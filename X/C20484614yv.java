package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;

/* renamed from: X.14yv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20484614yv {

    @SerializedName("state")
    public final String LIZ;

    @SerializedName("state_desc")
    public final String LIZIZ;

    @SerializedName("schema")
    public final String LIZJ;

    @SerializedName("icon_url")
    public final String LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20484614yv) {
            return CheckNpe.checkEqual(((C20484614yv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StateContent:%s,%s,%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C20484614yv(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
