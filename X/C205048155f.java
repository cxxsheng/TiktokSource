package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionCard;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.155f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205048155f {

    @SerializedName("status_code")
    public int LIZ;

    @SerializedName("status_msg")
    public String LIZIZ;

    @SerializedName("card_list")
    public List<SubscriptionCard> LIZJ;

    @SerializedName("next_cursor")
    public long LIZLLL;

    @SerializedName("has_more")
    public boolean LJ;

    @SerializedName("is_mute")
    public boolean LJFF;

    @SerializedName("has_new")
    public boolean LJI;
    public long LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C205048155f)) {
            return false;
        }
        C205048155f c205048155f = (C205048155f) obj;
        return this.LIZ == c205048155f.LIZ && Intrinsics.areEqual(this.LIZIZ, c205048155f.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c205048155f.LIZJ) && this.LIZLLL == c205048155f.LIZLLL && this.LJ == c205048155f.LJ && this.LJFF == c205048155f.LJFF && this.LJI == c205048155f.LJI && this.LJII == c205048155f.LJII;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<SubscriptionCard> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        long j = this.LIZLLL;
        int i2 = (((((((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        long j2 = this.LJII;
        return i2 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscriptionMessageListResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", cardList=");
        sb.append(this.LIZJ);
        sb.append(", nextCursor=");
        sb.append(this.LIZLLL);
        sb.append(", hasMore=");
        sb.append(this.LJ);
        sb.append(", isMute=");
        sb.append(this.LJFF);
        sb.append(", hasNew=");
        sb.append(this.LJI);
        sb.append(", tsForGetRsp=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<SubscriptionCard> LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        return this.LJI;
    }

    public final long LJFF() {
        return this.LIZLLL;
    }

    public final int LJI() {
        return this.LIZ;
    }

    public final boolean LJII() {
        return this.LJFF;
    }

    public C205048155f() {
        this(0, null, null, 0L, false, false, false, 0L);
    }

    public final String LIZ() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("status:");
        sb.append(this.LIZ);
        sb.append(",msg:");
        sb.append(this.LIZIZ);
        sb.append(",isMute:");
        sb.append(this.LJFF);
        sb.append(",hasMore:");
        sb.append(this.LJ);
        sb.append(",next:");
        sb.append(this.LIZLLL);
        sb.append(",size:");
        List<SubscriptionCard> list = this.LIZJ;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        return StringBuilderCache.release(sb);
    }

    public final void LJIIIIZZ(List<SubscriptionCard> list) {
        this.LIZJ = list;
    }

    public static C205048155f LIZIZ(C205048155f c205048155f) {
        int i = c205048155f.LIZ;
        String str = c205048155f.LIZIZ;
        List<SubscriptionCard> list = c205048155f.LIZJ;
        long j = c205048155f.LIZLLL;
        boolean z = c205048155f.LJ;
        boolean z2 = c205048155f.LJFF;
        boolean z3 = c205048155f.LJI;
        long j2 = c205048155f.LJII;
        c205048155f.getClass();
        return new C205048155f(i, str, list, j, z, z2, z3, j2);
    }

    public C205048155f(int i, String str, List<SubscriptionCard> list, long j, boolean z, boolean z2, boolean z3, long j2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = j;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = z3;
        this.LJII = j2;
    }
}
