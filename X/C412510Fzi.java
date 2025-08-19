package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fzi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412510Fzi {

    @SerializedName("friend_tab_icon")
    public C412520Fzj LIZ;

    @SerializedName("friend_tab_bubble")
    public C412530Fzk LIZIZ;

    @SerializedName("task_conf")
    public C412500Fzh LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412510Fzi)) {
            return false;
        }
        C412510Fzi c412510Fzi = (C412510Fzi) obj;
        return Intrinsics.areEqual(this.LIZ, c412510Fzi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c412510Fzi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c412510Fzi.LIZJ);
    }

    public final int hashCode() {
        C412520Fzj c412520Fzj = this.LIZ;
        int iHashCode = (c412520Fzj == null ? 0 : c412520Fzj.hashCode()) * 31;
        C412530Fzk c412530Fzk = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c412530Fzk == null ? 0 : c412530Fzk.hashCode())) * 31;
        C412500Fzh c412500Fzh = this.LIZJ;
        return iHashCode2 + (c412500Fzh != null ? c412500Fzh.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeLiteInfoStruct(friendTabIcon=");
        sb.append(this.LIZ);
        sb.append(", friendTabBubble=");
        sb.append(this.LIZIZ);
        sb.append(", taskConf=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C412510Fzi() {
        this(null, null, null);
    }

    public C412510Fzi(C412520Fzj c412520Fzj, C412530Fzk c412530Fzk, C412500Fzh c412500Fzh) {
        this.LIZ = c412520Fzj;
        this.LIZIZ = c412530Fzk;
        this.LIZJ = c412500Fzh;
    }
}
