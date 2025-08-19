package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kSf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324460kSf {

    @SerializedName("is_enable")
    public final boolean LIZ;

    @SerializedName("open_black_intercept")
    public final boolean LIZIZ;

    @SerializedName("window_name_white_list")
    public final List<String> LIZJ;

    @SerializedName("window_name_black_list")
    public final List<String> LIZLLL;

    @SerializedName("window_content_white_list")
    public final List<String> LJ;

    @SerializedName("window_content_black_list")
    public final List<String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1324460kSf)) {
            return false;
        }
        C1324460kSf c1324460kSf = (C1324460kSf) obj;
        return this.LIZ == c1324460kSf.LIZ && this.LIZIZ == c1324460kSf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1324460kSf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1324460kSf.LIZLLL) && Intrinsics.areEqual(this.LJ, c1324460kSf.LJ) && Intrinsics.areEqual(this.LJFF, c1324460kSf.LJFF);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        List<String> list = this.LIZJ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.LJFF;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopupWindowMonitorConfig(isEnable=");
        sb.append(this.LIZ);
        sb.append(", openBlackIntercept=");
        sb.append(this.LIZIZ);
        sb.append(", windowNameWhiteList=");
        sb.append(this.LIZJ);
        sb.append(", windowNameBlackList=");
        sb.append(this.LIZLLL);
        sb.append(", windowContentWhiteList=");
        sb.append(this.LJ);
        sb.append(", windowContentBlackList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LJFF;
    }

    public final List<String> LIZJ() {
        return this.LJ;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }

    public final List<String> LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public C1324460kSf() {
        this(true, true, CollectionsKt__CollectionsJVMKt.listOf("KeyboardHeightProvider"), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"[私密作品已发布成功", "[麦克风权限使用说明", "[相机权限使用说明", "[存储空间/照片权限说明", "[设备权限使用说明", "[访问地理位置信息权限说明", "[请先勾选，同意后再进行登录"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"[喜欢TA就关注TA]", "[识别图片, 分享截图", "[免费时长即将用完"}));
    }

    public C1324460kSf(boolean z, boolean z2, List<String> list, List<String> list2, List<String> list3, List<String> list4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = list3;
        this.LJFF = list4;
    }
}
