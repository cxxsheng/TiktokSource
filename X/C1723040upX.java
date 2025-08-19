package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0upX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723040upX {

    @SerializedName("notice_tips")
    public final String LIZ;

    @SerializedName("notice_name")
    public final String LIZIZ;

    @SerializedName("notice_link")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1723040upX)) {
            return false;
        }
        C1723040upX c1723040upX = (C1723040upX) obj;
        return Intrinsics.areEqual(this.LIZ, c1723040upX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1723040upX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1723040upX.LIZJ);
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
        sb.append("IMVirtualAccountNoticeSettingsData(noticeTips=");
        sb.append(this.LIZ);
        sb.append(", noticeName=");
        sb.append(this.LIZIZ);
        sb.append(", noticeLink=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1723040upX() {
        this("", "虚拟形象账号", "https://fe.amemv.com/falcon/account_react/pages/aigc/detail/index.html?hide_nav_bar=1&should_full_screen=1&enter_from=message");
    }

    public C1723040upX(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
