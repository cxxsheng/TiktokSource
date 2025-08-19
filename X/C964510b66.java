package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b66, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964510b66 {

    @SerializedName("action_title")
    public final String LIZ;

    @SerializedName("action_title_duration")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964510b66)) {
            return false;
        }
        C964510b66 c964510b66 = (C964510b66) obj;
        return Intrinsics.areEqual(this.LIZ, c964510b66.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964510b66.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskStartAction(title=");
        sb.append(this.LIZ);
        sb.append(", durationS=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C964510b66() {
        this("看视频任务", 0L);
    }

    public C964510b66(String str, Long l) {
        this.LIZ = str;
        this.LIZIZ = l;
    }
}
