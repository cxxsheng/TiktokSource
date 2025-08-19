package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0egy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102690egy {

    @SerializedName("version")
    public String LIZ;

    @SerializedName("enable_conf")
    public Boolean LIZIZ;

    @SerializedName("post_itemid")
    public ArrayList<String> LIZJ;

    @SerializedName("feed_bar_info")
    public C1102730eh2 LIZLLL;

    @SerializedName("collect_friend_like_panel")
    public C1107970epU LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1102690egy)) {
            return false;
        }
        C1102690egy c1102690egy = (C1102690egy) obj;
        return Intrinsics.areEqual(this.LIZ, c1102690egy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1102690egy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1102690egy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1102690egy.LIZLLL) && Intrinsics.areEqual(this.LJ, c1102690egy.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        C1102730eh2 c1102730eh2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c1102730eh2 == null ? 0 : c1102730eh2.hashCode())) * 31;
        C1107970epU c1107970epU = this.LJ;
        return iHashCode3 + (c1107970epU != null ? c1107970epU.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FriendDiggTask(version=");
        sb.append(this.LIZ);
        sb.append(", enabledConf=");
        sb.append(this.LIZIZ);
        sb.append(", postItemIdList=");
        sb.append(this.LIZJ);
        sb.append(", friendDiggFeedBarInfo=");
        sb.append(this.LIZLLL);
        sb.append(", friendDiggPanel=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final C1102730eh2 LIZIZ() {
        return this.LIZLLL;
    }

    public final C1107970epU LIZJ() {
        return this.LJ;
    }

    public final ArrayList<String> LIZLLL() {
        return this.LIZJ;
    }

    public C1102690egy() {
        this(null, Boolean.FALSE, new ArrayList(), null, null);
    }

    public C1102690egy(String str, Boolean bool, ArrayList<String> postItemIdList, C1102730eh2 c1102730eh2, C1107970epU c1107970epU) {
        Intrinsics.checkNotNullParameter(postItemIdList, "postItemIdList");
        this.LIZ = str;
        this.LIZIZ = bool;
        this.LIZJ = postItemIdList;
        this.LIZLLL = c1102730eh2;
        this.LJ = c1107970epU;
    }
}
