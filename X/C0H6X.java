package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0H6X, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H6X {
    public static final C0H6X LIZ = new C0H6X();

    public static C0H4Z LIZIZ() throws IOException {
        Object objCreateFailure;
        boolean z;
        String strLIZJ = LIZJ("ro.build.version.emui");
        Object obj = null;
        if (StringsKt__StringsKt.contains$default((CharSequence) strLIZJ, (CharSequence) "EmotionUI", false, 2, (Object) null)) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.system.BuildEx");
                objCreateFailure = Boolean.valueOf(Intrinsics.areEqual("harmony", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getOsBrand", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0])));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.sho2.sho7.rom", "getRomEntity$ug_legacy_release", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                return new C0H4Z("harmony_os", LIZJ("ro.huawei.build.display.id"));
            }
            return new C0H4Z("emui", LIZJ("ro.huawei.build.display.id"));
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) strLIZJ, (CharSequence) "MagicUI", false, 2, (Object) null)) {
            return new C0H4Z("magic_ui", strLIZJ);
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) strLIZJ, (CharSequence) "MagicOS", false, 2, (Object) null)) {
            return new C0H4Z("magic_od", strLIZJ);
        }
        String strLIZJ2 = LIZJ("ro.miui.ui.version.name");
        if (strLIZJ2.length() > 0) {
            return new C0H4Z("miui", strLIZJ2);
        }
        String strLIZJ3 = LIZJ("ro.build.version.opporom");
        if (strLIZJ3.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return new C0H4Z("color_os", strLIZJ3);
        }
        String strLIZJ4 = LIZJ("ro.build.version.oplusrom");
        if (strLIZJ4.length() > 0) {
            return new C0H4Z("color_os", strLIZJ4);
        }
        String strLIZJ5 = LIZJ("ro.vivo.os.build.display.id");
        if (StringsKt__StringsKt.contains$default((CharSequence) strLIZJ5, (CharSequence) "Funtouch", false, 2, (Object) null)) {
            return new C0H4Z("funtouch_os", strLIZJ5);
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) strLIZJ5, (CharSequence) "OriginOS", false, 2, (Object) null)) {
            return new C0H4Z("origin_os", strLIZJ5);
        }
        return new C0H4Z("unknown", "");
    }

    public static String LIZ(String str) {
        boolean z;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "0.0.0";
        }
        String[] strArr = (String[]) new Regex("\\.").split(str, 0).toArray(new String[0]);
        int length = strArr.length;
        if (length != 1) {
            if (length != 2) {
                if (length != 3) {
                    return "0.0.0";
                }
                return str;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strArr[0]);
            sb.append('.');
            sb.append(strArr[1]);
            sb.append(".0");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strArr[0]);
        sb2.append(".0.0");
        return StringBuilderCache.release(sb2);
    }

    public static String LIZJ(String str) throws IOException {
        BufferedReader bufferedReader;
        String str2 = "";
        try {
            Runtime runtime = Runtime.getRuntime();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getprop ");
            sb.append(str);
            Process processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(runtime, StringBuilderCache.release(sb));
            bufferedReader = new BufferedReader(new InputStreamReader(processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.getInputStream()), 1024);
            try {
                String line = bufferedReader.readLine();
                Intrinsics.checkNotNullExpressionValue(line, "readLine(...)");
                try {
                    processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
                    try {
                        bufferedReader.close();
                        return line;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.sho2.sho7.rom", "gsyspro1", "java/lang/Exception", ProfileManager.VERSION);
                        return line;
                    }
                } catch (Throwable th) {
                    th = th;
                    str2 = line;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.sho2.sho7.rom", "gsyspro1", "java/lang/Throwable", ProfileManager.VERSION);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                return str2;
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.ug.leg.sho2.sho7.rom", "gsyspro1", "java/lang/Exception", ProfileManager.VERSION);
                                return str2;
                            }
                        }
                        return str2;
                    } catch (Throwable th2) {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                throw th2;
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.a.ug.leg.sho2.sho7.rom", "gsyspro1", "java/lang/Exception", ProfileManager.VERSION);
                                throw th2;
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
    }
}
