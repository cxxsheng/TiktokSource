package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.030k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8155030k {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("birthday_verify_expire_time")
    public final long LIZIZ;

    @SerializedName("top_online_birthday_max_show_count_day")
    public final int LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8155030k) {
            return CheckNpe.checkEqual(((C8155030k) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BirthdayEmojiConfig:%s,%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C8155030k() {
        this(true, 86400000L, 100000);
    }

    public C8155030k(boolean z, long j, int i) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = i;
    }
}
