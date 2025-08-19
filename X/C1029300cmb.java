package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0cmb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1029300cmb {

    @SerializedName("elastic_title")
    public final String LIZ;

    @SerializedName("tags")
    public final List<String> LIZIZ;

    @SerializedName("first_time")
    public final int LIZJ;

    public final int LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C1029300cmb() {
        this("", CollectionsKt__CollectionsKt.emptyList(), 0);
    }

    public C1029300cmb(String str, List<String> list, int i) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = i;
    }
}
