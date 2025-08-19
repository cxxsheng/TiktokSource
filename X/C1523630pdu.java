package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0pdu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523630pdu extends C1522510pc6 {

    @SerializedName("white_domain_list")
    public final List<String> LIZ;

    @SerializedName("white_reg_list")
    public final List<String> LIZIZ;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C1523630pdu() {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C1523630pdu(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
