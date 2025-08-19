package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.mapcore2d.ee;
import com.amap.api.mapcore2d.eg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* loaded from: classes41.dex */
public class eb {
    public static String a(Context context, String str, String str2) {
        String strV = cu.v(context);
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(str2);
        sb2.append(strV);
        sb.append(cx.b(StringBuilderCache.release(sb2)));
        sb.append(".jar");
        return StringBuilderCache.release(sb);
    }

    public static void a(Context context, da daVar) {
        try {
            eg.a aVarA = eg.b().a(daVar);
            if (aVarA != null && aVarA.a) {
                synchronized (aVarA) {
                    aVarA.wait();
                }
            }
            aVarA.b = true;
            String strB = b(context, daVar.a(), daVar.b());
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            File file = new File(strB);
            File parentFile = file.getParentFile();
            if (!file.exists()) {
                if (parentFile == null || !parentFile.exists()) {
                    return;
                }
                c(context, daVar.a(), daVar.b());
                return;
            }
            String strA = a(context, a(file.getName()));
            DexFile dexFileLoadDex = DexFile.loadDex(strB, strA, 0);
            if (dexFileLoadDex != null) {
                dexFileLoadDex.close();
                a(context, file, strA, daVar);
            }
            aVarA.b = false;
        } catch (Throwable th) {
            eh.a(th, "BaseLoader", "getInstanceByThread()");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x007a A[EDGE_INSN: B:76:0x007a->B:23:0x007a BREAK  A[LOOP:0: B:17:0x005c->B:22:0x0078], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.content.Context r15, com.amap.api.mapcore2d.dt r16, com.amap.api.mapcore2d.da r17, java.lang.String r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.eb.a(android.content.Context, com.amap.api.mapcore2d.dt, com.amap.api.mapcore2d.da, java.lang.String, java.lang.String):void");
    }

    public static String a(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
        sb.append(File.separator);
        sb.append("pngex");
        return StringBuilderCache.release(sb);
    }

    public static String a(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".o");
        return StringBuilderCache.release(sb);
    }

    public static class a {
        public static ee a(dt dtVar, String str) {
            List listB = dtVar.b(ee.b(str), ee.class);
            if (listB != null && listB.size() > 0) {
                return (ee) listB.get(0);
            }
            return null;
        }

        public static void a(dt dtVar, ee eeVar, String str) {
            dtVar.a(eeVar, str);
        }

        public static List<ee> a(dt dtVar, String str, String str2) {
            return dtVar.b(ee.b(str, str2), ee.class);
        }
    }

    public static String a(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(a(context));
        sb.append(File.separator);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static void b(Context context, String str) {
        dt dtVar = new dt(context, ed.c());
        List<ee> listA = a.a(dtVar, str, "copy");
        eh.a(listA);
        if (listA != null) {
            if (listA.size() > 1) {
                int size = listA.size();
                for (int i = 1; i < size; i++) {
                    c(context, dtVar, listA.get(i).a());
                }
            }
        }
    }

    public static void a(Context context, dt dtVar, String str) {
        c(context, dtVar, a(str));
        c(context, dtVar, str);
    }

    public static String b(Context context, String str, String str2) {
        return a(context, a(context, str, str2));
    }

    public static void c(Context context, dt dtVar, String str) {
        File file = new File(a(context, str));
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        dtVar.a(ee.b(str), ee.class);
    }

    public static void c(final Context context, final String str, final String str2) {
        try {
            eg.b().a().submit(new Runnable() { // from class: com.amap.api.mapcore2d.eb.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        dt dtVar = new dt(context, ed.c());
                        List<ee> listB = dtVar.b(ee.a(str), ee.class);
                        if (listB != null && listB.size() > 0) {
                            for (ee eeVar : listB) {
                                if (!str2.equalsIgnoreCase(eeVar.d())) {
                                    eb.c(context, dtVar, eeVar.a());
                                }
                            }
                        }
                    } catch (Throwable th) {
                        eh.a(th, "FileManager", "clearUnSuitableV");
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public static String a(Context context, dt dtVar, da daVar) {
        List listB = dtVar.b(ee.b(daVar.a(), "copy"), ee.class);
        String strE = null;
        if (listB != null && listB.size() != 0) {
            eh.a((List<ee>) listB);
            for (int i = 0; i < listB.size(); i++) {
                ee eeVar = (ee) listB.get(i);
                if (eh.a(context, dtVar, eeVar.a(), daVar)) {
                    try {
                        a(context, dtVar, daVar, a(context, eeVar.a()), eeVar.e());
                        strE = eeVar.e();
                        return strE;
                    } catch (Throwable th) {
                        eh.a(th, "FileManager", "loadAvailableD");
                    }
                } else {
                    c(context, dtVar, eeVar.a());
                }
            }
        }
        return strE;
    }

    public static void a(dt dtVar, Context context, String str) {
        List<ee> listA = a.a(dtVar, str, "used");
        if (listA != null && listA.size() > 0) {
            for (ee eeVar : listA) {
                if (eeVar != null && eeVar.c().equals(str)) {
                    a(context, dtVar, eeVar.a());
                    List listB = dtVar.b(ee.a(str, eeVar.e()), ee.class);
                    if (listB != null && listB.size() > 0) {
                        ee eeVar2 = (ee) listB.get(0);
                        eeVar2.c("errorstatus");
                        a.a(dtVar, eeVar2, ee.b(eeVar2.a()));
                        File file = new File(a(context, eeVar2.a()));
                        if (file.exists()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        }
                    }
                }
            }
        }
    }

    public static void a(Context context, File file, da daVar) {
        File parentFile = file.getParentFile();
        if (!file.exists() && parentFile != null && parentFile.exists()) {
            c(context, daVar.a(), daVar.b());
        }
    }

    public static void a(Context context, File file, String str, da daVar) throws IOException {
        String strE;
        dt dtVar = new dt(context, ed.c());
        ee eeVarA = a.a(dtVar, file.getName());
        if (eeVarA != null) {
            strE = eeVarA.e();
        } else {
            strE = null;
        }
        File file2 = new File(str);
        if (!TextUtils.isEmpty(strE) && file2.exists()) {
            String strA = cx.a(str);
            String name = file2.getName();
            ee.a aVar = new ee.a(name, strA, daVar.a(), daVar.b(), strE);
            aVar.a("useod");
            a.a(dtVar, aVar.a(), ee.b(name));
        }
    }
}
