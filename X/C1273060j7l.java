package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Comparator;

/* renamed from: X.0j7l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273060j7l {
    public static String LIZ = null;
    public static long LIZIZ = 259200000;
    public static ArrayList<String> LIZJ;
    public static final C02HF LIZLLL = new Comparator<String>() { // from class: X.02HF
        @Override // java.util.Comparator
        public final int compare(String str, String str2) {
            try {
                return (int) (Long.parseLong(str.split("_")[1]) - Long.parseLong(str2.split("_")[1]));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lib.rec.LocalRecordUtils$1", "com13", "java/lang/Exception", ProfileManager.VERSION);
                return 0;
            }
        }
    };

    public static String LIZLLL(int i) {
        if (i == 1) {
            return "memory_hprof.zip";
        }
        if (i != 2) {
            return null;
        }
        return "_video_log.txt";
    }

    public static boolean LIZ(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                LIZ(file2);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static File LIZIZ(int i) {
        File fileLIZJ;
        File[] fileArrListFiles;
        String strLIZLLL;
        try {
            fileLIZJ = LIZJ(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lib.rec.loc4", "finlocrec6fi", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (fileLIZJ == null || (fileArrListFiles = fileLIZJ.listFiles()) == null || fileLIZJ.length() == 0) {
            return null;
        }
        for (File file : fileArrListFiles) {
            try {
                strLIZLLL = LIZLLL(2);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.lib.rec.loc4", "finlocrec6fi", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (strLIZLLL != null && file.getName().contains(strLIZLLL)) {
                return file;
            }
        }
        return null;
    }

    public static File LIZJ(int i) {
        Context context;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        try {
            context = SAppContext.LIZ.context();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lib.rec.loc4", "finlocrec6par4fi", "java/lang/Exception", ProfileManager.VERSION);
            C1273100j7p.LIZ.log("LocalRecodeUtils", "findLocalRecodeFile error: e " + e);
        }
        if (context == null || (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null)) == null) {
            return null;
        }
        File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, "scalpel/feedback");
        File[] fileArrListFiles = file.listFiles();
        if (file.exists() && fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                if (name.isEmpty()) {
                    return null;
                }
                String[] strArrSplit = name.split("_");
                if (strArrSplit.length == 0) {
                    return null;
                }
                if (strArrSplit[0].equals(String.valueOf(i))) {
                    return file2;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0050: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:17104976), block:B:33:0x0050 */
    public static String LJ(File file) throws Throwable {
        String str;
        String str2;
        BufferedReader bufferedReader = null;
        string = null;
        String string = null;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                BufferedReader bufferedReader3 = new BufferedReader(new FileReader(file));
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader3.readLine();
                        if (line != null) {
                            sb.append(line);
                        } else {
                            string = sb.toString();
                            try {
                                bufferedReader3.close();
                                try {
                                    bufferedReader3.close();
                                    return string;
                                } catch (Exception e) {
                                    e = e;
                                    CatcherTrace.reportThrowable(e, "c.b.lib.rec.loc4", "realocfi", "java/lang/Exception", ProfileManager.VERSION);
                                    return string;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                str = string;
                                bufferedReader2 = bufferedReader3;
                                CatcherTrace.reportThrowable(e, "c.b.lib.rec.loc4", "realocfi", "java/lang/Exception", ProfileManager.VERSION);
                                if (bufferedReader2 != null) {
                                    bufferedReader2.close();
                                    return str;
                                }
                                return str;
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader = bufferedReader3;
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                throw th;
                            }
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e4) {
                e = e4;
                string = str2;
            }
        } catch (Exception e5) {
            e = e5;
            str = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
