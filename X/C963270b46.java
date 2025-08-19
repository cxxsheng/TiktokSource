package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b46, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963270b46 {

    @SerializedName("name")
    public final String LIZ = "";

    @SerializedName("location")
    public final List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("allow_value")
    public final String LIZJ = "";

    @SerializedName("upload_raw")
    public final int LIZLLL = 1;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int hashCode() {
        return this.LIZIZ.hashCode() + this.LIZJ.hashCode() + this.LIZLLL;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C963270b46)) {
            return false;
        }
        C963270b46 c963270b46 = (C963270b46) obj;
        if (!Intrinsics.areEqual(this.LIZIZ, c963270b46.LIZIZ) || !Intrinsics.areEqual(this.LIZJ, c963270b46.LIZJ) || this.LIZLLL != c963270b46.LIZLLL) {
            return false;
        }
        return true;
    }
}
