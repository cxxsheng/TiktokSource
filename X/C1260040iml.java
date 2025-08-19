package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1260040iml {

    @SerializedName("key")
    public String LIZ;

    @SerializedName("pss")
    public long LIZIZ;

    @SerializedName("rss")
    public long LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1260040iml) {
            return CheckNpe.checkEqual(((C1260040iml) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MemoryItem:%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C1260040iml() {
        this("", -1L, -1L);
    }

    public final void LIZLLL(long j) {
        this.LIZIZ = j;
    }

    public final void LJ(long j) {
        this.LIZJ = j;
    }

    public final void LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public C1260040iml(String key, long j, long j2) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
