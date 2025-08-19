package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.037O, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C037O {
    public static final /* synthetic */ int LJ = 0;

    @SerializedName("use_douyin_access_key")
    public final boolean LIZ;

    @SerializedName("use_douyin_access_host")
    public final boolean LIZIZ;

    @SerializedName("remove_effect_tab_list")
    public final List<String> LIZJ;

    @SerializedName("remove_interact_sticker")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C037O)) {
            return false;
        }
        C037O c037o = (C037O) obj;
        return this.LIZ == c037o.LIZ && this.LIZIZ == c037o.LIZIZ && Intrinsics.areEqual(this.LIZJ, c037o.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c037o.LIZLLL);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        List<String> list = this.LIZJ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveEffectSaasInitConfig(useDouyinAccessKey=");
        sb.append(this.LIZ);
        sb.append(", useDouyinHost=");
        sb.append(this.LIZIZ);
        sb.append(", removeEffectTabList=");
        sb.append(this.LIZJ);
        sb.append(", removeInteractSticker=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C037O() {
        this(true, true, CollectionsKt__CollectionsJVMKt.listOf("41931"), Boolean.TRUE);
    }

    public C037O(boolean z, boolean z2, List<String> list, Boolean bool) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = list;
        this.LIZLLL = bool;
    }
}
