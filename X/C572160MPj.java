package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0MPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C572160MPj {

    @SerializedName("screenshot_push_times")
    public final int LIZ;

    @SerializedName("text_once_view_show_time")
    public final int LIZIZ;

    @SerializedName("text_once_prompt_bubble_times")
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C572160MPj) {
            return CheckNpe.checkEqual(((C572160MPj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImTextOnceView:%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C572160MPj() {
        this(4, 10, 1);
    }

    public C572160MPj(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
