package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.privacy.service.permission.PermissionSceneID;
import kotlin.jvm.internal.Intrinsics;

@PermissionSceneID(id = "publish_permission_entry")
/* renamed from: X.0Thk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758090Thk extends AbstractC1389580m9h {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("private_account_text")
    public final String LIZIZ;

    @SerializedName("text_with_count")
    public final String LIZJ;

    @SerializedName("mate_permission_panel_text")
    public final String LIZLLL;

    @SerializedName("icon")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C758090Thk)) {
            return false;
        }
        C758090Thk c758090Thk = (C758090Thk) obj;
        return Intrinsics.areEqual(this.LIZ, c758090Thk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c758090Thk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c758090Thk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c758090Thk.LIZLLL) && Intrinsics.areEqual(this.LJ, c758090Thk.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishEntry(text=");
        sb.append(this.LIZ);
        sb.append(", privateAccountText=");
        sb.append(this.LIZIZ);
        sb.append(", textWithCount=");
        sb.append(this.LIZJ);
        sb.append(", matePermissionPanelText=");
        sb.append(this.LIZLLL);
        sb.append(", icon=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public C758090Thk(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
