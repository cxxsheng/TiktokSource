package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FmJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404200FmJ implements InterfaceC404300FmT {

    @SerializedName("target_template")
    public final List<C404240FmN> LIZ;

    @SerializedName("custom_params")
    public final List<String> LIZIZ;

    @SerializedName("final_params")
    public final HashMap<String, Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404200FmJ)) {
            return false;
        }
        C404200FmJ c404200FmJ = (C404200FmJ) obj;
        return Intrinsics.areEqual(this.LIZ, c404200FmJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404200FmJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404200FmJ.LIZJ);
    }

    public final int hashCode() {
        List<C404240FmN> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        HashMap<String, Object> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplaceOldTmplModel(targetTemplate=");
        sb.append(this.LIZ);
        sb.append(", customParams=");
        sb.append(this.LIZIZ);
        sb.append(", finalParams=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C404240FmN> LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC404300FmT
    public final HashMap<String, Object> LIZLLL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC404300FmT
    public final List<String> getCustomParams() {
        return this.LIZIZ;
    }

    public C404200FmJ(List<C404240FmN> list, List<String> list2, HashMap<String, Object> map) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = map;
    }
}
