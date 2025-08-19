package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07mX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2005007mX {

    @SerializedName("global_switch")
    public final int LIZ;

    @SerializedName("supported_component_list")
    public final List<String> LIZIZ;

    @SerializedName("need_verify_component_list")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2005007mX)) {
            return false;
        }
        C2005007mX c2005007mX = (C2005007mX) obj;
        return this.LIZ == c2005007mX.LIZ && Intrinsics.areEqual(this.LIZIZ, c2005007mX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2005007mX.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DuxAdaptLargeFontConfig(globalSwitch=");
        sb.append(this.LIZ);
        sb.append(", supportedComponentList=");
        sb.append(this.LIZIZ);
        sb.append(", needVerifyComponentList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C2005007mX() {
        this(0, null, null);
    }

    public C2005007mX(int i, List<String> list, List<String> list2) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
