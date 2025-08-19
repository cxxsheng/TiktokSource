package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.reparo.core.WandTrick;
import com.bytedance.reparo.core.exception.JavaPatchParseException;
import com.bytedance.reparo.core.exception.PatchException;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1G7i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331311G7i {
    public List<String> LIZJ;
    public final File LJ;
    public final Map<Class, C1G80> LIZ = new HashMap();
    public final List<String> LIZIZ = new ArrayList();
    public final List<Object> LIZLLL = new ArrayList();
    public boolean LJFF = false;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.File LIZ() {
        /*
            r5 = this;
            java.io.File r2 = new java.io.File
            java.io.File r1 = r5.LJ
            java.lang.String r0 = "deoptimize_methods_l.txt"
            r2.<init>(r1, r0)
            java.io.File r3 = new java.io.File
            java.io.File r1 = r5.LJ
            java.lang.String r0 = "deoptimize_methods_mn.txt"
            r3.<init>(r1, r0)
            java.io.File r4 = new java.io.File
            java.io.File r1 = r5.LJ
            java.lang.String r0 = "deoptimize_methods_os.txt"
            r4.<init>(r1, r0)
            java.io.File r2 = new java.io.File
            java.io.File r1 = r5.LJ
            java.lang.String r0 = "deoptimize_methods.txt"
            r2.<init>(r1, r0)
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 25
            if (r1 > r0) goto L3e
            boolean r0 = r3.exists()
            if (r0 == 0) goto L42
            java.io.PrintStream r1 = java.lang.System.out
            java.lang.String r0 = "use deoptimize_methods_mn.txt"
            r1.println(r0)
        L37:
            boolean r0 = X.C0HT2.LJII(r3)
            if (r0 == 0) goto L53
            return r3
        L3e:
            r0 = 30
            if (r1 > r0) goto L51
        L42:
            boolean r0 = r4.exists()
            if (r0 == 0) goto L51
            java.io.PrintStream r1 = java.lang.System.out
            java.lang.String r0 = "use deoptimize_methods_os.txt"
            r1.println(r0)
            r3 = r4
            goto L37
        L51:
            r3 = r2
            goto L37
        L53:
            com.bytedance.reparo.core.exception.JavaPatchParseException r2 = new com.bytedance.reparo.core.exception.JavaPatchParseException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Failed to parse java patch, "
            r1.append(r0)
            java.lang.String r0 = r3.getAbsolutePath()
            r1.append(r0)
            java.lang.String r0 = " not exist"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 108(0x6c, float:1.51E-43)
            r2.<init>(r1, r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2331311G7i.LIZ():java.io.File");
    }

    public C2331311G7i(File file) {
        this.LJ = file;
    }

    public static Map LIZIZ(File file) {
        HashMap map = new HashMap();
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        String strSubstring = null;
        for (String line = bufferedReader.readLine(); !TextUtils.isEmpty(line); line = bufferedReader.readLine()) {
            if (line.startsWith("#")) {
                strSubstring = line.substring(2);
                if (!TextUtils.isEmpty(strSubstring) && !map.containsKey(strSubstring)) {
                    map.put(strSubstring, new HashMap());
                }
            } else if (!TextUtils.isEmpty(strSubstring)) {
                String strTrim = line.trim();
                int iIndexOf = strTrim.indexOf(32);
                String strSubstring2 = strTrim.substring(0, iIndexOf);
                String strSubstring3 = strTrim.substring(iIndexOf + 1);
                if (!TextUtils.isEmpty(strSubstring2) && !TextUtils.isEmpty(strSubstring3)) {
                    if ("<init>".equals(strSubstring2)) {
                        strSubstring2 = C638602Uj.LIZ(strSubstring);
                    }
                    if (((Map) map.get(strSubstring)).containsKey(strSubstring2)) {
                        ((Set) ((Map) map.get(strSubstring)).get(strSubstring2)).add(strSubstring3);
                    } else {
                        HashSet hashSet = new HashSet();
                        hashSet.add(strSubstring3);
                        ((Map) map.get(strSubstring)).put(strSubstring2, hashSet);
                    }
                }
            }
        }
        bufferedReader.close();
        return map;
    }

    public final C19518311Hu LIZJ(Map<String, Map<String, Set<String>>> map, boolean z) {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        C1G80 c1g80;
        C701402hl<Method[], NoClassDefFoundError> c701402hlLJFF;
        T t2;
        Constructor clinitMethod;
        C19518311Hu c19518311Hu = new C19518311Hu();
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            String strLIZ = C638602Uj.LIZ((String) entry.getKey());
            File file = this.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append(".dex");
            File file2 = new File(file, StringBuilderCache.release(sb));
            if (!file2.exists() && z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("parsePatchConfig patch dex file: ");
                sb2.append(file2.getPath());
                sb2.append(" does not exist");
                throw new JavaPatchParseException(StringBuilderCache.release(sb2), 109);
            }
            Map map2 = (Map) entry.getValue();
            if (map2 != null && !map2.isEmpty()) {
                try {
                    try {
                        clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strLIZ, false, C2331311G7i.class.getClassLoader());
                        c1g80 = new C1G80(file2.getPath());
                        if (map2.containsKey("<clinit>") && (clinitMethod = WandTrick.LIZLLL().getClinitMethod(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName)) != null) {
                            if (c1g80.LIZIZ == null) {
                                c1g80.LIZIZ = new ArrayList();
                            }
                            ((ArrayList) c1g80.LIZIZ).add(clinitMethod);
                        }
                        try {
                            c701402hlLJFF = C638502Ui.LJFF(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                            t2 = c701402hlLJFF.LIZ;
                        } catch (NoClassDefFoundError e) {
                            e = e;
                        }
                    } catch (PatchException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.reparo.co.par3.JavaPatchInfoParser", "parsePatchConfig", "com/bytedance/reparo/core/exception/PatchException", ProfileManager.VERSION);
                        throw e2;
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.reparo.co.par3.JavaPatchInfoParser", "parsePatchConfig", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("parsePatchConfig class: ");
                        sb3.append(strLIZ);
                        throw new JavaPatchParseException(StringBuilderCache.release(sb3), e3, 110);
                    }
                } catch (ClassNotFoundException | NoClassDefFoundError e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.reparo.co.par3.JavaPatchInfoParser", "parsePatchConfig", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("skip patch class ");
                    sb4.append(strLIZ);
                    C2331391G7q.LIZJ(StringBuilderCache.release(sb4), e4);
                }
                if (t2 == 0) {
                    for (Method method : c701402hlLJFF.LIZIZ) {
                        String name = method.getName();
                        if (map2.containsKey(name) && ((Set) map2.get(name)).contains(C638602Uj.LIZJ(method))) {
                            if (c1g80.LIZJ == null) {
                                c1g80.LIZJ = new ArrayList();
                            }
                            ((ArrayList) c1g80.LIZJ).add(method);
                        }
                    }
                    for (Constructor<?> constructor : clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructors()) {
                        String name2 = constructor.getName();
                        if (map2.containsKey(name2) && ((Set) map2.get(name2)).contains(C638602Uj.LIZIZ(constructor))) {
                            if (c1g80.LIZIZ == null) {
                                c1g80.LIZIZ = new ArrayList();
                            }
                            ((ArrayList) c1g80.LIZIZ).add(constructor);
                        }
                    }
                    if (c1g80.LIZJ == null && c1g80.LIZIZ == null) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("parsePatchConfig ignore class:");
                        sb5.append(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getName());
                        C2331391G7q.LIZIZ(StringBuilderCache.release(sb5));
                    } else {
                        ((HashMap) c19518311Hu.LIZ).put(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, c1g80);
                    }
                } else {
                    try {
                        throw t2;
                    } catch (NoClassDefFoundError e5) {
                        e = e5;
                        CatcherTrace.reportThrowable(e, "c.b.reparo.co.par3.JavaPatchInfoParser", "parsePatchConfig", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("skip patch class ");
                        sb6.append(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getName());
                        C2331391G7q.LIZJ(StringBuilderCache.release(sb6), e);
                    }
                }
            } else {
                ((HashSet) c19518311Hu.LIZIZ).add(file2.getAbsolutePath());
            }
        }
        return c19518311Hu;
    }
}
