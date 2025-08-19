package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15HP, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15HP {

    @SerializedName("msgTabBannerPitayModel")
    public final boolean LIZ;

    @SerializedName("rtv_notice_move_to_client")
    public final int LIZIZ;

    @SerializedName("notice_add_show_rule")
    public final int LIZJ;

    @SerializedName("message_tab_banner_add_show_rule")
    public final int LIZLLL;

    @SerializedName("notice_left_icon")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15HP)) {
            return false;
        }
        C15HP c15hp = (C15HP) obj;
        return this.LIZ == c15hp.LIZ && this.LIZIZ == c15hp.LIZIZ && this.LIZJ == c15hp.LIZJ && this.LIZLLL == c15hp.LIZLLL && Intrinsics.areEqual(this.LJ, c15hp.LJ);
    }

    public final int hashCode() {
        int i = (((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImPushGuideUnificationSettingConfig(msgTabBannerPitayModel=");
        sb.append(this.LIZ);
        sb.append(", rtv_notice_move_to_client=");
        sb.append(this.LIZIZ);
        sb.append(", notice_add_show_rule=");
        sb.append(this.LIZJ);
        sb.append(", message_tab_banner_add_show_rule=");
        sb.append(this.LIZLLL);
        sb.append(", noticeLeftIcon=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C15HP() {
        this(true, 1, 1, 1, "https://p3.douyinpic.com/aweme-client-static-resource/after_reply_notice_icon_new@3x.png~tplv-obj.image");
    }

    public C15HP(boolean z, int i, int i2, int i3, String str) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = str;
    }
}
