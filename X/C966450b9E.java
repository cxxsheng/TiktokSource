package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b9E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966450b9E {

    @SerializedName("enable_all_receive")
    public final boolean LIZ;

    @SerializedName("enable_all_send")
    public final boolean LIZIZ;

    @SerializedName("list_send_event_name")
    public final Set<String> LIZJ;

    @SerializedName("list_receive_event_name")
    public final Set<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966450b9E)) {
            return false;
        }
        C966450b9E c966450b9E = (C966450b9E) obj;
        return this.LIZ == c966450b9E.LIZ && this.LIZIZ == c966450b9E.LIZIZ && Intrinsics.areEqual(this.LIZJ, c966450b9E.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c966450b9E.LIZLLL);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Set<String> set = this.LIZJ;
        int iHashCode = (i + (set == null ? 0 : set.hashCode())) * 31;
        Set<String> set2 = this.LIZLLL;
        return iHashCode + (set2 != null ? set2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrMirrorPrefLogConfig(enableAllReceive=");
        sb.append(this.LIZ);
        sb.append(", enableAllSend=");
        sb.append(this.LIZIZ);
        sb.append(", sendEventName=");
        sb.append(this.LIZJ);
        sb.append(", receiveEventName=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final Set<String> LIZJ() {
        return this.LIZLLL;
    }

    public final Set<String> LIZLLL() {
        return this.LIZJ;
    }

    public C966450b9E() {
        this(true, false, null, null);
    }

    public C966450b9E(boolean z, boolean z2, Set<String> set, Set<String> set2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = set;
        this.LIZLLL = set2;
    }
}
