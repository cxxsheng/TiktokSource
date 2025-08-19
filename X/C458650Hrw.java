package X;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.log.MiraLogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* renamed from: X.0Hrw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458650Hrw {
    public static String LIZIZ() {
        try {
            return (String) C02TI.LJFF(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.VMRuntime"), "getCurrentInstructionSet", new Object[0]);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static String LIZJ(String str) {
        String str2;
        String strSubstring = str.substring(str.lastIndexOf("."));
        if (Build.VERSION.SDK_INT < 26) {
            str2 = ".dex";
        } else {
            str2 = ".odex";
        }
        if (".dex".equals(strSubstring)) {
            return strSubstring;
        }
        if (!".zip".equals(strSubstring) && !".apk".equals(strSubstring)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return str2;
    }

    public static String LIZLLL(String str) {
        String str2;
        String strSubstring = str.substring(str.lastIndexOf("/") + 1);
        String strSubstring2 = strSubstring.substring(strSubstring.lastIndexOf("."));
        if (Build.VERSION.SDK_INT < 26) {
            str2 = ".dex";
        } else {
            str2 = ".odex";
        }
        if (!".dex".equals(strSubstring2)) {
            if (!".zip".equals(strSubstring2) && !".apk".equals(strSubstring2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strSubstring);
                sb.append(str2);
                return StringBuilderCache.release(sb);
            }
            return strSubstring.replace(strSubstring2, str2);
        }
        return strSubstring;
    }

    public static void LIZ(int i, String str, String str2) throws IOException {
        String str3;
        String parent = new File(str2).getParent();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(parent);
        sb.append(File.separator);
        sb.append("compFully");
        sb.append(LIZJ(str));
        String strRelease = StringBuilderCache.release(sb);
        ArrayList arrayList = new ArrayList();
        arrayList.add("dex2oat");
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            arrayList.add("--runtime-arg");
            arrayList.add("-classpath");
            arrayList.add("--runtime-arg");
            arrayList.add("&");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("--instruction-set=");
        sb2.append(LIZIZ());
        arrayList.add(StringBuilderCache.release(sb2));
        if (i == 1) {
            if (i2 > 25) {
                arrayList.add("--compiler-filter=quicken");
            } else {
                arrayList.add("--compiler-filter=interpret-only");
            }
        } else if (i == 3) {
            arrayList.add("--compiler-filter=speed");
            if (i2 >= 24 && i2 < 28) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("--app-image-file=");
                sb3.append(strRelease.substring(0, strRelease.lastIndexOf(".")));
                sb3.append(".art");
                arrayList.add(StringBuilderCache.release(sb3));
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("--dex-file=");
        sb4.append(str);
        arrayList.add(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("--oat-file=");
        sb5.append(strRelease);
        arrayList.add(StringBuilderCache.release(sb5));
        String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
        if (strArr.length > 0) {
            try {
                Process processExec = Runtime.getRuntime().exec(strArr);
                final InputStream errorStream = processExec.getErrorStream();
                final InputStream inputStream = processExec.getInputStream();
                Executor executor = C457380Hpt.LIZ;
                executor.execute(new Runnable() { // from class: X.0HPd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream));
                        while (true) {
                            try {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("exec cmd info : ");
                                    sb6.append(line);
                                    MiraLogger.LIZ(null, StringBuilderCache.release(sb6));
                                } catch (IOException e) {
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append("execCmd consumeInputStream failed : ");
                                    sb7.append(e);
                                    MiraLogger.LIZIZ(null, StringBuilderCache.release(sb7), null);
                                }
                            } finally {
                                C444690HPc.LIZ(bufferedReader);
                            }
                        }
                    }
                });
                executor.execute(new Runnable() { // from class: X.0HPd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                        while (true) {
                            try {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("exec cmd info : ");
                                    sb6.append(line);
                                    MiraLogger.LIZ(null, StringBuilderCache.release(sb6));
                                } catch (IOException e) {
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append("execCmd consumeInputStream failed : ");
                                    sb7.append(e);
                                    MiraLogger.LIZIZ(null, StringBuilderCache.release(sb7), null);
                                }
                            } finally {
                                C444690HPc.LIZ(bufferedReader);
                            }
                        }
                    }
                });
                if (processExec.waitFor() != 0) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("exec dex2oat failed : ");
                    sb6.append(strArr.toString());
                    MiraLogger.LIZIZ(null, StringBuilderCache.release(sb6), null);
                }
            } catch (IOException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (InterruptedException e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        File file = new File(strRelease);
        if (file.exists()) {
            C21714919rs.LIZJ(file, str2);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            str3 = ".odex";
        } else {
            str3 = ".dex";
        }
        File file2 = new File(strRelease.replace(str3, ".art"));
        if (file2.exists()) {
            C21714919rs.LIZJ(file2, str2.replace(str3, ".art"));
        }
        File file3 = new File(strRelease.replace(str3, ".vdex"));
        if (file3.exists()) {
            C21714919rs.LIZJ(file3, str2.replace(str3, ".vdex"));
        }
    }
}
