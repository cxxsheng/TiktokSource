package X;

import com.bytedance.android.live.base.model.user.ProfileTagContent;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0agK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948530agK {

    @SerializedName("profile_tag_content")
    public final ArrayList<ProfileTagContent> LIZ;

    @SerializedName("IsShowDiscussionDegree")
    public final Boolean LIZIZ;

    @SerializedName("DiscussionDegree")
    public final String LIZJ;

    @SerializedName("DiscussionDegreeScore")
    public final String LIZLLL;

    @SerializedName("IsShowAnchorSelected")
    public final Boolean LJ;

    @SerializedName("IsOpenAnchorSelected")
    public final Boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C948530agK)) {
            return false;
        }
        C948530agK c948530agK = (C948530agK) obj;
        return Intrinsics.areEqual(this.LIZ, c948530agK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c948530agK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c948530agK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c948530agK.LIZLLL) && Intrinsics.areEqual(this.LJ, c948530agK.LJ) && Intrinsics.areEqual(this.LJFF, c948530agK.LJFF);
    }

    public final int hashCode() {
        ArrayList<ProfileTagContent> arrayList = this.LIZ;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJFF;
        return iHashCode5 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentUserProfile(profileTagContent=");
        sb.append(this.LIZ);
        sb.append(", isShowDiscussionDegree=");
        sb.append(this.LIZIZ);
        sb.append(", discussionDegree=");
        sb.append(this.LIZJ);
        sb.append(", discussionDegreeScore=");
        sb.append(this.LIZLLL);
        sb.append(", isShowAnchorSelected=");
        sb.append(this.LJ);
        sb.append(", isOpenAnchorSelected=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final ArrayList<ProfileTagContent> LIZJ() {
        return this.LIZ;
    }

    public final Boolean LIZLLL() {
        return this.LJ;
    }

    public final Boolean LJ() {
        return this.LIZIZ;
    }

    public C948530agK() {
        this(null, null, null, null, null, null);
    }

    public C948530agK(ArrayList<ProfileTagContent> arrayList, Boolean bool, String str, String str2, Boolean bool2, Boolean bool3) {
        this.LIZ = arrayList;
        this.LIZIZ = bool;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = bool2;
        this.LJFF = bool3;
    }
}
