package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Bmt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302640Bmt {

    @SerializedName("id")
    public final long LIZ;

    @SerializedName("task_stats")
    public final C302650Bmu LIZIZ;

    @SerializedName("task_version")
    public final String LIZJ;

    public final long LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String toString() {
        return String.valueOf(this.LIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        return (int) (j ^ (j >>> 32));
    }

    public final boolean equals(Object obj) {
        C302640Bmt c302640Bmt;
        if (obj instanceof C302640Bmt) {
            c302640Bmt = (C302640Bmt) obj;
        } else {
            c302640Bmt = null;
        }
        if (c302640Bmt == null || c302640Bmt.LIZ != this.LIZ) {
            return false;
        }
        return true;
    }

    public C302640Bmt(long j, C302650Bmu c302650Bmu, String str) {
        this.LIZ = j;
        this.LIZIZ = c302650Bmu;
        this.LIZJ = str;
    }
}
