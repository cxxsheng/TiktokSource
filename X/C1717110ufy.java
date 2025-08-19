package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0ufy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717110ufy {

    @SerializedName("draft")
    public final String LIZ;

    @SerializedName("mention_spans")
    public final List<C1717130ug0> LIZIZ;

    @SerializedName("edit_msg_id")
    public final Long LIZJ;

    @SerializedName("draft_relate_msg_type")
    public final Integer LIZLLL;

    @SerializedName("suggest_msg_span")
    public final C1717210ug8 LJ;

    @SerializedName("suggest_component_info_spans")
    public final C1717200ug7 LJFF;

    @SerializedName("quick_reply_span")
    public final C1717220ug9 LJI;

    public final C1717200ug7 LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Long LIZJ() {
        return this.LIZJ;
    }

    public final List<C1717130ug0> LIZLLL() {
        return this.LIZIZ;
    }

    public final C1717220ug9 LJ() {
        return this.LJI;
    }

    public final C1717210ug8 LJFF() {
        return this.LJ;
    }

    public C1717110ufy() {
        this(null, null, null, null, null, null, null);
    }

    public C1717110ufy(String str, List<C1717130ug0> list, Long l, Integer num, C1717210ug8 c1717210ug8, C1717200ug7 c1717200ug7, C1717220ug9 c1717220ug9) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = l;
        this.LIZLLL = num;
        this.LJ = c1717210ug8;
        this.LJFF = c1717200ug7;
        this.LJI = c1717220ug9;
    }
}
