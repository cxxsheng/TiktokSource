package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JlV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505620JlV {

    @SerializedName("share_id")
    public final String LIZ;

    @SerializedName("anchor_title")
    public final String LIZIZ;

    @SerializedName("effect_info")
    public final C505580JlR LIZJ;

    @SerializedName("hash_tags")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C505620JlV)) {
            return false;
        }
        C505620JlV c505620JlV = (C505620JlV) obj;
        return Intrinsics.areEqual(this.LIZ, c505620JlV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c505620JlV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c505620JlV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c505620JlV.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C505580JlR c505580JlR = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c505580JlR == null ? 0 : c505580JlR.hashCode())) * 31;
        List<String> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XtShareIdData(shareId=");
        sb.append(this.LIZ);
        sb.append(", anchorTitle=");
        sb.append(this.LIZIZ);
        sb.append(", effectInfo=");
        sb.append(this.LIZJ);
        sb.append(", hashTagList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final C505580JlR LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C505620JlV() {
        this(null, null, null, null);
    }

    public C505620JlV(String str, String str2, C505580JlR c505580JlR, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c505580JlR;
        this.LIZLLL = list;
    }
}
