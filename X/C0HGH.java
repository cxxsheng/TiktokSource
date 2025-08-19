package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import org.json.JSONObject;

/* renamed from: X.0HGH, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HGH {
    public static String LIZ(Context context) {
        String strLIZJ = LIZJ(context, "partner.json");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        if (!TextUtils.isEmpty(strLIZJ)) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(strLIZJ).optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                    return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.all.ut.LocalDebug", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
                C0HTH.LIZJ("BDAlliance", "getConfig error", th);
            }
        }
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static String LIZIZ(Context context) {
        String strLIZJ = LIZJ(context, "partner_v3.json");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        if (!TextUtils.isEmpty(strLIZJ)) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(strLIZJ).optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                    return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.all.ut.LocalDebug", "getConfigV3", "java/lang/Throwable", ProfileManager.VERSION);
                C0HTH.LIZJ("BDAlliance", "getConfig error", th);
            }
        }
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.BufferedReader] */
    public static String LIZJ(Context context, String str) {
        ?? r2;
        StringBuilder sb = StringBuilderCache.get();
        FileInputStream fileInputStream = null;
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null));
        sb.append(File.separator);
        sb.append(str);
        File file = new File(StringBuilderCache.release(sb));
        if (file.exists()) {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    ?? bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream2));
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb2.append(line);
                            sb2.append("\n");
                        }
                        String string = sb2.toString();
                        try {
                            fileInputStream2.close();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.all.ut.LocalDebug", "readFile2Str", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        try {
                            bufferedReader.close();
                            return string;
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.all.ut.LocalDebug", "readFile2Str", "java/lang/Throwable", ProfileManager.VERSION);
                            return string;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileInputStream = bufferedReader;
                        r2 = fileInputStream;
                        fileInputStream = fileInputStream2;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.all.ut.LocalDebug", "readFile2Str", "java/lang/Throwable", ProfileManager.VERSION);
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th4) {
                                    CatcherTrace.reportThrowable(th4, "c.b.all.ut.LocalDebug", "readFile2Str", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                            if (r2 != 0) {
                                try {
                                    r2.close();
                                    return "";
                                } catch (Throwable th5) {
                                    CatcherTrace.reportThrowable(th5, "c.b.all.ut.LocalDebug", "readFile2Str", "java/lang/Throwable", ProfileManager.VERSION);
                                    return "";
                                }
                            }
                            return "";
                        } catch (Throwable th6) {
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th7) {
                                    CatcherTrace.reportThrowable(th7, "c.b.all.ut.LocalDebug", "readFile2Str", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                            if (r2 != 0) {
                                try {
                                    r2.close();
                                    throw th6;
                                } catch (Throwable th8) {
                                    CatcherTrace.reportThrowable(th8, "c.b.all.ut.LocalDebug", "readFile2Str", "java/lang/Throwable", ProfileManager.VERSION);
                                    throw th6;
                                }
                            }
                            throw th6;
                        }
                    }
                } catch (Throwable th9) {
                    th = th9;
                }
            } catch (Throwable th10) {
                th = th10;
                r2 = 0;
            }
        } else {
            return "";
        }
    }
}
