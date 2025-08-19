package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C369501Ow {

    @SerializedName("des_creator")
    public String LIZ;

    @SerializedName("des_joiner")
    public String LIZIZ;

    @SerializedName("des_viewer")
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C369501Ow)) {
            return false;
        }
        C369501Ow c369501Ow = (C369501Ow) obj;
        return Intrinsics.areEqual(this.LIZ, c369501Ow.LIZ) && Intrinsics.areEqual(this.LIZIZ, c369501Ow.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c369501Ow.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupAQPagePrepareConfig(desCreator=");
        sb.append(this.LIZ);
        sb.append(", desJoiner=");
        sb.append(this.LIZIZ);
        sb.append(", desViewer=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C369501Ow() {
        this("", "", "");
    }

    public C369501Ow(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
