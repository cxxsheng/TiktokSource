package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Frw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407690Frw {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("type")
    public final int LIZJ;

    @SerializedName("user_list")
    public final List<User> LIZLLL;

    @SerializedName("cursor")
    public final long LJ;

    @SerializedName("has_more")
    public final boolean LJFF;

    @SerializedName("input_keyword")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407690Frw)) {
            return false;
        }
        C407690Frw c407690Frw = (C407690Frw) obj;
        return this.LIZ == c407690Frw.LIZ && Intrinsics.areEqual(this.LIZIZ, c407690Frw.LIZIZ) && this.LIZJ == c407690Frw.LIZJ && Intrinsics.areEqual(this.LIZLLL, c407690Frw.LIZLLL) && this.LJ == c407690Frw.LJ && this.LJFF == c407690Frw.LJFF && Intrinsics.areEqual(this.LJI, c407690Frw.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        List<User> list = this.LIZLLL;
        int iHashCode2 = list == null ? 0 : list.hashCode();
        long j = this.LJ;
        int i = (((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str = this.LJI;
        return i + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveSearchUserResponse(statueCode=");
        sb.append(this.LIZ);
        sb.append(", statueMsg=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(", userList=");
        sb.append(this.LIZLLL);
        sb.append(", cursor=");
        sb.append(this.LJ);
        sb.append(", hasMore=");
        sb.append(this.LJFF);
        sb.append(", inputKeyword=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final List<User> LJFF() {
        return this.LIZLLL;
    }

    public C407690Frw() {
        this(0, "", 1, null, 0L, false, "");
    }

    public C407690Frw(int i) {
        this(i, "", 1, null, 0L, false, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C407690Frw(int i, String statueMsg) {
        this(i, statueMsg, 1, null, 0L, false, "");
        Intrinsics.checkNotNullParameter(statueMsg, "statueMsg");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C407690Frw(int i, String statueMsg, int i2) {
        this(i, statueMsg, i2, null, 0L, false, "");
        Intrinsics.checkNotNullParameter(statueMsg, "statueMsg");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C407690Frw(int i, String statueMsg, int i2, List<? extends User> list) {
        this(i, statueMsg, i2, list, 0L, false, "");
        Intrinsics.checkNotNullParameter(statueMsg, "statueMsg");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C407690Frw(int i, String statueMsg, int i2, List<? extends User> list, long j) {
        this(i, statueMsg, i2, list, j, false, "");
        Intrinsics.checkNotNullParameter(statueMsg, "statueMsg");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C407690Frw(int i, String statueMsg, int i2, List<? extends User> list, long j, boolean z) {
        this(i, statueMsg, i2, list, j, z, "");
        Intrinsics.checkNotNullParameter(statueMsg, "statueMsg");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C407690Frw(int i, String statueMsg, int i2, List<? extends User> list, long j, boolean z, String str) {
        Intrinsics.checkNotNullParameter(statueMsg, "statueMsg");
        this.LIZ = i;
        this.LIZIZ = statueMsg;
        this.LIZJ = i2;
        this.LIZLLL = list;
        this.LJ = j;
        this.LJFF = z;
        this.LJI = str;
    }
}
