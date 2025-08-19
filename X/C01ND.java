package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ND, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01ND {

    @SerializedName("related_game_infos")
    public final List<C19626411jn> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01ND) && Intrinsics.areEqual(this.LIZ, ((C01ND) obj).LIZ);
    }

    public final int hashCode() {
        List<C19626411jn> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelativeBigGameList(gameList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C19626411jn> LIZ() {
        return this.LIZ;
    }

    public C01ND() {
        this(null);
    }

    public C01ND(List<C19626411jn> list) {
        this.LIZ = list;
    }
}
