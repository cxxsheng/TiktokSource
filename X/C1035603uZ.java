package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03uZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1035603uZ {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("data")
    public final C1035703ua LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1035603uZ)) {
            return false;
        }
        C1035603uZ c1035603uZ = (C1035603uZ) obj;
        return this.LIZ == c1035603uZ.LIZ && Intrinsics.areEqual(this.LIZIZ, c1035603uZ.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C1035703ua c1035703ua = this.LIZIZ;
        return i + (c1035703ua == null ? 0 : c1035703ua.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivatePendantResponse(errorNumber=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1035703ua LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C1035603uZ() {
        this(-1, null);
    }

    public final boolean LIZJ() {
        if (this.LIZ == 0) {
            return true;
        }
        return false;
    }

    public C1035603uZ(int i, C1035703ua c1035703ua) {
        this.LIZ = i;
        this.LIZIZ = c1035703ua;
    }
}
