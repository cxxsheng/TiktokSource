package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01eN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C425601eN {

    @SerializedName("cache_manager")
    public C425501eM LIZ;

    @SerializedName("detail_request_config")
    public C389701Wq LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C425601eN)) {
            return false;
        }
        C425601eN c425601eN = (C425601eN) obj;
        return Intrinsics.areEqual(this.LIZ, c425601eN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c425601eN.LIZIZ);
    }

    public final int hashCode() {
        C425501eM c425501eM = this.LIZ;
        int iHashCode = (c425501eM == null ? 0 : c425501eM.hashCode()) * 31;
        C389701Wq c389701Wq = this.LIZIZ;
        return iHashCode + (c389701Wq != null ? c389701Wq.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleResourceConfigStruct(cacheSetting=");
        sb.append(this.LIZ);
        sb.append(", detailRequestConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C425501eM LIZ() {
        return this.LIZ;
    }

    public final C389701Wq LIZIZ() {
        return this.LIZIZ;
    }

    public C425601eN() {
        this(null, null);
    }

    public C425601eN(C425501eM c425501eM, C389701Wq c389701Wq) {
        this.LIZ = c425501eM;
        this.LIZIZ = c389701Wq;
    }
}
