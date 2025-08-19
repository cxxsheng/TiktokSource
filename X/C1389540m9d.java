package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.privacy.service.permission.PermissionSceneID;
import kotlin.jvm.internal.Intrinsics;

@PermissionSceneID(id = "modify_toast")
/* renamed from: X.0m9d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389540m9d extends AbstractC1389580m9h {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("private_account_text")
    public final String LIZIZ;

    @SerializedName("cancel_set_text")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1389540m9d)) {
            return false;
        }
        C1389540m9d c1389540m9d = (C1389540m9d) obj;
        return Intrinsics.areEqual(this.LIZ, c1389540m9d.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1389540m9d.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1389540m9d.LIZJ);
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
        sb.append("ModifyToastData(text=");
        sb.append(this.LIZ);
        sb.append(", privateAccountText=");
        sb.append(this.LIZIZ);
        sb.append(", cancelSetText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1389540m9d(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
