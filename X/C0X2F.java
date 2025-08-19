package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X2F, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X2F {

    @SerializedName("button")
    public List<C0X2D> LIZ;

    @SerializedName("request_tag")
    public String LIZIZ;

    @SerializedName("request_extra")
    public String LIZJ;

    @SerializedName("action_status")
    public int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0X2F)) {
            return false;
        }
        C0X2F c0x2f = (C0X2F) obj;
        return Intrinsics.areEqual(this.LIZ, c0x2f.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0x2f.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0x2f.LIZJ) && this.LIZLLL == c0x2f.LIZLLL;
    }

    public final int hashCode() {
        List<C0X2D> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralActionStruct(button=");
        sb.append(this.LIZ);
        sb.append(", tag=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(", status=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C0X2D> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C0X2F() {
        this(null, null, null, 0);
    }

    public final void LJ(int i) {
        this.LIZLLL = i;
    }

    public C0X2F(List<C0X2D> list, String str, String str2, int i) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i;
    }
}
