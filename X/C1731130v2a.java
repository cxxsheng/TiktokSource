package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v2a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731130v2a {

    @SerializedName("im_xmoji_enable_status")
    public final int LIZ;

    @SerializedName("im_xmoji_logo")
    public final String LIZIZ;

    @SerializedName("im_xmoji_guide_list")
    public final List<String> LIZJ;

    @SerializedName("im_collect_xmoji_enabled")
    public final int LIZLLL;

    @SerializedName("im_forward_xmoji_enabled")
    public final int LJ;

    @SerializedName("im_xmoji_list_req_interval")
    public final int LJFF;

    @SerializedName("record_privacy_hint_url")
    public final String LJI;

    @SerializedName("im_xmoji_message_footer_displayTime")
    public final float LJII;

    @SerializedName("generate_poll_timeout_time")
    public final int LJIIIIZZ;

    @SerializedName("generate_progress_min_time")
    public final int LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1731130v2a)) {
            return false;
        }
        C1731130v2a c1731130v2a = (C1731130v2a) obj;
        return this.LIZ == c1731130v2a.LIZ && Intrinsics.areEqual(this.LIZIZ, c1731130v2a.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1731130v2a.LIZJ) && this.LIZLLL == c1731130v2a.LIZLLL && this.LJ == c1731130v2a.LJ && this.LJFF == c1731130v2a.LJFF && Intrinsics.areEqual(this.LJI, c1731130v2a.LJI) && Float.compare(this.LJII, c1731130v2a.LJII) == 0 && this.LJIIIIZZ == c1731130v2a.LJIIIIZZ && this.LJIIIZ == c1731130v2a.LJIIIZ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode2 = (((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31;
        String str2 = this.LJI;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Float.floatToIntBits(this.LJII)) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmojiXEmojiSettingData(imXEmojiEnableStatus=");
        sb.append(this.LIZ);
        sb.append(", imXEmojiLogo=");
        sb.append(this.LIZIZ);
        sb.append(", imXEmojiGuideList=");
        sb.append(this.LIZJ);
        sb.append(", imCollectXEmojiEnable=");
        sb.append(this.LIZLLL);
        sb.append(", imForwardXEmojiEnable=");
        sb.append(this.LJ);
        sb.append(", imXEmojiListReqInterval=");
        sb.append(this.LJFF);
        sb.append(", recordPrivacyHintUrl=");
        sb.append(this.LJI);
        sb.append(", msgFooterDisplayTime=");
        sb.append(this.LJII);
        sb.append(", generatePollTimeoutTime=");
        sb.append(this.LJIIIIZZ);
        sb.append(", generateProgressMinTime=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJIIIIZZ;
    }

    public final int LIZIZ() {
        return this.LJIIIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final List<String> LJFF() {
        return this.LIZJ;
    }

    public final int LJI() {
        return this.LJFF;
    }

    public final float LJII() {
        return this.LJII;
    }

    public final String LJIIIIZZ() {
        return this.LJI;
    }

    public C1731130v2a(int i, String str, List<String> list, int i2, int i3, int i4, String str2, float f, int i5, int i6) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = str2;
        this.LJII = f;
        this.LJIIIIZZ = i5;
        this.LJIIIZ = i6;
    }
}
