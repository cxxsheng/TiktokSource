package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Nb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C364801Nb {

    @SerializedName("room_id")
    public final Long LIZ;

    @SerializedName("alive")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C364801Nb)) {
            return false;
        }
        C364801Nb c364801Nb = (C364801Nb) obj;
        return Intrinsics.areEqual(this.LIZ, c364801Nb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c364801Nb.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMRoomAliveInfo(roomId=");
        sb.append(this.LIZ);
        sb.append(", alive=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public C364801Nb() {
        this(0L, Boolean.FALSE);
    }

    public C364801Nb(Long l, Boolean bool) {
        this.LIZ = l;
        this.LIZIZ = bool;
    }
}
