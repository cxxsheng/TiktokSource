package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ay3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959520ay3 {

    @SerializedName("pre_pull_stream")
    public boolean LIZ;

    @SerializedName("skip_fetch_info")
    public boolean LIZIZ;

    @SerializedName("room_cache_expire_time")
    public long LIZJ;

    @SerializedName("playing_room_cache_expire_time")
    public long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959520ay3) {
            return CheckNpe.checkEqual(((C959520ay3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatMsgEnterLiveConfig:%s,%s,%s,%s", LIZ());
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public C959520ay3() {
        this(true, false, 30000L, 60000L);
    }

    public C959520ay3(boolean z, boolean z2, long j, long j2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = j;
        this.LIZLLL = j2;
    }
}
