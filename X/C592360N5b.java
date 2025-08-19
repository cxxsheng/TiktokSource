package X;

import com.bytedance.android.ec.hybrid.card.data.MallLynxGroupLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N5b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592360N5b {

    @SerializedName("mall_enable_lynx_loop_async")
    public final List<String> LIZ;

    @SerializedName("mall_enable_share_level")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C592360N5b)) {
            return false;
        }
        C592360N5b c592360N5b = (C592360N5b) obj;
        return Intrinsics.areEqual(this.LIZ, c592360N5b.LIZ) && Intrinsics.areEqual(this.LIZIZ, c592360N5b.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxShareGroupConfig(lynxLoopAsync=");
        sb.append(this.LIZ);
        sb.append(", mallEnableShareLevel=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZJ() {
        return this.LIZ;
    }

    public C592360N5b() {
        this(null, MallLynxGroupLevel.SHARE_DATA.getValue());
    }

    public final boolean LIZ() {
        return !Intrinsics.areEqual(this.LIZIZ, MallLynxGroupLevel.NONE.getValue());
    }

    public final boolean LIZIZ() {
        return Intrinsics.areEqual(this.LIZIZ, MallLynxGroupLevel.SHARE_DATA_WHITEBOARD.getValue());
    }

    public C592360N5b(List<String> list, String str) {
        this.LIZ = list;
        this.LIZIZ = str;
    }
}
