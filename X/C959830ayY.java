package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ayY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959830ayY {

    @SerializedName("expire_time")
    public final long LIZ;

    @SerializedName("task_global_id")
    public final String LIZIZ;

    @SerializedName("timer_task_progress")
    public final Integer LIZJ;

    @SerializedName("task_token")
    public final String LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959830ayY) {
            return CheckNpe.checkEqual(((C959830ayY) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimerTaskCacheModel:%s,%s,%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C959830ayY(long j, String str, Integer num, String str2) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = str2;
    }
}
