package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ep5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107720ep5 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("desc")
    public final String LIZIZ;

    @SerializedName("left_btn")
    public final C0UUG LIZJ;

    @SerializedName("right_btn")
    public final C0UUG LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1107720ep5)) {
            return false;
        }
        C1107720ep5 c1107720ep5 = (C1107720ep5) obj;
        return Intrinsics.areEqual(this.LIZ, c1107720ep5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1107720ep5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1107720ep5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1107720ep5.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C0UUG c0uug = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c0uug == null ? 0 : c0uug.hashCode())) * 31;
        C0UUG c0uug2 = this.LIZLLL;
        return iHashCode3 + (c0uug2 != null ? c0uug2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StayPopup(title=");
        sb.append(this.LIZ);
        sb.append(", desc=");
        sb.append(this.LIZIZ);
        sb.append(", leftBtn=");
        sb.append(this.LIZJ);
        sb.append(", rightBtn=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final C0UUG LIZIZ() {
        return this.LIZJ;
    }

    public final C0UUG LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C1107720ep5() {
        this("确认删除金币挂件吗", "删除挂件后，看视频将无法获得金币", new C0UUG("删除"), new C0UUG("暂不删除"));
    }

    public C1107720ep5(String str, String str2, C0UUG c0uug, C0UUG c0uug2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c0uug;
        this.LIZLLL = c0uug2;
    }
}
