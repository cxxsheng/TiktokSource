package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0FrK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407310FrK {

    @SerializedName("sec_uid_list")
    public List<String> LIZ;

    @SerializedName("req_aggregation_info_types")
    public final List<Integer> LIZIZ;

    @SerializedName("conversation_short_id")
    public final Long LIZJ;

    @SerializedName("conversation_type")
    public final Integer LIZLLL;

    public C407310FrK() {
        this(null, null, null, null);
    }

    public C407310FrK(List<String> list, List<Integer> list2, Long l, Integer num) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = l;
        this.LIZLLL = num;
    }
}
