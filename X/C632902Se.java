package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Se, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C632902Se {

    @SerializedName("cursor")
    public final Long LIZ;

    @SerializedName("has_more")
    public final Boolean LIZIZ;

    @SerializedName("video_list")
    public final List<C1584960rEp> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C632902Se)) {
            return false;
        }
        C632902Se c632902Se = (C632902Se) obj;
        return Intrinsics.areEqual(this.LIZ, c632902Se.LIZ) && Intrinsics.areEqual(this.LIZIZ, c632902Se.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c632902Se.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        List<C1584960rEp> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoSearchResponse(cursor=");
        sb.append(this.LIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZIZ);
        sb.append(", videoList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C1584960rEp> LIZJ() {
        return this.LIZJ;
    }

    public C632902Se() {
        this(null, null, null);
    }

    public C632902Se(Long l, Boolean bool, List<C1584960rEp> list) {
        this.LIZ = l;
        this.LIZIZ = bool;
        this.LIZJ = list;
    }
}
