package X;

import android.app.ApplicationExitInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: X.0if3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255260if3 {
    public String LIZ;
    public long LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public int LJ;
    public int LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public String LJIIJJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppExitInfo{mProcessName='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", mTimestamp=");
        sb.append(this.LIZIZ);
        sb.append(", mPid=");
        sb.append(this.LIZJ);
        sb.append(", mReason='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", mStatus=");
        sb.append(this.LJ);
        sb.append(", mImportance=");
        sb.append(this.LJFF);
        sb.append(", mPss='");
        sb.append(this.LJI);
        sb.append('\'');
        sb.append(", mRss='");
        sb.append(this.LJII);
        sb.append('\'');
        sb.append(", mDescription='");
        sb.append(this.LJIIIIZZ);
        sb.append('\'');
        sb.append(", mRealPss=");
        sb.append(this.LJIIIZ);
        sb.append(", mRealRss=");
        sb.append(this.LJIIJ);
        sb.append(", subReason='");
        sb.append(this.LJIIJJI);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static C1255260if3 LIZJ(ApplicationExitInfo applicationExitInfo) {
        String str;
        Object objLIZ;
        C1255260if3 c1255260if3 = new C1255260if3();
        c1255260if3.LIZ = applicationExitInfo.getProcessName();
        c1255260if3.LIZIZ = applicationExitInfo.getTimestamp();
        c1255260if3.LIZJ = applicationExitInfo.getPid();
        c1255260if3.LJFF = applicationExitInfo.getImportance();
        switch (applicationExitInfo.getReason()) {
            case 1:
                str = "EXIT_SELF";
                break;
            case 2:
                str = "SIGNALED";
                break;
            case 3:
                str = "LOW_MEMORY";
                break;
            case 4:
                str = "APP CRASH(EXCEPTION)";
                break;
            case 5:
                str = "APP CRASH(NATIVE)";
                break;
            case 6:
                str = "ANR";
                break;
            case 7:
                str = "INITIALIZATION FAILURE";
                break;
            case 8:
                str = "PERMISSION CHANGE";
                break;
            case 9:
                str = "EXCESSIVE RESOURCE USAGE";
                break;
            case 10:
                str = "USER REQUESTED";
                break;
            case 11:
                str = "USER STOPPED";
                break;
            case 12:
                str = "DEPENDENCY DIED";
                break;
            case 13:
                str = "OTHER KILLS BY SYSTEM";
                break;
            case 14:
                str = "FREEZER";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        c1255260if3.LIZLLL = str;
        c1255260if3.LJ = applicationExitInfo.getStatus();
        c1255260if3.LJIIIZ = applicationExitInfo.getPss();
        c1255260if3.LJIIJ = applicationExitInfo.getRss();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(applicationExitInfo.getPss() / 1024);
        sb.append("M");
        c1255260if3.LJI = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(applicationExitInfo.getRss() / 1024);
        sb2.append("M");
        c1255260if3.LJII = StringBuilderCache.release(sb2);
        c1255260if3.LJIIIIZZ = applicationExitInfo.getDescription();
        try {
            try {
                objLIZ = C02OL.LIZ(applicationExitInfo, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.terminate.jav1", "calmet", "java/lang/Exception", ProfileManager.VERSION);
                Objects.toString(applicationExitInfo);
                objLIZ = null;
            }
            c1255260if3.LJIIJJI = C1255310if8.LIZLLL(((Integer) objLIZ).intValue());
            return c1255260if3;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.terminate.AppExitInfo", "g", "java/lang/Throwable", ProfileManager.VERSION);
            c1255260if3.LJIIJJI = "UNKNOWN";
            return c1255260if3;
        }
    }

    public static void LIZ(Map map, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry entry : ((HashMap) map).entrySet()) {
                jSONObject2.put((String) entry.getKey(), entry.getValue());
            }
            if (!C1265410ivQ.LJII(jSONObject2)) {
                jSONObject.put("custom", jSONObject2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.terminate.AppExitInfo", "appendCustomData", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(Map map, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry entry : ((HashMap) map).entrySet()) {
                jSONObject2.put((String) entry.getKey(), entry.getValue());
            }
            if (!C1265410ivQ.LJII(jSONObject2)) {
                jSONObject.put("filters", jSONObject2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.terminate.AppExitInfo", "appendFilters", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
