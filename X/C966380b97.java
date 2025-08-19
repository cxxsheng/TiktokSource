package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b97, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966380b97 {

    @SerializedName("is_enable")
    public final boolean LIZ;

    @SerializedName("open_black_intercept")
    public final boolean LIZIZ;

    @SerializedName("lynx_url_white_list")
    public final List<String> LIZJ;

    @SerializedName("lynx_url_black_list")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966380b97)) {
            return false;
        }
        C966380b97 c966380b97 = (C966380b97) obj;
        return this.LIZ == c966380b97.LIZ && this.LIZIZ == c966380b97.LIZIZ && Intrinsics.areEqual(this.LIZJ, c966380b97.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c966380b97.LIZLLL);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        List<String> list = this.LIZJ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxMonitorConfig(isEnable=");
        sb.append(this.LIZ);
        sb.append(", openBlackIntercept=");
        sb.append(this.LIZIZ);
        sb.append(", lynxUrlWhiteList=");
        sb.append(this.LIZJ);
        sb.append(", lynxUrlBlackList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public C966380b97() {
        this(true, true, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/lynx/kyApp/components/", "/lynx/kyApp/pages/"}), CollectionsKt__CollectionsKt.emptyList());
    }

    public C966380b97(boolean z, boolean z2, List<String> list, List<String> list2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = list;
        this.LIZLLL = list2;
    }
}
