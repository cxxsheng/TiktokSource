package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0iL5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242880iL5 {

    @SerializedName("page_type")
    public String LIZ;

    @SerializedName("page_name")
    public String LIZIZ;

    @SerializedName("timestamp")
    public long LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, Object> LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1242880iL5) {
            return CheckNpe.checkEqual(((C1242880iL5) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PageDataManager$PageRecord:%s,%s,%s,%s", LIZIZ());
    }

    public final Map<String, Object> LIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final void LJ() {
        this.LIZ = "activity";
    }

    public C1242880iL5() {
        this("", "", 0L, new LinkedHashMap());
    }

    public final void LIZLLL(String str) {
        this.LIZIZ = str;
    }

    public final void LJFF(long j) {
        this.LIZJ = j;
    }

    public C1242880iL5(String str, String str2, long j, Map<String, Object> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = j;
        this.LIZLLL = map;
    }
}
