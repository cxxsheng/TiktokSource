package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KVE, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KVE {

    @SerializedName("sender_user_info")
    public final C0KVI LIZ;

    @SerializedName("main_pic")
    public final C0KVD LIZIZ;

    @SerializedName("sense_pic")
    public final C0KVD LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0KVE)) {
            return false;
        }
        C0KVE c0kve = (C0KVE) obj;
        return Intrinsics.areEqual(this.LIZ, c0kve.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0kve.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0kve.LIZJ);
    }

    public final int hashCode() {
        C0KVI c0kvi = this.LIZ;
        int iHashCode = (c0kvi == null ? 0 : c0kvi.hashCode()) * 31;
        C0KVD c0kvd = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0kvd == null ? 0 : c0kvd.hashCode())) * 31;
        C0KVD c0kvd2 = this.LIZJ;
        return iHashCode2 + (c0kvd2 != null ? c0kvd2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecognizeSenseExerciseToFE(senderUserInfo=");
        sb.append(this.LIZ);
        sb.append(", mainPic=");
        sb.append(this.LIZIZ);
        sb.append(", sensePic=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0KVE() {
        this(null, null, null);
    }

    public C0KVE(C0KVI c0kvi, C0KVD c0kvd, C0KVD c0kvd2) {
        this.LIZ = c0kvi;
        this.LIZIZ = c0kvd;
        this.LIZJ = c0kvd2;
    }
}
