package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UcO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780250UcO {

    @SerializedName("level")
    public final String LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    @SerializedName("state")
    public final int LIZJ;

    @SerializedName("recover_days")
    public final int LIZLLL;

    @SerializedName("recover_need_days")
    public final int LJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C780250UcO) {
            return CheckNpe.checkEqual(((C780250UcO) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConsecutiveChatFakeStateConfig$FlameInfo:%s,%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public C780250UcO() {
        this("", "", 0, 0, 0);
    }

    public C780250UcO(String level, String text, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = level;
        this.LIZIZ = text;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
    }
}
