package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.1EyX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303021EyX {

    @SerializedName("bcm_in_chain")
    public List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("bcm_allowlist")
    public final List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("bcm_biz_allowlist")
    public final List<String> LIZJ = CollectionsKt__CollectionsKt.emptyList();

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZ;
    }

    public final void LIZLLL(List<String> list) {
        this.LIZ = list;
    }
}
