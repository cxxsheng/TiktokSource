package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.clientreport.data.Config;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ivA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265250ivA {
    public static String LIZLLL(long j, long j2) {
        float f = j2;
        float f2 = j;
        return f > 0.95f * f2 ? "(95% - 100%]" : f > 0.9f * f2 ? "(90% - 95%]" : f > 0.8f * f2 ? "(80% - 90%]" : f > 0.7f * f2 ? "(70% - 80%]" : f > 0.6f * f2 ? "(60% - 70%]" : f > f2 * 0.5f ? "(50% - 60%]" : "(0% - 50%]";
    }

    public static String LJFF(long j) {
        return j < 0 ? "( - 0s)" : j < 60000 ? "(0s - 1m)" : j < 600000 ? "[1m - 10m)" : j < 3600000 ? "[10m - 1h)" : j < 10800000 ? "[1h - 3h)" : j < 43200000 ? "[3h - 12h)" : j < 86400000 ? "[12h - 1d)" : j < 259200000 ? "[1d - 3d)" : j < 604800000 ? "[3d - 7d)" : j < 1209600000 ? "[7d - 14d)" : j < 2592000000L ? "[14d - 30d)" : "[30d - )";
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x061b A[Catch: all -> 0x0806, TryCatch #4 {all -> 0x0806, blocks: (B:198:0x05fd, B:200:0x0609, B:201:0x0611, B:203:0x0616, B:206:0x061b, B:208:0x062c, B:209:0x0638, B:211:0x064a, B:214:0x0653, B:216:0x0659), top: B:353:0x05fd }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x062c A[Catch: all -> 0x0806, TryCatch #4 {all -> 0x0806, blocks: (B:198:0x05fd, B:200:0x0609, B:201:0x0611, B:203:0x0616, B:206:0x061b, B:208:0x062c, B:209:0x0638, B:211:0x064a, B:214:0x0653, B:216:0x0659), top: B:353:0x05fd }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0659 A[Catch: all -> 0x0806, TryCatch #4 {all -> 0x0806, blocks: (B:198:0x05fd, B:200:0x0609, B:201:0x0611, B:203:0x0616, B:206:0x061b, B:208:0x062c, B:209:0x0638, B:211:0x064a, B:214:0x0653, B:216:0x0659), top: B:353:0x05fd }] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x069f A[Catch: all -> 0x071c, TryCatch #19 {all -> 0x071c, blocks: (B:224:0x0681, B:236:0x069b, B:238:0x069f, B:239:0x06a1, B:241:0x06a5, B:242:0x06aa), top: B:383:0x0681 }] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x06a5 A[Catch: all -> 0x071c, TryCatch #19 {all -> 0x071c, blocks: (B:224:0x0681, B:236:0x069b, B:238:0x069f, B:239:0x06a1, B:241:0x06a5, B:242:0x06aa), top: B:383:0x0681 }] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x06aa A[Catch: all -> 0x071c, TryCatch #19 {all -> 0x071c, blocks: (B:224:0x0681, B:236:0x069b, B:238:0x069f, B:239:0x06a1, B:241:0x06a5, B:242:0x06aa), top: B:383:0x0681 }] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x06f0 A[Catch: all -> 0x071a, TryCatch #17 {all -> 0x071a, blocks: (B:249:0x06cb, B:252:0x06df, B:254:0x06f0, B:255:0x06fd), top: B:379:0x06cb }] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x073b A[Catch: all -> 0x080c, TRY_LEAVE, TryCatch #7 {all -> 0x080c, blocks: (B:267:0x0725, B:268:0x072c, B:270:0x0730, B:272:0x0736, B:274:0x073b), top: B:359:0x0725 }] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x078d  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x083d  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x089b  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x08be  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x08de  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x08fa  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x06ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:399:0x072c A[EDGE_INSN: B:399:0x072c->B:268:0x072c BREAK  A[LOOP:1: B:214:0x0653->B:409:0x0653], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:420:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02c0  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(org.json.JSONObject r35, org.json.JSONObject r36, java.io.File r37) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 2402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1265250ivA.LIZ(org.json.JSONObject, org.json.JSONObject, java.io.File):void");
    }

    public static String LJ(long j) {
        C1252370iaO c1252370iaO = new C1252370iaO("MB");
        c1252370iaO.LIZJ(new Long[]{0L, 1L, 64L, 128L, 256L, 384L, 512L, 768L, 1024L, 1536L});
        return c1252370iaO.LIZ(j);
    }

    public static void LIZIZ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        boolean z;
        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("app_memory_info");
        if (jSONObjectOptJSONObject != null) {
            long jOptLong = jSONObjectOptJSONObject.optLong("max_memory");
            long jOptLong2 = jSONObjectOptJSONObject.optLong("free_memory");
            long jOptLong3 = jSONObjectOptJSONObject.optLong("total_memory");
            long j = jOptLong3 - jOptLong2;
            if (j > 0) {
                long j2 = j / Config.DEFAULT_MAX_FILE_LENGTH;
                C1252370iaO c1252370iaO = new C1252370iaO("MB");
                c1252370iaO.LIZIZ(512L, 64L);
                C1265410ivQ.LIZJ("java_heap_range", c1252370iaO.LIZ(j2), jSONObject);
                if (jOptLong > j) {
                    C1265410ivQ.LIZJ("java_heap_alloc_usage", LIZLLL(jOptLong3, j), jSONObject);
                    C1265410ivQ.LIZJ("java_heap_usage", LIZLLL(jOptLong, jOptLong3), jSONObject);
                }
            }
            if (j > jOptLong * 0.95f) {
                z = true;
            } else {
                z = false;
            }
            C1265410ivQ.LIZJ("java_heap_leak", String.valueOf(z), jSONObject);
        }
    }

    public static boolean LJI(File file, String str, int i) {
        File file2 = new File(file, str);
        if (file2.exists() && file2.length() > i) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5, types: [org.json.JSONObject] */
    public static void LIZJ(JSONObject jSONObject, JSONObject jSONObject2, File file, boolean z) throws JSONException {
        boolean z2;
        boolean z3;
        JSONObject jSONObject3;
        boolean z4;
        String[] strArrLJJ;
        String str;
        long j;
        boolean zLJJIJIIJI = NativeBridge.LJJIJIIJI();
        long jLJJIIZI = NativeBridge.LJJIIZI(file.getAbsolutePath(), true);
        if (NativeBridge.LJJIJ(file.getAbsolutePath()) > 60000) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1265410ivQ.LIZIZ("vma_leak", Boolean.valueOf(z2), jSONObject);
        if (jLJJIIZI > 0) {
            if (zLJJIJIIJI) {
                C1265410ivQ.LIZJ("vm_peak_range", C1266390ix0.LIZ(jLJJIIZI), jSONObject);
                z3 = false;
            } else {
                C1265410ivQ.LIZJ("vm_peak_usage", C1266390ix0.LIZIZ(jLJJIIZI, z), jSONObject);
                float f = jLJJIIZI * 1024;
                if (z) {
                    j = 4294967296L;
                } else {
                    j = 3221225472L;
                }
                if (f > j * 0.9f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                C1265410ivQ.LIZIZ("memory_leak", Boolean.valueOf(z3), jSONObject);
            }
        } else {
            z3 = false;
        }
        long jLJJIIZI2 = NativeBridge.LJJIIZI(file.getAbsolutePath(), false);
        ?? r8 = "vmsize_range";
        if (jLJJIIZI2 > 0) {
            if (zLJJIJIIJI) {
                C1265410ivQ.LIZJ("vmsize_range", C1266390ix0.LIZ(jLJJIIZI2), jSONObject);
            } else {
                C1265410ivQ.LIZJ("vmsize_range", C1266390ix0.LIZIZ(jLJJIIZI2, z), jSONObject);
            }
        } else {
            C1265410ivQ.LIZJ("vmsize_range", "(0 - 0)", jSONObject);
        }
        try {
            r8 = jSONObject2;
            r8.put("memory_size", jLJJIIZI2);
            jSONObject3 = r8;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.uti.jso11", "appendLong", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject3 = r8;
        }
        long jLJJIIZ = NativeBridge.LJJIIZ(file.getAbsolutePath());
        try {
            jSONObject3.put("rss", jLJJIIZ);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cr.uti.jso11", "appendLong", "org/json/JSONException", ProfileManager.VERSION);
        }
        long j2 = 1024 * jLJJIIZ;
        if (j2 > 209715200) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (jLJJIIZ > 0) {
            if (j2 > 5368709120L) {
                str = "(5GB - MAX)";
            } else if (j2 > 4294967296L) {
                str = "(4GB - 5GB]";
            } else if (j2 > 3221225472L) {
                str = "(3GB - 4GB]";
            } else if (j2 > 2147483648L) {
                str = "(2GB - 3GB]";
            } else if (j2 > 1073741824) {
                str = "(1GB - 2GB]";
            } else if (j2 > 939524096) {
                str = "(896MB - 1GB]";
            } else if (j2 > 805306368) {
                str = "(768MB - 896MB]";
            } else if (j2 > 671088640) {
                str = "(640MB - 768MB]";
            } else if (j2 > 536870912) {
                str = "(512MB - 640MB]";
            } else if (j2 > 402653184) {
                str = "(384MB - 512MB]";
            } else if (j2 > 268435456) {
                str = "(256MB - 384MB]";
            } else if (j2 > 134217728) {
                str = "(128MB - 256MB]";
            } else {
                str = "(0MB - 128MB]";
            }
            C1265410ivQ.LIZJ("rss_size_range", str, jSONObject);
        }
        if ((z3 || z2 || z4) && (strArrLJJ = NativeBridge.LJJ(file.getAbsolutePath())) != null && strArrLJJ.length == 5) {
            C1265410ivQ.LIZJ("native_oom_reason", strArrLJJ[0], jSONObject);
            C1265410ivQ.LIZJ("vma_leak_reason", strArrLJJ[1], jSONObject);
            C1265410ivQ.LIZJ("mem_rss_reason", strArrLJJ[2], jSONObject);
            C1265410ivQ.LIZJ("mem_pss_reason", strArrLJJ[3], jSONObject);
            C1265410ivQ.LIZJ("mem_ref_reason", strArrLJJ[4], jSONObject);
        }
    }
}
