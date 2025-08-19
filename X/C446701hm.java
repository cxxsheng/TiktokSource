package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01hm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C446701hm {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("black_list")
    public final Object LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C446701hm)) {
            return false;
        }
        C446701hm c446701hm = (C446701hm) obj;
        return this.LIZ == c446701hm.LIZ && Intrinsics.areEqual(this.LIZIZ, c446701hm.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Object obj = this.LIZIZ;
        return i + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HpDisablePullRefreshList(enable=");
        sb.append(this.LIZ);
        sb.append(", blackList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C446701hm() {
        this(false, null);
    }

    public C446701hm(boolean z, Object obj) {
        this.LIZ = z;
        this.LIZIZ = obj;
    }
}
