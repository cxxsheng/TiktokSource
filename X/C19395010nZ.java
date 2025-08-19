package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10nZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19395010nZ {

    @SerializedName("event_params")
    public final C19394910nY LIZ;

    @SerializedName("event_list")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19395010nZ)) {
            return false;
        }
        C19395010nZ c19395010nZ = (C19395010nZ) obj;
        return Intrinsics.areEqual(this.LIZ, c19395010nZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19395010nZ.LIZIZ);
    }

    public final int hashCode() {
        C19394910nY c19394910nY = this.LIZ;
        int iHashCode = (c19394910nY == null ? 0 : c19394910nY.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final C19394910nY LIZ() {
        return this.LIZ;
    }

    public C19395010nZ() {
        this(null, "");
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"event_params\":{");
        sb.append(this.LIZ);
        sb.append("},\"event_list\":\"");
        sb.append(this.LIZIZ);
        sb.append("\"}");
        return StringBuilderCache.release(sb);
    }

    public C19395010nZ(C19394910nY c19394910nY, String str) {
        this.LIZ = c19394910nY;
        this.LIZIZ = str;
    }
}
