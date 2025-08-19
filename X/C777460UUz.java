package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777460UUz {

    @SerializedName("chat_type")
    public final String LIZ;

    @SerializedName("group_category")
    public final String LIZIZ;

    @SerializedName("configs")
    public final Map<String, Integer> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777460UUz)) {
            return false;
        }
        C777460UUz c777460UUz = (C777460UUz) obj;
        return Intrinsics.areEqual(this.LIZ, c777460UUz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777460UUz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c777460UUz.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Integer> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FloatingBarPrioritySettingConfig(chat_type=");
        sb.append(this.LIZ);
        sb.append(", group_category=");
        sb.append(this.LIZIZ);
        sb.append(", configs=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Map<String, Integer> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C777460UUz() {
        this(null, null, null);
    }

    public C777460UUz(String str, String str2, Map<String, Integer> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = map;
    }
}
