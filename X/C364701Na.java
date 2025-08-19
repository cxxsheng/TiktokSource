package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Na, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C364701Na {

    @SerializedName("room_id")
    public final Long LIZ;

    @SerializedName("room_version")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C364701Na)) {
            return false;
        }
        C364701Na c364701Na = (C364701Na) obj;
        return Intrinsics.areEqual(this.LIZ, c364701Na.LIZ) && Intrinsics.areEqual(this.LIZIZ, c364701Na.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PollingVoipRequest(roomId=");
        sb.append(this.LIZ);
        sb.append(", roomVersion=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C364701Na() {
        this(0L, null);
    }

    public C364701Na(Long l, Long l2) {
        this.LIZ = l;
        this.LIZIZ = l2;
    }
}
