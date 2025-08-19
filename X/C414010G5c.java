package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414010G5c {

    @SerializedName("activity_id")
    public String LIZ;

    @SerializedName("icon_type")
    public int LIZIZ;

    @SerializedName("icon_url")
    public UrlModel LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZLLL;

    @SerializedName("popularity")
    public String LJ;

    @SerializedName("schema")
    public String LJFF;

    @SerializedName("recommend_reason")
    public C414020G5d LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C414010G5c)) {
            return false;
        }
        C414010G5c c414010G5c = (C414010G5c) obj;
        return Intrinsics.areEqual(this.LIZ, c414010G5c.LIZ) && this.LIZIZ == c414010G5c.LIZIZ && Intrinsics.areEqual(this.LIZJ, c414010G5c.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c414010G5c.LIZLLL) && Intrinsics.areEqual(this.LJ, c414010G5c.LJ) && Intrinsics.areEqual(this.LJFF, c414010G5c.LJFF) && Intrinsics.areEqual(this.LJI, c414010G5c.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        UrlModel urlModel = this.LIZJ;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C414020G5d c414020G5d = this.LJI;
        return iHashCode5 + (c414020G5d != null ? c414020G5d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LearningFeedActivityCard(activityId=");
        sb.append(this.LIZ);
        sb.append(", iconType=");
        sb.append(this.LIZIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZJ);
        sb.append(", title=");
        sb.append(this.LIZLLL);
        sb.append(", popularity=");
        sb.append(this.LJ);
        sb.append(", schema=");
        sb.append(this.LJFF);
        sb.append(", recommendReason=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel LIZ() {
        return this.LIZJ;
    }

    public C414010G5c() {
        this(null, 0, null, null, null, null, null);
    }

    public C414010G5c(String str, int i, UrlModel urlModel, String str2, String str3, String str4, C414020G5d c414020G5d) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = urlModel;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = c414020G5d;
    }
}
