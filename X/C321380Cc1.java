package X;

import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.IActionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cc1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321380Cc1 {

    @SerializedName("data")
    public final Map<String, Object> LIZ;

    @SerializedName("slice_type")
    public final int LIZIZ;

    @SerializedName("slice_id")
    public final String LIZJ;

    @SerializedName("template")
    public final C321430Cc6 LIZLLL;

    @SerializedName("show_action")
    public final Map<String, Object> LJ;
    public transient IAction LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C321380Cc1)) {
            return false;
        }
        C321380Cc1 c321380Cc1 = (C321380Cc1) obj;
        return Intrinsics.areEqual(this.LIZ, c321380Cc1.LIZ) && this.LIZIZ == c321380Cc1.LIZIZ && Intrinsics.areEqual(this.LIZJ, c321380Cc1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c321380Cc1.LIZLLL) && Intrinsics.areEqual(this.LJ, c321380Cc1.LJ);
    }

    public final int hashCode() {
        Map<String, Object> map = this.LIZ;
        int iHashCode = (((map == null ? 0 : map.hashCode()) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C321430Cc6 c321430Cc6 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c321430Cc6 == null ? 0 : c321430Cc6.hashCode())) * 31;
        Map<String, Object> map2 = this.LJ;
        return iHashCode3 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Slice(templateData=");
        sb.append(this.LIZ);
        sb.append(", sliceType=");
        sb.append(this.LIZIZ);
        sb.append(", sliceId=");
        sb.append(this.LIZJ);
        sb.append(", template=");
        sb.append(this.LIZLLL);
        sb.append(", showAction=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C321430Cc6 LIZIZ() {
        return this.LIZLLL;
    }

    public final Map<String, Object> LIZJ() {
        return this.LIZ;
    }

    public C321380Cc1() {
        this(null, 0, null, null, null);
    }

    public final IAction LIZ() {
        if (this.LJFF == null) {
            this.LJFF = IActionKt.asSlcAction(this.LJ);
        }
        return this.LJFF;
    }

    public C321380Cc1(Map<String, ? extends Object> map, int i, String str, C321430Cc6 c321430Cc6, Map<String, ? extends Object> map2) {
        this.LIZ = map;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = c321430Cc6;
        this.LJ = map2;
    }
}
