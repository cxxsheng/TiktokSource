package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXJ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CXJ {

    @SerializedName("task_panel_schema")
    public final String LIZ;

    @SerializedName("can_open")
    public final boolean LIZIZ;

    @SerializedName("task_panel_error_top_bg_url")
    public final String LIZJ;

    @SerializedName("task_panel_error_middle_bg_url")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CXJ)) {
            return false;
        }
        C0CXJ c0cxj = (C0CXJ) obj;
        return Intrinsics.areEqual(this.LIZ, c0cxj.LIZ) && this.LIZIZ == c0cxj.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0cxj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0cxj.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskPanelConfig(taskPanelSchema=");
        sb.append(this.LIZ);
        sb.append(", canOpen=");
        sb.append(this.LIZIZ);
        sb.append(", taskPanelErrorTopBgUrl=");
        sb.append(this.LIZJ);
        sb.append(", taskPanelErrorMiddleBgUrl=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public C0CXJ() {
        this(null, false, null, null);
    }

    public C0CXJ(String str, boolean z, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
