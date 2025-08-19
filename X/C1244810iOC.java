package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: X.0iOC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244810iOC {

    @SerializedName("requestCode")
    public final Integer LIZ;

    @SerializedName("postData")
    public String LIZIZ;

    @SerializedName("needContext")
    public final boolean LIZJ;

    @SerializedName("tags")
    public final Map<String, String> LIZLLL;

    @SerializedName("sampleRate")
    public final Integer LJ;

    @SerializedName("sampleRateStrategy")
    public final String LJFF;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1244810iOC) {
            return CheckNpe.checkEqual(((C1244810iOC) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PermissionAppLogHelper$ApiReportDataInKeva:%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public C1244810iOC() {
        this(null, null, false, null, null, null);
    }

    public final C1244800iOB LIZ() {
        JSONObject jSONObject = null;
        try {
            String str = this.LIZIZ;
            if (str != null) {
                jSONObject = new JSONObject(str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.timon_monitor_impl.uti.PermissionAppLogHelper$ApiReportDataInKeva", "changeToDataInRam", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return new C1244800iOB(this.LIZ, jSONObject, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF);
    }

    public C1244810iOC(Integer num, String str, boolean z, Map<String, String> map, Integer num2, String str2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = map;
        this.LJ = num2;
        this.LJFF = str2;
    }
}
