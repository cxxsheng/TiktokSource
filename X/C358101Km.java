package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Km, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C358101Km {

    @SerializedName("enter_from_list")
    public final List<String> LIZ;

    @SerializedName("valid_path_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C358101Km)) {
            return false;
        }
        C358101Km c358101Km = (C358101Km) obj;
        return Intrinsics.areEqual(this.LIZ, c358101Km.LIZ) && Intrinsics.areEqual(this.LIZIZ, c358101Km.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskPagePreloadSettingsConfig(enterFromList=");
        sb.append(this.LIZ);
        sb.append(", validPathList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C358101Km() {
        this(null, null);
    }

    public C358101Km(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
