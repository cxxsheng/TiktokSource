package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ekU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104870ekU {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C2004307mQ LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1104870ekU() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104870ekU)) {
            return false;
        }
        C1104870ekU c1104870ekU = (C1104870ekU) obj;
        return Intrinsics.areEqual(this.LIZ, c1104870ekU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1104870ekU.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C2004307mQ c2004307mQ = this.LIZIZ;
        return iHashCode + (c2004307mQ != null ? c2004307mQ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskFinishData(type=");
        sb.append(this.LIZ);
        sb.append(", logTypeExtra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2004307mQ LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1104870ekU(String str, C2004307mQ c2004307mQ) {
        this.LIZ = str;
        this.LIZIZ = c2004307mQ;
    }

    public /* synthetic */ C1104870ekU(String str, C2004307mQ c2004307mQ, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "log" : str, (i & 2) != 0 ? null : c2004307mQ);
    }
}
