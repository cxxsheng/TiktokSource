package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T9G, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T9G {

    @SerializedName("afd_publish_sync_cell_title_dx")
    public final String LIZ;

    @SerializedName("afd_publish_sync_cell_sub_title_dx")
    public final String LIZIZ;

    @SerializedName("afd_publish_sync_cell_tips_dx")
    public final String LIZJ;

    @SerializedName("afd_publish_sync_cell_alert_dx")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0T9G)) {
            return false;
        }
        C0T9G c0t9g = (C0T9G) obj;
        return Intrinsics.areEqual(this.LIZ, c0t9g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0t9g.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0t9g.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0t9g.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(title=");
        sb.append(this.LIZ);
        sb.append(", sub_title=");
        sb.append(this.LIZIZ);
        sb.append(", cell_tips=");
        sb.append(this.LIZJ);
        sb.append(", cell_alert=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C0T9G() {
        this("发布至今日头条", "及今日头条系列产品懂车帝、幸福里等。节假日等高峰时段，同步可能会有延迟。", "作品将同时发布到今日头条，抖音内的部分操作（如删除、开启私密账号等）将不会在今日头条生效。", "作品将同时发布到今日头条，抖音内的部分操作（如删除、修改权限、开启私密账号等）将不会在今日头条生效。");
    }

    public C0T9G(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
