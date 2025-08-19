package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01eT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C426201eT {

    @SerializedName("jump_url")
    public final String LIZ;

    @SerializedName("items_jump_url")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C426201eT)) {
            return false;
        }
        C426201eT c426201eT = (C426201eT) obj;
        return Intrinsics.areEqual(this.LIZ, c426201eT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c426201eT.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4AskAroundLink(jumpUrl=");
        sb.append(this.LIZ);
        sb.append(", itemsJumpUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C426201eT() {
        this("", null);
    }

    public C426201eT(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
