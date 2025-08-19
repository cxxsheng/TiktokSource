package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kiu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529490Kiu {

    @SerializedName("task_id")
    public String LIZ;

    @SerializedName("task_data")
    public String LIZIZ;

    @SerializedName(Constants.EXTRA_KEY_TOPICS)
    public C526470Ke2 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C529490Kiu)) {
            return false;
        }
        C529490Kiu c529490Kiu = (C529490Kiu) obj;
        return Intrinsics.areEqual(this.LIZ, c529490Kiu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c529490Kiu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c529490Kiu.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C526470Ke2 c526470Ke2 = this.LIZJ;
        return iHashCode2 + (c526470Ke2 != null ? c526470Ke2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenTopicRequest(taskId=");
        sb.append(this.LIZ);
        sb.append(", taskData=");
        sb.append(this.LIZIZ);
        sb.append(", topics=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C529490Kiu() {
        this(null, null, null);
    }

    public final void LIZ(String str) {
        this.LIZIZ = str;
    }

    public final void LIZIZ(String str) {
        this.LIZ = str;
    }

    public C529490Kiu(String str, String str2, C526470Ke2 c526470Ke2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c526470Ke2;
    }
}
