package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319180CWj {

    @SerializedName("force_popview_config")
    public final C319170CWi LIZ;

    @SerializedName("be_closed_popview_config")
    public final C319160CWh LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319180CWj)) {
            return false;
        }
        C319180CWj c319180CWj = (C319180CWj) obj;
        return Intrinsics.areEqual(this.LIZ, c319180CWj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319180CWj.LIZIZ);
    }

    public final int hashCode() {
        C319170CWi c319170CWi = this.LIZ;
        int iHashCode = (c319170CWi == null ? 0 : c319170CWi.hashCode()) * 31;
        C319160CWh c319160CWh = this.LIZIZ;
        return iHashCode + (c319160CWh != null ? c319160CWh.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClosableAbilityConfig(forcePopviewConfig=");
        sb.append(this.LIZ);
        sb.append(", beClosedPopviewConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C319160CWh LIZ() {
        return this.LIZIZ;
    }

    public final C319170CWi LIZIZ() {
        return this.LIZ;
    }

    public C319180CWj() {
        this(null, null);
    }

    public C319180CWj(C319170CWi c319170CWi, C319160CWh c319160CWh) {
        this.LIZ = c319170CWi;
        this.LIZIZ = c319160CWh;
    }
}
