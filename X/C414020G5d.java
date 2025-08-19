package X;

import com.bytedance.ies.ugc.aweme.learning.model.RecommendType;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414020G5d {

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public String LIZ;

    @SerializedName("recommend_type")
    public int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C414020G5d)) {
            return false;
        }
        C414020G5d c414020G5d = (C414020G5d) obj;
        return Intrinsics.areEqual(this.LIZ, c414020G5d.LIZ) && this.LIZIZ == c414020G5d.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendReason(reason=");
        sb.append(this.LIZ);
        sb.append(", recommendType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C414020G5d() {
        this(null, RecommendType.NORMAL.getType());
    }

    public C414020G5d(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
