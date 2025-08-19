package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09so, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2553509so {

    @SerializedName("id")
    public String LIZ;

    @SerializedName("type")
    public int LIZIZ;

    @SerializedName("icon_url")
    public String LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2553509so) {
            return CheckNpe.checkEqual(((C2553509so) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlusResource:%s,%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C2553509so() {
        this("", 2, "");
    }

    public C2553509so(String id, int i, String iconUrl) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        this.LIZ = id;
        this.LIZIZ = i;
        this.LIZJ = iconUrl;
    }
}
