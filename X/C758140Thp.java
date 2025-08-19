package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.privacy.service.permission.PermissionSceneID;
import kotlin.jvm.internal.Intrinsics;

@PermissionSceneID(id = "privacy_panel")
/* renamed from: X.0Thp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758140Thp extends AbstractC1389580m9h {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("text_with_count")
    public final String LIZIZ;

    @SerializedName("private_account_text")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C758140Thp)) {
            return false;
        }
        C758140Thp c758140Thp = (C758140Thp) obj;
        return Intrinsics.areEqual(this.LIZ, c758140Thp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c758140Thp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c758140Thp.LIZJ);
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
        sb.append("PrivacyPanel(text=");
        sb.append(this.LIZ);
        sb.append(", textWithCount=");
        sb.append(this.LIZIZ);
        sb.append(", privateAccountText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C758140Thp(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
