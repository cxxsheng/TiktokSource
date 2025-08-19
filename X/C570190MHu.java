package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MHu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570190MHu {

    @SerializedName("task_id")
    public final String LIZ;

    @SerializedName("task_token")
    public final String LIZIZ;

    @SerializedName("group_id")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C570190MHu)) {
            return false;
        }
        C570190MHu c570190MHu = (C570190MHu) obj;
        return Intrinsics.areEqual(this.LIZ, c570190MHu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c570190MHu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c570190MHu.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("taskId=");
        sb.append(this.LIZ);
        sb.append(", taskToken=");
        sb.append(this.LIZIZ);
        sb.append(", taskGroup=");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C570190MHu(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
