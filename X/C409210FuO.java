package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FuO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409210FuO {

    @SerializedName("shoot_way")
    public final String[] LIZ;

    @SerializedName("activity_id")
    public final Integer[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409210FuO)) {
            return false;
        }
        C409210FuO c409210FuO = (C409210FuO) obj;
        return Intrinsics.areEqual(this.LIZ, c409210FuO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409210FuO.LIZIZ);
    }

    public final int hashCode() {
        String[] strArr = this.LIZ;
        int iHashCode = (strArr == null ? 0 : Arrays.hashCode(strArr)) * 31;
        Integer[] numArr = this.LIZIZ;
        return iHashCode + (numArr != null ? Arrays.hashCode(numArr) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePhotoBlockConfig(shootWay=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", activityId=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer[] LIZ() {
        return this.LIZIZ;
    }

    public final String[] LIZIZ() {
        return this.LIZ;
    }

    public C409210FuO() {
        this(new String[0], new Integer[0]);
    }

    public C409210FuO(String[] strArr, Integer[] numArr) {
        this.LIZ = strArr;
        this.LIZIZ = numArr;
    }
}
