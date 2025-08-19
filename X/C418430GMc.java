package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.AigcResourceExtraType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418430GMc {

    @SerializedName("ResourceType")
    public final String LIZ;

    @SerializedName("ReferenceImageInfo")
    public final C418420GMb LIZIZ;

    @SerializedName("Shrink")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C418430GMc)) {
            return false;
        }
        C418430GMc c418430GMc = (C418430GMc) obj;
        return Intrinsics.areEqual(this.LIZ, c418430GMc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c418430GMc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c418430GMc.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoteRefImageExtra(resourceType=");
        sb.append(this.LIZ);
        sb.append(", referenceImageInfo=");
        sb.append(this.LIZIZ);
        sb.append(", shrinkUri=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C418420GMb LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C418430GMc() {
        this(AigcResourceExtraType.ReferenceImage.getValue(), new C418420GMb(null, null, null, null, null, null, null, null), null);
    }

    public static C418430GMc LIZ(C418430GMc c418430GMc, C418420GMb referenceImageInfo) {
        String str = c418430GMc.LIZ;
        String str2 = c418430GMc.LIZJ;
        Intrinsics.checkNotNullParameter(referenceImageInfo, "referenceImageInfo");
        return new C418430GMc(str, referenceImageInfo, str2);
    }

    public C418430GMc(String str, C418420GMb referenceImageInfo, String str2) {
        Intrinsics.checkNotNullParameter(referenceImageInfo, "referenceImageInfo");
        this.LIZ = str;
        this.LIZIZ = referenceImageInfo;
        this.LIZJ = str2;
    }
}
