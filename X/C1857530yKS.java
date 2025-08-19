package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yKS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857530yKS {

    @SerializedName("notice_title")
    public final String LIZ;

    @SerializedName("more_notice_title")
    public final String LIZIZ;

    @SerializedName("notice_search")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1857530yKS)) {
            return false;
        }
        C1857530yKS c1857530yKS = (C1857530yKS) obj;
        return Intrinsics.areEqual(this.LIZ, c1857530yKS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1857530yKS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1857530yKS.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMFTSOptimizeV2SettingConfig(noticeTitle=");
        sb.append(this.LIZ);
        sb.append(", moreNoticeTitle=");
        sb.append(this.LIZIZ);
        sb.append(", searchNotice=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C1857530yKS() {
        this("功能", "更多功能", "搜索功能");
    }

    public C1857530yKS(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
