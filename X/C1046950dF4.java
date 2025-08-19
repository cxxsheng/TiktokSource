package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dF4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046950dF4 {

    @SerializedName("name")
    public String LIZ;

    @SerializedName("value")
    public String LIZIZ;
    public boolean LIZJ;
    public final int LIZLLL;
    public String LJ;
    public String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1046950dF4)) {
            return false;
        }
        C1046950dF4 c1046950dF4 = (C1046950dF4) obj;
        return Intrinsics.areEqual(this.LIZ, c1046950dF4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1046950dF4.LIZIZ) && this.LIZJ == c1046950dF4.LIZJ && this.LIZLLL == c1046950dF4.LIZLLL && Intrinsics.areEqual(this.LJ, c1046950dF4.LJ) && Intrinsics.areEqual(this.LJFF, c1046950dF4.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectItems(name=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(", selectState=");
        sb.append(this.LIZJ);
        sb.append(", sortLabel=");
        sb.append(this.LIZLLL);
        sb.append(", group=");
        sb.append(this.LJ);
        sb.append(", mobKey=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C1046950dF4() {
        this("", "", false, 0, "", "");
    }

    public C1046950dF4(String str, String str2, boolean z, int i, String group, String mobKey) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(mobKey, "mobKey");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = group;
        this.LJFF = mobKey;
    }
}
