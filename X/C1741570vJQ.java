package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vJQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741570vJQ {

    @SerializedName("page_size")
    public final int LIZ;

    @SerializedName("limit_size")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1741570vJQ) {
            return CheckNpe.checkEqual(((C1741570vJQ) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SelfEmojiPageLoadData:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C1741570vJQ() {
        this(CameraPositionSearchWaitTime.DEFAULT, 399);
    }

    public C1741570vJQ(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
