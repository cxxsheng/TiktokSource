package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07pS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2023107pS {

    @SerializedName("create_tab_use_local_time")
    public final Integer LIZ;

    @SerializedName("tab_offline")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2023107pS)) {
            return false;
        }
        C2023107pS c2023107pS = (C2023107pS) obj;
        return Intrinsics.areEqual(this.LIZ, c2023107pS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2023107pS.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(createTabUseLocalTime=");
        sb.append(this.LIZ);
        sb.append(", tabOffline=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C2023107pS() {
        this(0, 0);
    }

    public C2023107pS(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
