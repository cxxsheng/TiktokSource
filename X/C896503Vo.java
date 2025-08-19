package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Vo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C896503Vo {

    @SerializedName("pet_elf_info")
    public final Map<String, C970240bFL> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C896503Vo) && Intrinsics.areEqual(this.LIZ, ((C896503Vo) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, C970240bFL> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlameAchieveInfo(petElfInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C970240bFL> LIZ() {
        return this.LIZ;
    }

    public C896503Vo() {
        this(null);
    }

    public C896503Vo(Map<String, C970240bFL> map) {
        this.LIZ = map;
    }
}
