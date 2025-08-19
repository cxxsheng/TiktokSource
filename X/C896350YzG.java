package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YzG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896350YzG {
    public static final /* synthetic */ int LJIIIIZZ = 0;

    @SerializedName("comment_group_id")
    public final String LIZ;

    @SerializedName("comment_service_id")
    public final String LIZIZ;

    @SerializedName("disable_comment_bar")
    public boolean LIZJ;

    @SerializedName("placeholder")
    public String LIZLLL;

    @SerializedName("card_template")
    public C894650YwW LJ;

    @SerializedName("type")
    public String LJFF;

    @SerializedName("interest_intention_config")
    public C894680YwZ LJI;

    @SerializedName("enable_insert_newest_comment")
    public boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C896350YzG)) {
            return false;
        }
        C896350YzG c896350YzG = (C896350YzG) obj;
        return Intrinsics.areEqual(this.LIZ, c896350YzG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c896350YzG.LIZIZ) && this.LIZJ == c896350YzG.LIZJ && Intrinsics.areEqual(this.LIZLLL, c896350YzG.LIZLLL) && Intrinsics.areEqual(this.LJ, c896350YzG.LJ) && Intrinsics.areEqual(this.LJFF, c896350YzG.LJFF) && Intrinsics.areEqual(this.LJI, c896350YzG.LJI) && this.LJII == c896350YzG.LJII;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C894650YwW c894650YwW = this.LJ;
        int iHashCode4 = (iHashCode3 + (c894650YwW == null ? 0 : c894650YwW.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C894680YwZ c894680YwZ = this.LJI;
        return ((iHashCode5 + (c894680YwZ != null ? c894680YwZ.hashCode() : 0)) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentConfig(commentGroupId=");
        sb.append(this.LIZ);
        sb.append(", commentServiceId=");
        sb.append(this.LIZIZ);
        sb.append(", disableCommentBar=");
        sb.append(this.LIZJ);
        sb.append(", inputHint=");
        sb.append(this.LIZLLL);
        sb.append(", cardTemplate=");
        sb.append(this.LJ);
        sb.append(", type=");
        sb.append(this.LJFF);
        sb.append(", interestIntentionConfig=");
        sb.append(this.LJI);
        sb.append(", enableInsertNewestComment=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C894650YwW LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LJII;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final C894680YwZ LJI() {
        return this.LJI;
    }

    public final String LJII() {
        return this.LJFF;
    }

    public C896350YzG(String str, String str2, boolean z, String str3, C894650YwW c894650YwW, String str4, C894680YwZ c894680YwZ, boolean z2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = str3;
        this.LJ = c894650YwW;
        this.LJFF = str4;
        this.LJI = c894680YwZ;
        this.LJII = z2;
    }
}
