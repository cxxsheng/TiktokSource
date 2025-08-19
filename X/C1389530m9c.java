package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.privacy.service.permission.PermissionSceneID;
import kotlin.jvm.internal.Intrinsics;

@PermissionSceneID(id = "privacy_button")
/* renamed from: X.0m9c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389530m9c extends AbstractC1389580m9h {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("private_account_text")
    public final String LIZIZ;

    @SerializedName("short_text")
    public final String LIZJ;

    @SerializedName("icon")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1389530m9c)) {
            return false;
        }
        C1389530m9c c1389530m9c = (C1389530m9c) obj;
        return Intrinsics.areEqual(this.LIZ, c1389530m9c.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1389530m9c.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1389530m9c.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1389530m9c.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivacyButtonData(text=");
        sb.append(this.LIZ);
        sb.append(", privateAccountText=");
        sb.append(this.LIZIZ);
        sb.append(", shortText=");
        sb.append(this.LIZJ);
        sb.append(", icon=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public C1389530m9c(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
