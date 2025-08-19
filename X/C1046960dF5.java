package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dF5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046960dF5 {

    @SerializedName("group")
    public String LIZ;

    @SerializedName("mob_value")
    public String LIZIZ;

    @SerializedName("data")
    public List<C1046950dF4> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1046960dF5)) {
            return false;
        }
        C1046960dF5 c1046960dF5 = (C1046960dF5) obj;
        return Intrinsics.areEqual(this.LIZ, c1046960dF5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1046960dF5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1046960dF5.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C1046950dF4> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupItems(groupName=");
        sb.append(this.LIZ);
        sb.append(", mobKey=");
        sb.append(this.LIZIZ);
        sb.append(", groutItem=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<C1046950dF4> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C1046960dF5() {
        this("", "", new ArrayList());
    }

    public final void LIZLLL(String str) {
        this.LIZ = str;
    }

    public final void LJ(List<C1046950dF4> list) {
        this.LIZJ = list;
    }

    public final void LJFF(String str) {
        this.LIZIZ = str;
    }

    public C1046960dF5(String str, String str2, List<C1046950dF4> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
    }
}
