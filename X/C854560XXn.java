package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XXn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854560XXn {

    @SerializedName("business_id")
    public final String LIZ;

    @SerializedName("business_type")
    public final String LIZIZ;

    @SerializedName("data")
    public final C854570XXo LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C854560XXn)) {
            return false;
        }
        C854560XXn c854560XXn = (C854560XXn) obj;
        return Intrinsics.areEqual(this.LIZ, c854560XXn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c854560XXn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c854560XXn.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C854570XXo c854570XXo = this.LIZJ;
        return iHashCode2 + (c854570XXo != null ? c854570XXo.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final C854570XXo LIZIZ() {
        return this.LIZJ;
    }

    public C854560XXn() {
        this("", "", null);
    }

    public final boolean LIZJ() {
        C854570XXo c854570XXo;
        if (!TextUtils.isEmpty(this.LIZ) && !TextUtils.isEmpty(this.LIZIZ) && (c854570XXo = this.LIZJ) != null && c854570XXo.LIZJ()) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideItem(businessId=");
        sb.append(this.LIZ);
        sb.append(", businessType=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C854560XXn(String str, String str2, C854570XXo c854570XXo) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c854570XXo;
    }
}
