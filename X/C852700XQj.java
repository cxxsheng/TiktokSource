package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XQj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C852700XQj {

    @SerializedName("personal_collect_list_title")
    public final String LIZ;

    @SerializedName("personal_collect_list_url")
    public final String LIZIZ;

    @SerializedName("third_partner_list_title")
    public final String LIZJ;

    @SerializedName("third_partner_list_url")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C852700XQj)) {
            return false;
        }
        C852700XQj c852700XQj = (C852700XQj) obj;
        return Intrinsics.areEqual(this.LIZ, c852700XQj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c852700XQj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c852700XQj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c852700XQj.LIZLLL);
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
        sb.append("DoubleListConfig(collectListTitle=");
        sb.append(this.LIZ);
        sb.append(", collectListUrl=");
        sb.append(this.LIZIZ);
        sb.append(", partnerListTitle=");
        sb.append(this.LIZJ);
        sb.append(", partnerListUrl=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C852700XQj() {
        String thirdPartyList = ComplianceBusinessServiceImpl.LIZ().getThirdPartyList();
        this("个人信息收集清单", "https://api.amemv.com/ucenter_web/app/aweme/personal_information_v2?append_common_params=1&hide_nav_bar=1", "第三方信息共享清单", thirdPartyList == null ? "https://aweme.snssdk.com/falcon/douyin/agreements/?aid=6765318474873964556&hide_nav_bar=1&hide_nav_bar=1" : thirdPartyList);
    }

    public C852700XQj(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
