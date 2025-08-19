package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.privacy.service.permission.PermissionSceneID;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

@PermissionSceneID(id = "mate_permission_panel")
/* renamed from: X.1DBf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255881DBf extends AbstractC1389580m9h {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("subtitle")
    public final String LIZIZ;

    @SerializedName("subtitle_with_count")
    public final String LIZJ;

    @SerializedName("subtitle_not_mate_can_see")
    public final String LIZLLL;

    @SerializedName("subtitle_only_mate_can_see")
    public final String LJ;

    @SerializedName("icon_dark")
    public final String LJFF;

    @SerializedName("icon_light")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2255881DBf)) {
            return false;
        }
        C2255881DBf c2255881DBf = (C2255881DBf) obj;
        return Intrinsics.areEqual(this.LIZ, c2255881DBf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2255881DBf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2255881DBf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2255881DBf.LIZLLL) && Intrinsics.areEqual(this.LJ, c2255881DBf.LJ) && Intrinsics.areEqual(this.LJFF, c2255881DBf.LJFF) && Intrinsics.areEqual(this.LJI, c2255881DBf.LJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MatePanel(title=");
        sb.append(this.LIZ);
        sb.append(", subtitle=");
        sb.append(this.LIZIZ);
        sb.append(", subtitleWithCount=");
        sb.append(this.LIZJ);
        sb.append(", subtitleNotMateCanSee=");
        sb.append(this.LIZLLL);
        sb.append(", subtitleOnlyMateCanSee=");
        sb.append(this.LJ);
        sb.append(", iconDark=");
        sb.append(this.LJFF);
        sb.append(", iconLight=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public C2255881DBf(String title, String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = title;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
    }
}
