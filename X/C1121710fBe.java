package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0fBe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121710fBe {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("incentive_back_task_enable")
    public boolean LIZIZ;

    @SerializedName("push_back_task_enable")
    public boolean LIZJ;

    @SerializedName("nonFeedBackOptimizeConfig")
    public C1121740fBh LIZLLL = new C1121740fBh();

    @SerializedName("pushPermissionNoticeBarConfig")
    public C1121700fBd LJ = new C1121700fBd();

    @SerializedName("backSendPushConfig")
    public C1121760fBj LJFF;

    public final C1121760fBj LIZ() {
        return this.LJFF;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final C1121740fBh LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final C1121700fBd LJFF() {
        return this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable = ");
        sb.append(this.LIZ);
        sb.append(", incentiveBackTaskEnable ");
        sb.append(this.LIZIZ);
        sb.append(" pushBackTaskEnable = ");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }
}
