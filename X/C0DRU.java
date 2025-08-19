package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DRU, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DRU {

    @SerializedName("page_name")
    public final String LIZ;

    @SerializedName("is_native_mall")
    public final String LIZIZ;

    @SerializedName("infos")
    public final List<Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DRU)) {
            return false;
        }
        C0DRU c0dru = (C0DRU) obj;
        return Intrinsics.areEqual(this.LIZ, c0dru.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0dru.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0dru.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Object> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColdStartRequestBody(pageName=");
        sb.append(this.LIZ);
        sb.append(", isNativeMall=");
        sb.append(this.LIZIZ);
        sb.append(", infos=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0DRU() {
        this(null, ProfileManager.VERSION, null);
    }

    public C0DRU(String str, String str2, List<? extends Object> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
    }
}
