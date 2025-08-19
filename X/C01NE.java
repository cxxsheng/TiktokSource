package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01NE, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01NE {

    @SerializedName("related_game_infos")
    public final List<C968380bCL> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01NE) && Intrinsics.areEqual(this.LIZ, ((C01NE) obj).LIZ);
    }

    public final int hashCode() {
        List<C968380bCL> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelativeMiniGameList(gameList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C968380bCL> LIZ() {
        return this.LIZ;
    }

    public C01NE() {
        this(null);
    }

    public C01NE(List<C968380bCL> list) {
        this.LIZ = list;
    }
}
