package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AAA, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AAA {

    @SerializedName("reward_amount")
    public final Long LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AAA)) {
            return false;
        }
        C0AAA c0aaa = (C0AAA) obj;
        return Intrinsics.areEqual(this.LIZ, c0aaa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0aaa.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Task(rewardAmount=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C0AAA() {
        this(null, null);
    }

    public C0AAA(Long l, String str) {
        this.LIZ = l;
        this.LIZIZ = str;
    }
}
