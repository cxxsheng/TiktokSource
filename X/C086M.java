package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.086M, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C086M {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("template")
    public final ArrayList<C423250Gbw> LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C421401dh LIZLLL;

    @SerializedName("log_pb")
    public final C086J LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C086M)) {
            return false;
        }
        C086M c086m = (C086M) obj;
        return Intrinsics.areEqual(this.LIZ, c086m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c086m.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c086m.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c086m.LIZLLL) && Intrinsics.areEqual(this.LJ, c086m.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        C421401dh c421401dh = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c421401dh == null ? 0 : c421401dh.hashCode())) * 31;
        C086J c086j = this.LJ;
        return iHashCode3 + (c086j != null ? c086j.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MergedTemplateDetailResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", template=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(", logPb=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C086J LIZ() {
        return this.LJ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final ArrayList<C423250Gbw> LIZLLL() {
        return this.LIZJ;
    }

    public C086M() {
        this(null, null, new ArrayList(), null, null);
    }

    public C086M(Integer num, String str, ArrayList<C423250Gbw> template, C421401dh c421401dh, C086J c086j) {
        Intrinsics.checkNotNullParameter(template, "template");
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = template;
        this.LIZLLL = c421401dh;
        this.LJ = c086j;
    }
}
