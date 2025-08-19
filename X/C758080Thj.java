package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.privacy.service.permission.PermissionSceneID;
import kotlin.jvm.internal.Intrinsics;

@PermissionSceneID(id = "social_text_permission_entry")
/* renamed from: X.0Thj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758080Thj extends AbstractC1389580m9h {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("icon")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C758080Thj)) {
            return false;
        }
        C758080Thj c758080Thj = (C758080Thj) obj;
        return Intrinsics.areEqual(this.LIZ, c758080Thj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c758080Thj.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialTextPermissionEntry(text=");
        sb.append(this.LIZ);
        sb.append(", icon=");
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

    public C758080Thj(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
