package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.crash.CrashSummary;
import com.bytedance.crash.entity.CrashBody;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.general.RomInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ivI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265330ivI extends CrashSummary {
    public static final String c;
    public static final Pattern d;
    public final String a;
    public final boolean b;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(CrashType.JAVA);
        sb.append(".summary");
        c = StringBuilderCache.release(sb);
        d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^start_time=(\\d+)\\nstart_up_time=(\\d+)\\ncrash_time=(\\d+)\\nprocess_name=(.*)\\nthread_name=(.*)\\npid=(\\d+)\\ntid=(\\d+)\\noom=(\\d+)\\nlaunch=(\\d+)\\nthrowable=(.*)");
    }

    @Override // com.bytedance.crash.crash.CrashSummary
    public final String loadStackTrace() throws IOException {
        String str;
        String strLJFF = C1265480ivX.LJFF(new File(this.mDirectory, "throwable.txt"));
        if (TextUtils.isEmpty(strLJFF)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a);
            sb.append("\n\tat InvalidStack.NoStackAvailable: ");
            if (this.b) {
                str = "Is OOM";
            } else {
                str = "Not OOM";
            }
            sb.append(str);
            sb.append(" (SourceFile.java:-1).\n");
            return StringBuilderCache.release(sb);
        }
        return strLJFF;
    }

    @Override // com.bytedance.crash.crash.CrashSummary
    public final JSONObject getOriginalBody(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (this.mCrashType == CrashType.LAUNCH && (jSONArrayOptJSONArray = jSONObject.optJSONArray("data")) != null && jSONArrayOptJSONArray.length() > 0) {
            return jSONArrayOptJSONArray.optJSONObject(0);
        }
        return jSONObject;
    }

    @Override // com.bytedance.crash.crash.CrashSummary
    public final void appendSpecialFilter(JSONObject jSONObject) throws JSONException {
        String str;
        String strTrim;
        CrashType crashType = this.mCrashType;
        CrashType crashType2 = CrashType.LAUNCH;
        if (crashType == crashType2) {
            jSONObject = getOriginalBody(jSONObject);
        }
        JSONObject jSONObjectLJ = C1265410ivQ.LJ("filters", jSONObject);
        if (new File(this.mDirectory, "ignore").exists()) {
            C1265410ivQ.LJIIIZ(jSONObjectLJ, "has_ignore", String.valueOf(true));
        }
        CrashType crashType3 = this.mCrashType;
        if ((crashType3 == crashType2 || crashType3 == CrashType.JAVA) && (str = this.mStackTrace) != null) {
            try {
                if (!str.isEmpty()) {
                    String[] strArrSplit = str.split("\n", 2);
                    if (strArrSplit.length != 0) {
                        int iIndexOf = strArrSplit[0].indexOf(58);
                        if (iIndexOf == -1) {
                            iIndexOf = strArrSplit[0].indexOf(65306);
                        }
                        if (iIndexOf != -1) {
                            strTrim = strArrSplit[0].substring(0, iIndexOf).trim();
                        } else {
                            strTrim = strArrSplit[0].trim();
                        }
                        if (strTrim != null) {
                            C1265410ivQ.LJIIIZ(jSONObjectLJ, "java_reason", strTrim);
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.cr.JavaCrashSummary", "extractCrashType", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        C1265410ivQ.LJIIIZ(jSONObjectLJ, "from_custom", Boolean.FALSE);
    }

    @Override // com.bytedance.crash.crash.CrashSummary
    public final void assemblySpecialCrashBody(CrashBody crashBody, Header header) throws JSONException {
        String strLIZIZ;
        C442920HIh.LIZJ(this.mDirectory, crashBody.getJson(), false);
        crashBody.put("isOOM", Boolean.valueOf(this.b));
        C1265590ivi c1265590iviLIZ = C1265590ivi.LIZ();
        if (c1265590iviLIZ != null) {
            if (c1265590iviLIZ.LIZLLL == null) {
                synchronized (c1265590iviLIZ) {
                    if (c1265590iviLIZ.LIZLLL == null) {
                        c1265590iviLIZ.LIZLLL = RomInfo.get(c1265590iviLIZ.LIZ);
                    }
                }
            }
            strLIZIZ = c1265590iviLIZ.LIZLLL.getRandomDeviceId();
        } else {
            strLIZIZ = C1288110jW2.LIZIZ();
        }
        crashBody.put("launch_did", strLIZIZ);
        if (this.mCrashType == CrashType.LAUNCH) {
            crashBody.put("crash_type", "java");
            crashBody.put("event_type", "start_crash");
            crashBody.put("stack", String.valueOf(crashBody.getJson().remove("data")));
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("data", new JSONArray().put(crashBody.getJson()));
                crashBody.setJson(jSONObject);
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.cr.JavaCrashSummary", "assemblySpecialCrashBody", "org/json/JSONException", ProfileManager.VERSION);
                return;
            }
        }
        crashBody.put("isJava", 1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1265330ivI(File file, long j, long j2, long j3, String str, String str2, int i, int i2, boolean z, String str3, boolean z2) {
        CrashType crashType;
        if (z2) {
            crashType = CrashType.LAUNCH;
        } else {
            crashType = CrashType.JAVA;
        }
        super(file, crashType, j, j2, j3, str, str2, i, i2);
        this.a = str3;
        this.b = z;
        this.mStackTrace = loadStackTrace();
    }
}
