package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ekh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1105000ekh {

    @SerializedName("icon")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ;

    @SerializedName("style")
    public String LIZJ;
    public String LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1105000ekh)) {
            return false;
        }
        C1105000ekh c1105000ekh = (C1105000ekh) obj;
        return Intrinsics.areEqual(this.LIZ, c1105000ekh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1105000ekh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1105000ekh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1105000ekh.LIZLLL) && this.LJ == c1105000ekh.LJ && this.LJFF == c1105000ekh.LJFF && this.LJI == c1105000ekh.LJI && this.LJII == c1105000ekh.LJII && this.LJIIIIZZ == c1105000ekh.LJIIIIZZ && this.LJIIIZ == c1105000ekh.LJIIIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((((((((((((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareVideoShowInfo(icon=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", style=");
        sb.append(this.LIZJ);
        sb.append(", taskId=");
        sb.append(this.LIZLLL);
        sb.append(", showTotalTimes=");
        sb.append(this.LJ);
        sb.append(", showDailyTimes=");
        sb.append(this.LJFF);
        sb.append(", showHourTimes=");
        sb.append(this.LJI);
        sb.append(", showMinuteTimes=");
        sb.append(this.LJII);
        sb.append(", isInFreeTime=");
        sb.append(this.LJIIIIZZ);
        sb.append(", dailyValid=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C1105000ekh() {
        this(null, null, null, "", -1, -1, -1, -1, false, true);
    }

    public final void LIZJ(String str) {
        this.LIZJ = str;
    }

    public final void LIZLLL(String str) {
        this.LIZIZ = str;
    }

    public C1105000ekh(String str, String str2, String str3, String taskId, int i, int i2, int i3, int i4, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = taskId;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = i4;
        this.LJIIIIZZ = z;
        this.LJIIIZ = z2;
    }
}
