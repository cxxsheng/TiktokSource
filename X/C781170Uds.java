package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781170Uds {

    @SerializedName("douyin_auth_alert_desc")
    public final String LIZ;

    @SerializedName("login_auth_guide_desc")
    public final String LIZIZ;

    @SerializedName("contact_page_bottom_desc")
    public final String LIZJ;

    @SerializedName("upload_frequency_options")
    public final List<Integer> LIZLLL;

    @SerializedName("forbid_coldlaunch_upload")
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781170Uds)) {
            return false;
        }
        C781170Uds c781170Uds = (C781170Uds) obj;
        return Intrinsics.areEqual(this.LIZ, c781170Uds.LIZ) && Intrinsics.areEqual(this.LIZIZ, c781170Uds.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c781170Uds.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c781170Uds.LIZLLL) && this.LJ == c781170Uds.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Integer> list = this.LIZLLL;
        return ((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactAuthorizationConfig(douyinAuthAlertDesc=");
        sb.append(this.LIZ);
        sb.append(", loginAuthGuideDesc=");
        sb.append(this.LIZIZ);
        sb.append(", contactPageBottomDesc=");
        sb.append(this.LIZJ);
        sb.append(", uploadFrequencyOptions=");
        sb.append(this.LIZLLL);
        sb.append(", forbidColdLaunchUpload=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        String str = this.LIZJ;
        if (str == null) {
            return "仅展示已授权用户，你可以在隐私设置中更改授权。";
        }
        return str;
    }

    public final List<Integer> LJ() {
        List<Integer> list = this.LIZLLL;
        if (list == null) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{3, 6});
        }
        return list;
    }

    public C781170Uds() {
        this("授权通讯录后，将为你推荐通讯录中的朋友，或向他们推荐你。你可以在隐私设置中更改授权。", "授权通讯录后，将为你推荐通讯录中的朋友，或向他们推荐你。你可以在隐私设置中更改授权。", "仅展示已授权用户，你可以在隐私设置中更改授权。", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{3, 6}), false);
    }

    public C781170Uds(String str, String str2, String str3, List<Integer> list, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = list;
        this.LJ = z;
    }
}
