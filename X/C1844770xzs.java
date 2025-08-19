package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xzs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844770xzs {

    @SerializedName("guide_text_1")
    public final String LIZ;

    @SerializedName("guide_text_2")
    public final String LIZIZ;

    @SerializedName("guide_text_3")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1844770xzs)) {
            return false;
        }
        C1844770xzs c1844770xzs = (C1844770xzs) obj;
        return Intrinsics.areEqual(this.LIZ, c1844770xzs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1844770xzs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1844770xzs.LIZJ);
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
        sb.append("PrivateIntroductionGuide(guideText1=");
        sb.append(this.LIZ);
        sb.append(", guideText2=");
        sb.append(this.LIZIZ);
        sb.append(", guideText3=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C1844770xzs() {
        this("分享口令给好友", "好友复制后打开【抖音】", "好友接受邀请，你获得现金奖励");
    }

    public C1844770xzs(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
