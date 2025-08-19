package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ivF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265300ivF {
    public final ArrayList<C1265420ivR> LIZ;
    public final int LIZIZ;
    public final C1265420ivR LIZJ;
    public final File LIZLLL;
    public final C1265970iwK LJ;
    public final File LJFF;

    public final boolean LIZ() {
        C1265420ivR c1265420ivR = this.LIZJ;
        if (c1265420ivR != null && "WaitingForGcToComplete".equals(c1265420ivR.LIZIZ)) {
            return true;
        }
        Iterator<C1265420ivR> it = this.LIZ.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            C1265420ivR next = it.next();
            if (next.LJII) {
                if ("WaitingForGcToComplete".equals(next.LIZIZ)) {
                    i++;
                }
                i2++;
            }
        }
        if (i >= 5 || i * 4 > i2) {
            return true;
        }
        return false;
    }

    public final void LIZIZ(JSONObject jSONObject) throws JSONException {
        long j;
        String strLIZ;
        JSONArray jSONArray = new JSONArray();
        Iterator<C1265420ivR> it = this.LIZ.iterator();
        while (it.hasNext()) {
            C1265420ivR next = it.next();
            JSONArray jSONArray2 = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            for (int i = 1; i < next.LJIIIZ.size(); i++) {
                try {
                    jSONArray2.put(next.LJIIIZ.get(i));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.cr.anr1.AnrTraceParser", "getSubThreadList", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            jSONObject2.put("thread_name", next.LJIIIZ.get(0));
            jSONObject2.put("thread_stack", jSONArray2);
            jSONArray.put(jSONObject2);
        }
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("thread_stacks", jSONArray);
            jSONObject3.put("thread_all_count", this.LIZIZ);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cr.anr1.AnrTraceParser", "getSubThreadList", "org/json/JSONException", ProfileManager.VERSION);
        }
        C1265410ivQ.LJIIIZ(jSONObject, "all_thread_stacks", jSONObject3);
        C1265420ivR c1265420ivR = this.LIZJ;
        long j2 = -1;
        if (c1265420ivR != null) {
            j = c1265420ivR.LIZLLL;
            j2 = c1265420ivR.LIZJ;
        } else {
            j = -1;
        }
        C1265410ivQ.LJIIIZ(jSONObject, "main_thread_cpu_tick", Long.valueOf(j + j2));
        final File file = new File(this.LIZLLL, "trace.txt");
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        new AbstractC442880HId(file) { // from class: X.0HIg
            @Override // X.AbstractC442880HId
            public final Pattern LIZ() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^  native: #\\d{1,3} pc [0-9a-f]{8,16} {2}(/(?:[^/]+/)+.*\\.so).*");
            }

            @Override // X.AbstractC442880HId
            public final boolean LIZIZ(String str) {
                return str.startsWith("  native: #");
            }
        }.LIZJ(arrayList);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (!C442920HIh.LIZIZ(str) && !map.containsKey(str) && (strLIZ = NativeBridge.LIZ(str)) != null) {
                map.put(str, strLIZ);
            }
        }
        C442920HIh.LIZLLL(map, jSONObject);
        try {
            if (jSONObject.optJSONObject("app_memory_info") == null && this.LJ.LIZ > 0) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject.put("app_memory_info", jSONObject4);
                jSONObject4.put("max_memory", this.LJ.LIZ);
                jSONObject4.put("free_memory", this.LJ.LIZIZ);
                jSONObject4.put("total_memory", this.LJ.LIZJ);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrTraceParser", "pushToCrashBody", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b5 A[Catch: all -> 0x014c, TryCatch #3 {all -> 0x014c, blocks: (B:30:0x00af, B:32:0x00b5, B:34:0x00bb, B:36:0x00c3, B:38:0x00cf, B:39:0x00d2, B:41:0x00da, B:42:0x00e3, B:44:0x00eb, B:45:0x00f4, B:47:0x00fc, B:49:0x0104, B:51:0x010c, B:52:0x0114, B:54:0x011a, B:56:0x0122, B:57:0x0126, B:59:0x0131, B:62:0x013a), top: B:83:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0150 A[EDGE_INSN: B:88:0x0150->B:71:0x0150 BREAK  A[LOOP:0: B:83:0x00af->B:102:0x00af], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1265300ivF(java.io.File r18, int r19) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1265300ivF.<init>(java.io.File, int):void");
    }
}
