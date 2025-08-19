package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0elT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1105480elT {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("sub_title")
    public final String LIZIZ;

    @SerializedName("icon")
    public final String LIZJ;

    @SerializedName("button")
    public final AnonymousClass0875 LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1105480elT)) {
            return false;
        }
        C1105480elT c1105480elT = (C1105480elT) obj;
        return Intrinsics.areEqual(this.LIZ, c1105480elT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1105480elT.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1105480elT.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1105480elT.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        AnonymousClass0875 anonymousClass0875 = this.LIZLLL;
        return iHashCode3 + (anonymousClass0875 != null ? anonymousClass0875.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowTaskPopup(title=");
        sb.append(this.LIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZIZ);
        sb.append(", icon=");
        sb.append(this.LIZJ);
        sb.append(", button=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AnonymousClass0875 LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C1105480elT() {
        this(null, null, null, null);
    }

    public C1105480elT(String str, String str2, String str3, AnonymousClass0875 anonymousClass0875) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = anonymousClass0875;
    }
}
