package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XP2, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XP2 {

    @SerializedName("modules")
    public final List<C849850XFk> LIZ;

    @SerializedName("bottom_modules")
    public final List<C849850XFk> LIZIZ;

    @SerializedName("data_hash")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XP2)) {
            return false;
        }
        C0XP2 c0xp2 = (C0XP2) obj;
        return Intrinsics.areEqual(this.LIZ, c0xp2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xp2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0xp2.LIZJ);
    }

    public final int hashCode() {
        List<C849850XFk> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<C849850XFk> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileSideBarBean(modules=");
        sb.append(this.LIZ);
        sb.append(", bottomModules=");
        sb.append(this.LIZIZ);
        sb.append(", dataHash=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C849850XFk> LIZ() {
        return this.LIZIZ;
    }

    public final List<C849850XFk> LIZIZ() {
        return this.LIZ;
    }

    public C0XP2() {
        this(null, null, null);
    }

    public C0XP2(List<C849850XFk> list, List<C849850XFk> list2, String str) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = str;
    }
}
