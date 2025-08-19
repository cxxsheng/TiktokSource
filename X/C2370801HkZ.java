package X;

import O.O;
import Y.AComparatorS100S0000000_52;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1HkZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2370801HkZ implements InterfaceC2371031Hkw {
    public static volatile C2370801HkZ LJIIIIZZ;
    public static int LJIIIZ;
    public static long LJIIJ;
    public int LIZ = 2;
    public final ArrayList<C2370821Hkb> LIZIZ = new ArrayList<>();
    public volatile C2370821Hkb LIZJ = null;
    public volatile JsonObject LIZLLL = null;
    public volatile C681402eX<JsonObject> LJ = null;
    public final File LJFF;
    public final File LJI;
    public final File LJII;

    @Override // X.InterfaceC2371031Hkw
    public final void LIZIZ() {
        this.LIZ = 2;
    }

    @Override // X.InterfaceC2371031Hkw
    public final void getName() {
    }

    @Override // X.InterfaceC2371031Hkw
    public final List<C2371091Hl2> LIZ() {
        Collections.sort(this.LIZIZ, new AComparatorS100S0000000_52(4));
        return this.LIZIZ;
    }

    public static boolean LJIIIIZZ() {
        if (InterfaceC21285918Bq.LIZIZ) {
            int i = InterfaceC21285918Bq.LIZ;
            if (LJIIIZ == 0 || System.currentTimeMillis() - LJIIJ > 60000) {
                Runtime runtime = Runtime.getRuntime();
                LJIIIZ = (int) (((runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory())) / 1024) / 1024);
                LJIIJ = System.currentTimeMillis();
            }
            if (i > LJIIIZ) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC2371031Hkw
    public final void clearAll() {
        try {
            this.LIZIZ.clear();
            File file = this.LJFF;
            if (file != null) {
                FileUtils.removeDir(file.getAbsolutePath());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.rec1.set4", "cleal", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final C2370821Hkb LJII() {
        try {
            new StringBuilder();
            File file = new File(O.C(this.LJI.getAbsolutePath(), "-tmp"));
            if (this.LJI.exists()) {
                LJFF(file);
            } else if (file.exists()) {
                file.renameTo(this.LJI);
            }
            if (!this.LJI.exists()) {
                return null;
            }
            String fileToString = org.apache.commons.io.FileUtils.readFileToString(this.LJI, Charset.forName("UTF-8"));
            C2370821Hkb c2370821Hkb = new C2370821Hkb();
            c2370821Hkb.LIZIZ = fileToString;
            c2370821Hkb.LIZ = 0L;
            return c2370821Hkb;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.rec1.set4", "gsta20con", "java/lang/Exception", ProfileManager.VERSION);
            LJIIL(e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final void LJIILIIL() {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJFF.getAbsolutePath());
            sb.append("-tmp");
            File file = new File(StringBuilderCache.release(sb));
            org.apache.commons.io.FileUtils.forceMkdir(file);
            ArrayList<C2370821Hkb> arrayList = this.LIZIZ;
            if (arrayList != null) {
                Iterator<C2370821Hkb> it = arrayList.iterator();
                while (it.hasNext()) {
                    C2370821Hkb next = it.next();
                    org.apache.commons.io.FileUtils.writeStringToFile(new File(file, String.valueOf(next.LIZ)), next.LIZJ(), Charset.forName("UTF-8"));
                }
            }
            LJFF(this.LJFF);
            file.renameTo(this.LJFF);
            C2370841Hkd.LIZIZ("SettingAndABRecorder", String.format("save path: %s", this.LJFF.getAbsolutePath()));
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.rec1.set4", "sa", "java/io/IOException", ProfileManager.VERSION);
            LJIIL(e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJIIJ() {
        C2370861Hkf c2370861Hkf;
        try {
            if (C2370781HkX.LJIJI.LJIIZILJ.LIZ().booleanValue()) {
                c2370861Hkf = new C2370861Hkf() { // from class: X.1Hkg
                    @Override // X.C2370861Hkf, org.apache.commons.io.DirectoryWalker
                    public final void handleFile(File file, int i, Collection<C2370821Hkb> collection) {
                        try {
                            collection.add(new C2370821Hkb(file, Long.parseLong(file.getName())) { // from class: X.1Hke
                                public final File LIZJ;
                                public volatile boolean LIZLLL;

                                @Override // X.C2370821Hkb
                                public final String LIZJ() {
                                    if (!this.LIZLLL) {
                                        synchronized (this) {
                                            if (!this.LIZLLL) {
                                                try {
                                                    this.LIZIZ = org.apache.commons.io.FileUtils.readFileToString(this.LIZJ, StandardCharsets.UTF_8);
                                                } catch (Throwable th) {
                                                    CatcherTrace.reportThrowable(th, "c.b.ie.sa.sm.rec1.fil57", "gcon2", "java/lang/Throwable", ProfileManager.VERSION);
                                                    C2370801HkZ.LJIIL(th);
                                                }
                                                this.LIZLLL = true;
                                            }
                                        }
                                    }
                                    return this.LIZIZ;
                                }

                                {
                                    this.LIZJ = file;
                                    this.LIZ = j;
                                }
                            });
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.rec1.set52", "hfi", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                };
            } else {
                c2370861Hkf = new C2370861Hkf();
            }
            try {
                c2370861Hkf.walk(LJIIIIZZ.LJFF, LJIIIIZZ.LIZIZ);
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.rec1.set18", "lo", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                LJIIL(e);
            }
            C2370841Hkd.LJ("SettingAndABRecorder", String.format("loadConf from %s", LJIIIIZZ.LJFF.getAbsolutePath()));
            Collections.sort(LJIIIIZZ.LIZIZ, new AComparatorS100S0000000_52(3));
            C2370841Hkd.LJ("SettingAndABRecorder", String.format("loadConf items len %d", Integer.valueOf(LJIIIIZZ.LIZIZ.size())));
        } catch (IllegalStateException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.sa.sm.rec1.set4", "locon26", "java/lang/IllegalStateException", ProfileManager.VERSION);
            LJIIL(e2);
            LJFF(LJIIIIZZ.LJFF);
        }
    }

    @Override // X.InterfaceC2371031Hkw
    public final int LIZJ() {
        JsonObject jsonObjectLIZ;
        if (this.LIZJ == null) {
            return 0;
        }
        if (LJIIIIZZ()) {
            return 2;
        }
        synchronized (C2370801HkZ.class) {
            this.LIZIZ.add(this.LIZJ);
            int size = this.LIZIZ.size() - this.LIZ;
            for (int i = 0; i < size; i++) {
                this.LIZIZ.remove(0);
            }
            C2370751HkU.LIZIZ().getClass();
            if (!C337201Cl.LIZ) {
                Iterator<C2370821Hkb> it = this.LIZIZ.iterator();
                while (it.hasNext()) {
                    C2370821Hkb next = it.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("makeSnapshot md5: ");
                    sb.append(C440290H8e.LIZJ(next.LIZJ()));
                    C2370841Hkd.LIZIZ("SettingAndABRecorder", StringBuilderCache.release(sb));
                }
            }
            LJIILIIL();
            if (this.LIZIZ.size() > 0) {
                C2370821Hkb c2370821Hkb = this.LIZIZ.get(0);
                JsonObject jsonObjectLIZLLL = c2370821Hkb.LIZLLL();
                if (this.LJ != null) {
                    jsonObjectLIZ = this.LJ.LIZ();
                } else {
                    jsonObjectLIZ = this.LIZLLL;
                }
                LJIIJJI(jsonObjectLIZLLL, jsonObjectLIZ, c2370821Hkb.LIZ, this.LIZJ.LIZ);
            }
            C2370841Hkd.LJ("SettingAndABRecorder", "makeSnapshot finished");
            this.LIZJ = null;
        }
        return 1;
    }

    public static void LJIIL(Throwable th) {
        InterfaceC2371021Hkv interfaceC2371021Hkv = C2370781HkX.LJIJI.LIZIZ;
        if (interfaceC2371021Hkv != null) {
            interfaceC2371021Hkv.reportException(-1, th);
        }
    }

    public C2370801HkZ(Context context) {
        new Gson();
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath(), "SettingsRecorder");
        this.LJII = file;
        try {
            org.apache.commons.io.FileUtils.forceMkdir(file);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.rec1.set4", "<i", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.LJFF = new File(this.LJII, MiPushMessage.KEY_CONTENT);
        this.LJI = new File(this.LJII, "stable.json");
    }

    public static void LJFF(File file) {
        try {
            if (file.isFile()) {
                C2370841Hkd.LJ("SettingAndABRecorder", O.C("delete file ", file.getAbsolutePath()));
                IOUtils.deleteFile(file.getAbsolutePath());
            } else {
                C2370841Hkd.LJ("SettingAndABRecorder", O.C("delete dir ", file.getAbsolutePath()));
                FileUtils.removeDir(file.getAbsolutePath());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.rec1.set4", "delfi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static C2370801HkZ LJIIIZ(Context context) {
        if (LJIIIIZZ == null) {
            synchronized (C2370801HkZ.class) {
                if (LJIIIIZZ == null) {
                    LJIIIIZZ = new C2370801HkZ(context);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(LJIIIIZZ.LJFF.getAbsolutePath());
                    sb.append("-tmp");
                    File file = new File(StringBuilderCache.release(sb));
                    if (LJIIIIZZ.LJFF.exists()) {
                        C2370841Hkd.LJ("SettingAndABRecorder", "load contentDir exists");
                        LJFF(file);
                        LJIIJ();
                    } else if (file.exists()) {
                        C2370841Hkd.LJ("SettingAndABRecorder", "renameTo contentDir");
                        file.renameTo(LJIIIIZZ.LJFF);
                        LJIIJ();
                    }
                }
            }
        }
        return LJIIIIZZ;
    }

    @Override // X.InterfaceC2371031Hkw
    public final boolean LJ(C2371091Hl2 c2371091Hl2) {
        if (this.LIZIZ == null || c2371091Hl2 == null) {
            return false;
        }
        C2370841Hkd.LJ("SettingAndABRecorder", String.format("clearSnapshot %d", Long.valueOf(c2371091Hl2.LIZ)));
        boolean zRemove = this.LIZIZ.remove(c2371091Hl2);
        C2370841Hkd.LJ("SettingAndABRecorder", String.format("clearSnapshot items count %d", Integer.valueOf(this.LIZIZ.size())));
        if (zRemove) {
            LJIILIIL();
        }
        return zRemove;
    }

    @Override // X.InterfaceC2371031Hkw
    public final boolean LIZLLL(C2371091Hl2 c2371091Hl2) {
        if (!(c2371091Hl2 instanceof C2370821Hkb)) {
            return false;
        }
        C2370841Hkd.LJ("SettingAndABRecorder", "begin rollBack: snapshot");
        try {
            C2370821Hkb c2370821Hkb = (C2370821Hkb) c2371091Hl2;
            JsonObject jsonObject = (JsonObject) new Gson().fromJson(c2370821Hkb.LIZJ(), JsonObject.class);
            boolean z = C2370751HkU.LIZIZ().LJ;
            C2370781HkX c2370781HkX = C2370781HkX.LJIJI;
            c2370781HkX.LIZIZ.rollBackABAndSettings(jsonObject, System.currentTimeMillis(), z);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJI.getAbsolutePath());
            sb.append("-tmp");
            File file = new File(StringBuilderCache.release(sb));
            org.apache.commons.io.FileUtils.writeStringToFile(file, c2370821Hkb.LIZJ(), Charset.forName("UTF-8"));
            LJFF(this.LJI);
            file.renameTo(this.LJI);
            Keva.getRepo("ab_repo_cold_boot").clear();
            if ("ab_repo_cold_boot".equals(C2370781HkX.LJIJ)) {
                c2370781HkX.LIZLLL();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("rollBack md5: ");
            sb2.append(C440290H8e.LIZJ(c2370821Hkb.LIZJ()));
            C2370841Hkd.LIZIZ("SettingAndABRecorder", StringBuilderCache.release(sb2));
            C2370841Hkd.LJ("SettingAndABRecorder", "end rollBack: snapshot");
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.rec1.set4", "rolbac", "java/lang/Exception", ProfileManager.VERSION);
            LJIIL(e);
            C2370841Hkd.LIZJ("write stable file error", e);
            return false;
        }
    }

    public final void LJIILL(C681402eX<JsonObject> c681402eX, long j) {
        if (c681402eX == null) {
            return;
        }
        synchronized (C2370801HkZ.class) {
            this.LIZJ = C2370821Hkb.LIZIZ(c681402eX, j);
            this.LIZLLL = null;
            this.LJ = c681402eX;
        }
    }

    public static String[] LJI(JsonObject jsonObject, JsonObject jsonObject2) {
        ArrayList arrayList = new ArrayList();
        Set<String> setKeySet = jsonObject.keySet();
        Set<String> setKeySet2 = jsonObject2.keySet();
        for (String str : setKeySet) {
            if (!setKeySet2.contains(str)) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public final void LJIILJJIL(JsonObject jsonObject, long j) {
        if (jsonObject == null) {
            return;
        }
        synchronized (C2370801HkZ.class) {
            String string = jsonObject.toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            C2370751HkU.LIZIZ().getClass();
            if (!C337201Cl.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setConfig md5: ");
                sb.append(C440290H8e.LIZJ(string));
                C2370841Hkd.LIZIZ("SettingAndABRecorder", StringBuilderCache.release(sb));
            }
            C2370821Hkb c2370821Hkb = new C2370821Hkb();
            c2370821Hkb.LIZIZ = string;
            c2370821Hkb.LIZ = j;
            this.LIZJ = c2370821Hkb;
            this.LIZLLL = jsonObject;
            this.LJ = null;
        }
    }

    public final boolean LJIILLIIL(JsonObject jsonObject, long j) {
        JsonObject jsonObjectLIZLLL;
        int length;
        if (jsonObject == null) {
            return true;
        }
        try {
            if (!jsonObject.get("anchor_setting_on").getAsBoolean()) {
                return true;
            }
            if (this.LIZIZ.size() > 0) {
                jsonObjectLIZLLL = this.LIZIZ.get(0).LIZLLL();
            } else {
                jsonObjectLIZLLL = null;
            }
            jsonObject.keySet().size();
            if (jsonObjectLIZLLL == null) {
                length = 0;
            } else {
                length = LJI(jsonObjectLIZLLL, jsonObject).length;
                jsonObjectLIZLLL.keySet().size();
            }
            int asInt = jsonObject.get("anchor_setting_del_num").getAsInt();
            int asInt2 = jsonObject.get("json_anchor_setting").getAsInt();
            int asInt3 = jsonObject.get("customer_anchor_setting").getAsInt();
            int asInt4 = jsonObject.get("python_anchor_setting").getAsInt();
            int asInt5 = jsonObject.get("ab_anchor_setting").getAsInt();
            if (asInt2 == 0 || asInt3 == 0 || asInt4 == 0 || asInt5 == 0 || length > asInt) {
                if (this.LIZIZ.size() <= 0) {
                    return false;
                }
                C2370821Hkb c2370821Hkb = this.LIZIZ.get(0);
                LJIIJJI(c2370821Hkb.LIZLLL(), jsonObject, c2370821Hkb.LIZ, j);
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.rec1.set4", "set1val", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    public static void LJIIJJI(JsonObject jsonObject, JsonObject jsonObject2, long j, long j2) throws JSONException {
        int asInt;
        int asInt2;
        int asInt3;
        int asInt4;
        if (jsonObject != null && jsonObject2 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            Set<String> setKeySet = jsonObject.keySet();
            Set<String> setKeySet2 = jsonObject2.keySet();
            for (String str : setKeySet) {
                if (setKeySet2.contains(str) && !jsonObject.get(str).equals(jsonObject2.get(str))) {
                    arrayList.add(str);
                }
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            ArrayList arrayList2 = new ArrayList();
            Set<String> setKeySet3 = jsonObject.keySet();
            for (String str2 : jsonObject2.keySet()) {
                if (!setKeySet3.contains(str2)) {
                    arrayList2.add(str2);
                }
            }
            String[] strArr2 = (String[]) arrayList2.toArray(new String[0]);
            String[] strArrLJI = LJI(jsonObject, jsonObject2);
            try {
                asInt = jsonObject2.get("json_anchor_setting").getAsInt();
                try {
                    asInt2 = jsonObject2.get("customer_anchor_setting").getAsInt();
                    try {
                        asInt3 = jsonObject2.get("python_anchor_setting").getAsInt();
                        try {
                            asInt4 = jsonObject2.get("ab_anchor_setting").getAsInt();
                        } catch (Exception e) {
                            e = e;
                            CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.rec1.set4", "rcondif", "java/lang/Exception", ProfileManager.VERSION);
                            asInt4 = 0;
                            int length = strArr.length;
                            int length2 = strArr2.length;
                            int length3 = strArrLJI.length;
                            int size = jsonObject.size();
                            Gson gson = C2370771HkW.LIZ;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("changeNum", length);
                            jSONObject.put("newNum", length2);
                            jSONObject.put("delNum", length3);
                            jSONObject.put("stableTotalNum", size);
                            jSONObject.put("stableTimeStamp", j);
                            jSONObject.put("newTimeStamp", j2);
                            jSONObject.put("jsonAnchorSetting", asInt);
                            jSONObject.put("pythonAnchorSetting", asInt3);
                            jSONObject.put("customerAnchorSetting", asInt2);
                            jSONObject.put("abAnchorSetting", asInt4);
                            C2370771HkW.LIZJ(null, "safemode_settings_ab_info", jSONObject);
                            C2370841Hkd.LIZ(String.format("reportSettingsAbInfo %s", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
                            C2370841Hkd.LJ("SettingAndABRecorder", String.format("reportConfigDiff using time %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
                            return;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        asInt3 = 0;
                    }
                } catch (Exception e3) {
                    e = e3;
                    asInt2 = 0;
                    asInt3 = 0;
                    CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.rec1.set4", "rcondif", "java/lang/Exception", ProfileManager.VERSION);
                    asInt4 = 0;
                    int length4 = strArr.length;
                    int length22 = strArr2.length;
                    int length32 = strArrLJI.length;
                    int size2 = jsonObject.size();
                    Gson gson2 = C2370771HkW.LIZ;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("changeNum", length4);
                    jSONObject2.put("newNum", length22);
                    jSONObject2.put("delNum", length32);
                    jSONObject2.put("stableTotalNum", size2);
                    jSONObject2.put("stableTimeStamp", j);
                    jSONObject2.put("newTimeStamp", j2);
                    jSONObject2.put("jsonAnchorSetting", asInt);
                    jSONObject2.put("pythonAnchorSetting", asInt3);
                    jSONObject2.put("customerAnchorSetting", asInt2);
                    jSONObject2.put("abAnchorSetting", asInt4);
                    C2370771HkW.LIZJ(null, "safemode_settings_ab_info", jSONObject2);
                    C2370841Hkd.LIZ(String.format("reportSettingsAbInfo %s", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)));
                    C2370841Hkd.LJ("SettingAndABRecorder", String.format("reportConfigDiff using time %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
                    return;
                }
            } catch (Exception e4) {
                e = e4;
                asInt = 0;
            }
            int length42 = strArr.length;
            int length222 = strArr2.length;
            int length322 = strArrLJI.length;
            int size22 = jsonObject.size();
            Gson gson22 = C2370771HkW.LIZ;
            JSONObject jSONObject22 = new JSONObject();
            try {
                jSONObject22.put("changeNum", length42);
                jSONObject22.put("newNum", length222);
                jSONObject22.put("delNum", length322);
                jSONObject22.put("stableTotalNum", size22);
                jSONObject22.put("stableTimeStamp", j);
                jSONObject22.put("newTimeStamp", j2);
                jSONObject22.put("jsonAnchorSetting", asInt);
                jSONObject22.put("pythonAnchorSetting", asInt3);
                jSONObject22.put("customerAnchorSetting", asInt2);
                jSONObject22.put("abAnchorSetting", asInt4);
            } catch (JSONException e5) {
                CatcherTrace.reportThrowable(e5, "c.b.ie.sa.saf", "rset1abi", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
            }
            C2370771HkW.LIZJ(null, "safemode_settings_ab_info", jSONObject22);
            C2370841Hkd.LIZ(String.format("reportSettingsAbInfo %s", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject22)));
            C2370841Hkd.LJ("SettingAndABRecorder", String.format("reportConfigDiff using time %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            return;
        }
        C2370841Hkd.LIZLLL("SettingAndABRecorder", "reportConfigDiff invalid params");
    }
}
