package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G9M, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G9M {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("capsule_text")
    public final String LIZJ;

    @SerializedName("banner_list")
    public final List<C1920810zyW> LIZLLL;

    @SerializedName("game_section")
    public final C19244910Aq LJ;

    @SerializedName("live_section")
    public final C19244910Aq LJFF;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Extra LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0G9M)) {
            return false;
        }
        C0G9M c0g9m = (C0G9M) obj;
        return this.LIZ == c0g9m.LIZ && Intrinsics.areEqual(this.LIZIZ, c0g9m.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0g9m.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0g9m.LIZLLL) && Intrinsics.areEqual(this.LJ, c0g9m.LJ) && Intrinsics.areEqual(this.LJFF, c0g9m.LJFF) && Intrinsics.areEqual(this.LJI, c0g9m.LJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C1920810zyW> list = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        C19244910Aq c19244910Aq = this.LJ;
        int iHashCode4 = (iHashCode3 + (c19244910Aq == null ? 0 : c19244910Aq.hashCode())) * 31;
        C19244910Aq c19244910Aq2 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (c19244910Aq2 == null ? 0 : c19244910Aq2.hashCode())) * 31;
        Extra extra = this.LJI;
        return iHashCode5 + (extra != null ? extra.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadGameSLResponseNew(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", capsuleText=");
        sb.append(this.LIZJ);
        sb.append(", bannerList=");
        sb.append(this.LIZLLL);
        sb.append(", gameSection=");
        sb.append(this.LJ);
        sb.append(", liveSection=");
        sb.append(this.LJFF);
        sb.append(", extra=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1920810zyW> LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final Extra LIZJ() {
        return this.LJI;
    }

    public final C19244910Aq LIZLLL() {
        return this.LJ;
    }

    public final C19244910Aq LJ() {
        return this.LJFF;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public C0G9M() {
        this(0, null, null, null, null, null, null);
    }

    public C0G9M(int i, String str, String str2, List<C1920810zyW> list, C19244910Aq c19244910Aq, C19244910Aq c19244910Aq2, Extra extra) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = list;
        this.LJ = c19244910Aq;
        this.LJFF = c19244910Aq2;
        this.LJI = extra;
    }
}
