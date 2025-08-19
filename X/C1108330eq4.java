package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eq4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108330eq4 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final C404800FnH LIZ;

    @SerializedName("sub_title")
    public final C404800FnH LIZIZ;

    @SerializedName("show_duration_s")
    public final Integer LIZJ;

    @SerializedName("click_action")
    public final C789420UrB LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1108330eq4)) {
            return false;
        }
        C1108330eq4 c1108330eq4 = (C1108330eq4) obj;
        return Intrinsics.areEqual(this.LIZ, c1108330eq4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1108330eq4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1108330eq4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1108330eq4.LIZLLL);
    }

    public final int hashCode() {
        C404800FnH c404800FnH = this.LIZ;
        int iHashCode = (c404800FnH == null ? 0 : c404800FnH.hashCode()) * 31;
        C404800FnH c404800FnH2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c404800FnH2 == null ? 0 : c404800FnH2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        C789420UrB c789420UrB = this.LIZLLL;
        return iHashCode3 + (c789420UrB != null ? c789420UrB.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Extend(title=");
        sb.append(this.LIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZIZ);
        sb.append(", showDuration=");
        sb.append(this.LIZJ);
        sb.append(", clickAction=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C789420UrB LIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final C404800FnH LIZJ() {
        return this.LIZIZ;
    }

    public final C404800FnH LIZLLL() {
        return this.LIZ;
    }

    public C1108330eq4() {
        this(null, null, null, null);
    }

    public C1108330eq4(C404800FnH c404800FnH, C404800FnH c404800FnH2, Integer num, C789420UrB c789420UrB) {
        this.LIZ = c404800FnH;
        this.LIZIZ = c404800FnH2;
        this.LIZJ = num;
        this.LIZLLL = c789420UrB;
    }
}
