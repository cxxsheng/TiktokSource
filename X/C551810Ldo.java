package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBg;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ldo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551810Ldo {

    @SerializedName("conversation_id")
    public final String LIZ;

    @SerializedName("background")
    public final ChatThemeBg LIZIZ;

    @SerializedName("share_to_others")
    public final boolean LIZJ;

    @SerializedName("template_theme_key")
    public final String LIZLLL;

    @SerializedName("from")
    public final String LJ;

    @SerializedName("upgrade_has_background")
    public final Boolean LJFF;

    @SerializedName("upgrade_is_close_friend")
    public final Boolean LJI;

    @SerializedName("only_background")
    public final Boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C551810Ldo)) {
            return false;
        }
        C551810Ldo c551810Ldo = (C551810Ldo) obj;
        return Intrinsics.areEqual(this.LIZ, c551810Ldo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c551810Ldo.LIZIZ) && this.LIZJ == c551810Ldo.LIZJ && Intrinsics.areEqual(this.LIZLLL, c551810Ldo.LIZLLL) && Intrinsics.areEqual(this.LJ, c551810Ldo.LJ) && Intrinsics.areEqual(this.LJFF, c551810Ldo.LJFF) && Intrinsics.areEqual(this.LJI, c551810Ldo.LJI) && Intrinsics.areEqual(this.LJII, c551810Ldo.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ChatThemeBg chatThemeBg = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (chatThemeBg == null ? 0 : chatThemeBg.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJI;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJII;
        return iHashCode6 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(convId=");
        sb.append(this.LIZ);
        sb.append(", customBg=");
        sb.append(this.LIZIZ);
        sb.append(", shareToOther=");
        sb.append(this.LIZJ);
        sb.append(", themeId=");
        sb.append(this.LIZLLL);
        sb.append(", from=");
        sb.append(this.LJ);
        sb.append(", upgradeHasBg=");
        sb.append(this.LJFF);
        sb.append(", upgradeIsCloseFriend=");
        sb.append(this.LJI);
        sb.append(", onlySetBG=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C551810Ldo() {
        this("", null, false, null, null, null, null, Boolean.FALSE);
    }

    public C551810Ldo(String str, ChatThemeBg chatThemeBg, boolean z, String str2, String str3, Boolean bool, Boolean bool2, Boolean bool3) {
        this.LIZ = str;
        this.LIZIZ = chatThemeBg;
        this.LIZJ = z;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = bool;
        this.LJI = bool2;
        this.LJII = bool3;
    }
}
