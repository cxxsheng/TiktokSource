package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01GS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01GS {

    @SerializedName("message_page_guide_judge_interval")
    public int LIZ;

    @SerializedName("message_page_guide_send_interval")
    public int LIZIZ;

    @SerializedName("digg_page_guide_show_interval")
    public int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01GS) {
            return CheckNpe.checkEqual(((C01GS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CreatorFeedbackConfig:%s,%s,%s", LIZ());
    }

    public C01GS() {
        this(14, 14, 14);
    }

    public C01GS(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
