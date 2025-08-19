package X;

import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.crash.CrashSummary;
import com.bytedance.crash.dumper.MemoryInfo;
import com.bytedance.crash.dumper.Scraps;
import com.bytedance.crash.entity.CrashBody;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iv9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265240iv9 extends CrashSummary {
    public static final String f;
    public static final Pattern g;
    public final boolean a;
    public String b;
    public final C1265300ivF c;
    public C1265260ivB d;
    public C1265270ivC e;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(CrashType.ANR);
        sb.append(".summary");
        f = StringBuilderCache.release(sb);
        g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^start_time=(\\d+)\\nstart_up_time=(\\d+)\\ncrash_time=(\\d+)\\nprocess_name=(.*)\\npid=(\\d+)\\nby_signal=(.*)");
    }

    @Override // com.bytedance.crash.crash.CrashSummary
    public final String loadStackTrace() throws JSONException {
        String string;
        boolean z;
        JSONObject jSONObject = new JSONObject();
        C1265420ivR c1265420ivR = this.c.LIZJ;
        if (c1265420ivR != null) {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = c1265420ivR.LJIIIZ.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append('\n');
            }
            string = sb.toString();
        } else {
            string = null;
        }
        this.b = string;
        if (TextUtils.isEmpty(string)) {
            this.b = C1265480ivX.LJFF(new File(this.mDirectory, "main_stack.txt"));
        }
        if (TextUtils.isEmpty(this.b)) {
            this.b = "at InvalidStack.NoStackAvailable(Invalid.java:1).\n";
        }
        try {
            jSONObject.put("mainStackFromTrace", this.b);
            if (this.b == "at InvalidStack.NoStackAvailable(Invalid.java:1).\n") {
                z = true;
            } else {
                z = false;
            }
            jSONObject.put("invalid", z);
            jSONObject.put("is_new_stack", 10);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.anr1.AnrSummary", "loadStackTrace", "org/json/JSONException", ProfileManager.VERSION);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public static C1265240iv9 LIZLLL(File file) {
        File file2 = new File(file, f);
        String strLJFF = C1265480ivX.LJFF(file2);
        if (!TextUtils.isEmpty(strLJFF)) {
            try {
                Matcher matcher = g.matcher(strLJFF);
                if (matcher.find() && matcher.groupCount() == 6) {
                    return new C1265240iv9(file2.getParentFile(), Long.parseLong(matcher.group(1)), Long.parseLong(matcher.group(2)), Long.parseLong(matcher.group(3)), matcher.group(4), Integer.parseInt(matcher.group(5)), Boolean.parseBoolean(matcher.group(6)));
                }
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrSummary", "lo", "java/lang/Throwable", ProfileManager.VERSION);
                C1263980it7.LIZJ("NPTH_ANR_ERROR_LOAD", th);
                return null;
            }
        }
        return null;
    }

    public final void LIZIZ(JSONObject jSONObject) throws JSONException, IOException {
        String strOptString = jSONObject.optString("data");
        if (!TextUtils.isEmpty(strOptString) && strOptString.startsWith("{\"mainStackFromTrace\":\"\\\"main\\\"")) {
            String strLJFF = C1265480ivX.LJFF(new File(this.mDirectory, "main_stack.txt"));
            if (TextUtils.isEmpty(strLJFF)) {
                return;
            }
            String[] strArrSplit = strLJFF.split("\n");
            JSONArray jSONArray = new JSONArray();
            for (String str : strArrSplit) {
                jSONArray.put(str);
            }
            C1260250in6.LIZ(jSONObject, "main_stack_2nd", jSONArray);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:200)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:61)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:281)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:281)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Failed to find 'out' block for switch in B:92:0x0276. Please report as an issue. */
    @Override // com.bytedance.crash.crash.CrashSummary
    public final void appendSpecialFilter(org.json.JSONObject r22) {
        /*
            Method dump skipped, instructions count: 1610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1265240iv9.appendSpecialFilter(org.json.JSONObject):void");
    }

    @Override // com.bytedance.crash.crash.CrashSummary
    public final boolean upload(C1265600ivj c1265600ivj, JSONObject jSONObject) {
        boolean zUpload = super.upload(c1265600ivj, jSONObject);
        if (!C1264740iuL.LIZ && !zUpload) {
            C1265480ivX.LJ(this.mDirectory);
        }
        return zUpload;
    }

    @Override // com.bytedance.crash.crash.CrashSummary
    public final void assemblySpecialCrashBody(CrashBody crashBody, Header header) throws JSONException {
        try {
            crashBody.put("is_anr", 1);
            this.c.LIZIZ(crashBody.getJson());
            C1265260ivB c1265260ivB = new C1265260ivB(this.mDirectory);
            this.d = c1265260ivB;
            c1265260ivB.LJII(crashBody.getJson());
            C1265490ivY.LIZIZ(crashBody.getJson());
            C1252350iaM.LJIIJ(crashBody.getJson());
            this.e = new C1265270ivC(this.mDirectory, crashBody.getJson(), this.c, this.d);
            C1265270ivC.LJIIIZ(this.mDirectory, crashBody.getJson());
            LIZIZ(crashBody.getJson());
            C1255280if5.LIZ(crashBody.getJson());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrSummary", "assemblySpecialCrashBody", "java/lang/Throwable", ProfileManager.VERSION);
            C1263980it7.LIZLLL(th);
        }
        if ((!TextUtils.isEmpty(this.d.LIZ)) && this.b != "at InvalidStack.NoStackAvailable(Invalid.java:1).\n") {
            if (Build.VERSION.SDK_INT >= 30 && C1264740iuL.LIZLLL) {
                String strOptString = crashBody.getJson().optString("exit_reason");
                if (!TextUtils.isEmpty(strOptString) && !strOptString.contains("6")) {
                    C1265410ivQ.LJIIIZ(header.getJson(), "aid", 2010);
                    return;
                }
                return;
            }
            return;
        }
        C1265410ivQ.LJIIIZ(header.getJson(), "aid", 2010);
    }

    @Override // com.bytedance.crash.crash.CrashSummary
    public final void loadCrashInfo(JSONObject jSONObject, JSONObject jSONObject2, File file) throws JSONException, IOException, NumberFormatException {
        InterfaceC1264110itK bodyDumper;
        MemoryInfo.LIZIZ(jSONObject, file);
        C1268740j0n.LIZLLL(file, jSONObject);
        if (file != null) {
            C1265370ivM.LJ(jSONObject, file.getParentFile());
        }
        C1265400ivP.LIZJ(jSONObject, file);
        C1252350iaM.LJIIIZ(jSONObject, file);
        C1265440ivT.LJI(file, jSONObject);
        Scraps.pushTo(jSONObject, file);
        C1265350ivK.LIZJ(jSONObject, file);
        C1265600ivj appMonitor = MonitorManager.getAppMonitor();
        if (appMonitor != null && (bodyDumper = appMonitor.getBodyDumper()) != null) {
            ((C1265380ivN) bodyDumper).LIZLLL(jSONObject, jSONObject2, file);
        }
    }

    public static void LIZJ(long j, File file, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file);
        sb.append("/");
        sb.append(f);
        C1265760ivz c1265760ivz = new C1265760ivz(StringBuilderCache.release(sb));
        String strLIZJ = C442860HIb.LIZJ();
        long jLIZIZ = C1264990iuk.LIZIZ();
        long j2 = C1264990iuk.LIZ().LJFF;
        int iMyPid = Process.myPid();
        c1265760ivz.LIZLLL("start_time=");
        c1265760ivz.LIZ.LIZJ(jLIZIZ);
        c1265760ivz.LIZ.LIZ('\n');
        c1265760ivz.LIZLLL("start_up_time=");
        c1265760ivz.LIZ.LIZJ(j2);
        c1265760ivz.LIZ.LIZ('\n');
        c1265760ivz.LIZLLL("crash_time=");
        c1265760ivz.LIZ.LIZJ(j);
        c1265760ivz.LIZ.LIZ('\n');
        c1265760ivz.LIZLLL("process_name=");
        c1265760ivz.LIZLLL(strLIZJ);
        c1265760ivz.LIZ.LIZ('\n');
        c1265760ivz.LIZLLL("pid=");
        c1265760ivz.LIZ.LIZIZ(iMyPid);
        c1265760ivz.LIZ.LIZ('\n');
        c1265760ivz.LIZLLL("by_signal=");
        c1265760ivz.LJFF(z);
        c1265760ivz.LIZ.LIZ('\n');
        c1265760ivz.LJI();
    }

    public C1265240iv9(File file, long j, long j2, long j3, String str, int i, boolean z) {
        super(file, CrashType.ANR, j, j2, j3, str, "main", i, i);
        this.a = z;
        this.c = new C1265300ivF(file, i);
        this.mStackTrace = loadStackTrace();
    }
}
