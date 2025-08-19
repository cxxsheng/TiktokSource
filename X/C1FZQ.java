package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1FZQ, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FZQ {

    @SerializedName("task_id")
    public final String LIZ;

    @SerializedName("page_view")
    public final C1FZV LIZIZ;

    @SerializedName("task_info")
    public final C1FZU LIZJ;

    @SerializedName("completed_times")
    public final Integer LIZLLL;

    @SerializedName("total_times")
    public final Integer LJ;

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final C1FZV LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final C1FZU LIZLLL() {
        return this.LIZJ;
    }

    public final Integer LJ() {
        return this.LJ;
    }

    public C1FZQ() {
        this(null, null, null, null, null);
    }

    public C1FZQ(String str, C1FZV c1fzv, C1FZU c1fzu, Integer num, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = c1fzv;
        this.LIZJ = c1fzu;
        this.LIZLLL = num;
        this.LJ = num2;
    }
}
