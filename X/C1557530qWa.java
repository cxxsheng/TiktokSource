package X;

import com.bytedance.iesgurd.statistic.model.CleanStrategy;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: X.0qWa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557530qWa {
    public final CleanStrategy LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final int LJFF;
    public final int LJI;
    public final String LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, Long.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1557530qWa) {
            return CheckNpe.checkEqual(((C1557530qWa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StatisticCleanData:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final void LIZIZ() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("clean_strategy", this.LIZ.ordinal());
        int i = this.LIZIZ;
        if (i != 0) {
            jSONObject.put("clean_type", i);
        }
        jSONObject.put("stats_type", this.LJFF);
        String str = this.LIZJ;
        if (str != null) {
            jSONObject.put("access_key", str);
        }
        String str2 = this.LIZLLL;
        if (str2 != null) {
            jSONObject.put("channel", str2);
        }
        long j = this.LJ;
        if (j != 0) {
            jSONObject.put("id", j);
        }
        String str3 = this.LJII;
        if (str3 != null) {
            jSONObject.put("clean_group", str3);
        }
        int i2 = this.LJI;
        if (i2 != 0) {
            jSONObject.put("expire_age", i2);
        }
        C1559850qaK.LIZJ("geckosdk_clean_stats", jSONObject);
    }

    public /* synthetic */ C1557530qWa(CleanStrategy cleanStrategy, int i, String str, String str2, long j, int i2, int i3) {
        this(cleanStrategy, i, (i3 & 4) != 0 ? null : str, (i3 & 8) == 0 ? str2 : null, (i3 & 16) != 0 ? 0L : j, (i3 & 32) != 0 ? CameraPositionSearchWaitTime.DEFAULT : i2, 0, null);
    }

    public C1557530qWa(CleanStrategy cleanStrategy, int i, String str, String str2, long j, int i2, int i3, String str3) {
        this.LIZ = cleanStrategy;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = j;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = str3;
    }
}
