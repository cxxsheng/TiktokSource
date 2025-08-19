package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.privacy.service.permission.PermissionSceneID;
import kotlin.jvm.internal.Intrinsics;

@PermissionSceneID(id = "barrage")
/* renamed from: X.0m9Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389500m9Z extends AbstractC1389580m9h {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("private_account_text")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1389500m9Z)) {
            return false;
        }
        C1389500m9Z c1389500m9Z = (C1389500m9Z) obj;
        return Intrinsics.areEqual(this.LIZ, c1389500m9Z.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1389500m9Z.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BarrageData(text=");
        sb.append(this.LIZ);
        sb.append(", privateAccountText=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1389500m9Z(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
