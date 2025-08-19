package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0aCz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930340aCz {

    @SerializedName("targeted_crowd_enable_preload")
    public final int LIZ;

    @SerializedName("ai_enable_preload")
    public final int LIZIZ;

    @SerializedName("expire_time")
    public final long LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C930340aCz) {
            return CheckNpe.checkEqual(((C930340aCz) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameCpDetailAIPreloadConfig:%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public C930340aCz() {
        this(0, 0, 86400000L);
    }

    public C930340aCz(int i, int i2, long j) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
    }
}
