package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1503, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1503 {

    @SerializedName("task_id")
    public final String LIZ;

    @SerializedName("task_status")
    public final Integer LIZIZ;

    @SerializedName("page_view")
    public final C150F LIZJ;

    @SerializedName("interaction")
    public final C01K9 LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass1503) {
            return CheckNpe.checkEqual(((AnonymousClass1503) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyTaskTimerConfig$TaskInfo:%s,%s,%s,%s", LIZIZ());
    }

    public final C01K9 LIZ() {
        return this.LIZLLL;
    }

    public final C150F LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final Integer LJ() {
        return this.LIZIZ;
    }

    public AnonymousClass1503(String str, Integer num, C150F c150f, C01K9 c01k9) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = c150f;
        this.LIZLLL = c01k9;
    }
}
