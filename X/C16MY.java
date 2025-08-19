package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16MY, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16MY {

    @SerializedName("anchor_business_type")
    public final int LIZ;

    @SerializedName("anchor_content")
    public final String LIZIZ;

    @SerializedName("anchor_title")
    public final String LIZJ;

    @SerializedName("source")
    public final int LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16MY) {
            return CheckNpe.checkEqual(((C16MY) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveCommerceSaveDraftMethod$ShoppingExtras:%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public C16MY() {
        this(-1, "", "", -1);
    }

    public C16MY(int i, String content, String title, int i2) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = i;
        this.LIZIZ = content;
        this.LIZJ = title;
        this.LIZLLL = i2;
    }
}
