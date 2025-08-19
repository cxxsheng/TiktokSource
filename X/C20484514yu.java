package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;

/* renamed from: X.14yu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20484514yu {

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

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20484514yu) {
            return CheckNpe.checkEqual(((C20484514yu) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StateContent:%s,%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C20484514yu(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
