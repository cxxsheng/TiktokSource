package com.amap.api.col.s;

import O.O;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Properties;
import java.util.regex.Matcher;

/* loaded from: classes41.dex */
public final class ch {
    public static volatile cg a;
    public static Properties b = b();

    public static void a(cg cgVar, String str) {
        com_amap_api_col_s_ch_com_ss_android_ugc_aweme_lancet_AmapTarget34Lancet_a7(cgVar, str);
    }

    public static Properties b() throws IOException {
        Properties properties = new Properties();
        try {
            properties.load(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(Runtime.getRuntime(), "getprop").getInputStream());
            return properties;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return properties;
        }
    }

    public static cg a() {
        if (a == null) {
            synchronized (ch.class) {
                if (a == null) {
                    try {
                        cg cgVarA = a(Build.MANUFACTURER);
                        if ("".equals(cgVarA.a())) {
                            Iterator it = Arrays.asList(cg.MIUI.a(), cg.Flyme.a(), cg.EMUI.a(), cg.ColorOS.a(), cg.FuntouchOS.a(), cg.SmartisanOS.a(), cg.AmigoOS.a(), cg.Sense.a(), cg.LG.a(), cg.Google.a(), cg.NubiaUI.a()).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    cgVarA = a((String) it.next());
                                    if (!"".equals(cgVarA.a())) {
                                        break;
                                    }
                                } else {
                                    cgVarA = cg.Other;
                                    break;
                                }
                            }
                        }
                        a = cgVarA;
                    } catch (Exception e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
        return a;
    }

    public static boolean a(cg cgVar) {
        if (!TextUtils.isEmpty(b("ro.miui.ui.version.name"))) {
            String strB = b("ro.build.version.incremental");
            a(cgVar, strB);
            cgVar.b(strB);
            return true;
        }
        return false;
    }

    public static boolean c(cg cgVar) {
        String strB = b("ro.build.version.emui");
        if (!TextUtils.isEmpty(strB)) {
            a(cgVar, strB);
            cgVar.b(strB);
            return true;
        }
        return false;
    }

    public static boolean d(cg cgVar) {
        String strB = b("ro.build.version.opporom");
        if (!TextUtils.isEmpty(strB)) {
            a(cgVar, strB);
            cgVar.b(strB);
            return true;
        }
        return false;
    }

    public static boolean e(cg cgVar) {
        String strB = b("ro.vivo.os.build.display.id");
        if (!TextUtils.isEmpty(strB)) {
            a(cgVar, strB);
            cgVar.b(strB);
            return true;
        }
        return false;
    }

    public static boolean f(cg cgVar) {
        String strB = b("ro.smartisan.version");
        if (!TextUtils.isEmpty(strB)) {
            a(cgVar, strB);
            cgVar.b(strB);
            return true;
        }
        return false;
    }

    public static boolean g(cg cgVar) {
        String strB = b("ro.build.display.id");
        if (!TextUtils.isEmpty(strB) && strB.matches("amigo([\\d.]+)[a-zA-Z]*")) {
            a(cgVar, strB);
            cgVar.b(strB);
            return true;
        }
        return false;
    }

    public static boolean h(cg cgVar) {
        String strB = b("ro.letv.release.version");
        if (!TextUtils.isEmpty(strB)) {
            a(cgVar, strB);
            cgVar.b(strB);
            return true;
        }
        return false;
    }

    public static boolean i(cg cgVar) {
        String strB = b("ro.build.sense.version");
        if (!TextUtils.isEmpty(strB)) {
            a(cgVar, strB);
            cgVar.b(strB);
            return true;
        }
        return false;
    }

    public static boolean j(cg cgVar) {
        String strB = b("sys.lge.lgmdm_version");
        if (!TextUtils.isEmpty(strB)) {
            a(cgVar, strB);
            cgVar.b(strB);
            return true;
        }
        return false;
    }

    public static boolean k(cg cgVar) {
        if ("android-google".equals(b("ro.com.google.clientidbase"))) {
            String strB = b("ro.build.version.release");
            cgVar.a(Build.VERSION.SDK_INT);
            cgVar.b(strB);
            return true;
        }
        return false;
    }

    public static boolean l(cg cgVar) {
        String strB = b("ro.build.nubia.rom.code");
        if (!TextUtils.isEmpty(strB)) {
            a(cgVar, strB);
            cgVar.b(strB);
            return true;
        }
        return false;
    }

    public static String b(String str) {
        String property = b.getProperty(O.C("[", str, "]"), null);
        if (TextUtils.isEmpty(property)) {
            return c(str);
        }
        return property.replace("[", "").replace("]", "");
    }

    public static String c(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(Runtime.getRuntime(), "getprop ".concat(String.valueOf(str))).getInputStream()), 1024);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                return line;
            } catch (IOException unused2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean b(cg cgVar) {
        String strB = b("ro.flyme.published");
        String strB2 = b("ro.meizu.setupwizard.flyme");
        if (TextUtils.isEmpty(strB) && TextUtils.isEmpty(strB2)) {
            return false;
        }
        String strB3 = b("ro.build.display.id");
        a(cgVar, strB3);
        cgVar.b(strB3);
        return true;
    }

    public static cg a(String str) {
        if (str != null && str.length() > 0) {
            cg cgVar = cg.MIUI;
            if (str.equals(cgVar.a())) {
                if (a(cgVar)) {
                    return cgVar;
                }
            } else {
                cg cgVar2 = cg.Flyme;
                if (str.equals(cgVar2.a())) {
                    if (b(cgVar2)) {
                        return cgVar2;
                    }
                } else {
                    cg cgVar3 = cg.EMUI;
                    if (str.equals(cgVar3.a())) {
                        if (c(cgVar3)) {
                            return cgVar3;
                        }
                    } else {
                        cg cgVar4 = cg.ColorOS;
                        if (str.equals(cgVar4.a())) {
                            if (d(cgVar4)) {
                                return cgVar4;
                            }
                        } else {
                            cg cgVar5 = cg.FuntouchOS;
                            if (str.equals(cgVar5.a())) {
                                if (e(cgVar5)) {
                                    return cgVar5;
                                }
                            } else {
                                cg cgVar6 = cg.SmartisanOS;
                                if (str.equals(cgVar6.a())) {
                                    if (f(cgVar6)) {
                                        return cgVar6;
                                    }
                                } else {
                                    cg cgVar7 = cg.AmigoOS;
                                    if (str.equals(cgVar7.a())) {
                                        if (g(cgVar7)) {
                                            return cgVar7;
                                        }
                                    } else {
                                        cg cgVar8 = cg.EUI;
                                        if (str.equals(cgVar8.a())) {
                                            if (h(cgVar8)) {
                                                return cgVar8;
                                            }
                                        } else {
                                            cg cgVar9 = cg.Sense;
                                            if (str.equals(cgVar9.a())) {
                                                if (i(cgVar9)) {
                                                    return cgVar9;
                                                }
                                            } else {
                                                cg cgVar10 = cg.LG;
                                                if (str.equals(cgVar10.a())) {
                                                    if (j(cgVar10)) {
                                                        return cgVar10;
                                                    }
                                                } else {
                                                    cg cgVar11 = cg.Google;
                                                    if (str.equals(cgVar11.a())) {
                                                        if (k(cgVar11)) {
                                                            return cgVar11;
                                                        }
                                                    } else {
                                                        cg cgVar12 = cg.NubiaUI;
                                                        if (str.equals(cgVar12.a()) && l(cgVar12)) {
                                                            return cgVar12;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return cg.Other;
        }
        return cg.Other;
    }

    public static void com_amap_api_col_s_ch_com_ss_android_ugc_aweme_lancet_AmapTarget34Lancet_a7(cg cgVar, String str) {
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                com_amap_api_col_s_ch__a$___twin___(cgVar, str);
                return;
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        com_amap_api_col_s_ch__a$___twin___(cgVar, str);
    }

    public static void com_amap_api_col_s_ch__a$___twin___(cg cgVar, String str) {
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([\\d.]+)[^\\d]*").matcher(str);
        if (matcher.find()) {
            try {
                String strGroup = matcher.group(1);
                cgVar.a(strGroup);
                cgVar.a(Integer.parseInt(strGroup.split("\\.")[0]));
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
