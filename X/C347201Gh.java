package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Gh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C347201Gh {

    @SerializedName("gift_style")
    public final int LIZ;

    @SerializedName("expire_time")
    public final long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C347201Gh) {
            return CheckNpe.checkEqual(((C347201Gh) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GiftStyleConfig:%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C347201Gh() {
        this(0, 0L);
    }

    public C347201Gh(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
