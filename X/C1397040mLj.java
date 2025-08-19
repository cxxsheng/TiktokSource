package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mLj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1397040mLj {

    @SerializedName("icon_url")
    public final String LIZ;

    @SerializedName("icon_url_dark")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("subtitle")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1397040mLj)) {
            return false;
        }
        C1397040mLj c1397040mLj = (C1397040mLj) obj;
        return Intrinsics.areEqual(this.LIZ, c1397040mLj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1397040mLj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1397040mLj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1397040mLj.LIZLLL);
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
        sb.append("MomentMigrateBannerConfig(iconUrl=");
        sb.append(this.LIZ);
        sb.append(", iconUrlDark=");
        sb.append(this.LIZIZ);
        sb.append(", momentBannerTitle=");
        sb.append(this.LIZJ);
        sb.append(", momentBannerSubTitle=");
        sb.append(this.LIZLLL);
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
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C1397040mLj() {
        this("https://p3.douyinpic.com/aweme-client-static-resource/ic_s_s_doublearrowcircle.png~tplv-obj.image", "https://p3.douyinpic.com/aweme-client-static-resource/ic_s_s_doublearrowcircle_dark.png~tplv-obj.image", "你可以在这里找到你发布的所有时刻", "已发布的内容可见范围不会发生变化");
    }

    public C1397040mLj(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
