package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.15IL, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15IL {

    @SerializedName("top_k_friend_count")
    public Integer LIZ;

    @SerializedName("msg_count")
    public Integer LIZIZ;

    @SerializedName("log_interval_hour")
    public Long LIZJ;

    public final Long LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public C15IL() {
        this(10, 20, 3L);
    }

    public C15IL(Integer num, Integer num2, Long l) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = l;
    }
}
