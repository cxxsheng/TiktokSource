package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JlW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505630JlW {

    @SerializedName("shareid_info")
    public final C505610JlU LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C505630JlW) && Intrinsics.areEqual(this.LIZ, ((C505630JlW) obj).LIZ);
    }

    public final int hashCode() {
        C505610JlU c505610JlU = this.LIZ;
        if (c505610JlU == null) {
            return 0;
        }
        return c505610JlU.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LvShareIdData(shareIdDataInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C505610JlU LIZ() {
        return this.LIZ;
    }

    public C505630JlW() {
        this(null);
    }

    public C505630JlW(C505610JlU c505610JlU) {
        this.LIZ = c505610JlU;
    }
}
