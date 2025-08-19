package X;

import O.O;
import android.app.Notification;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.File;

/* renamed from: X.0Hd0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449390Hd0 {
    public static Uri LIZJ(int i, Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android.resource://");
        sb.append(context.getPackageName());
        sb.append("/");
        sb.append(i);
        return Uri.parse(StringBuilderCache.release(sb));
    }

    public static String LIZLLL(Context context, String str) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, Environment.DIRECTORY_RINGTONES);
        if (!fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.exists() && !fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.mkdir()) {
            return "";
        }
        String absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath);
        sb.append("/");
        sb.append(str);
        sb.append(".mp3");
        return StringBuilderCache.release(sb);
    }

    public static Uri LJ(Context context, String str) {
        if (!ToolUtils.LJJIIZI("huawei") && !ToolUtils.LJJIIZI("honor") && !ToolUtils.LJJIIZI("oppo") && !ToolUtils.LJJIIZI("vivo")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(context.getPackageName());
            sb.append(".push.file_provider");
            return FileProvider.getUriForFile(context, StringBuilderCache.release(sb), new File(str));
        }
        return Uri.fromFile(new File(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0033 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZIZ(java.lang.String r6, java.lang.String r7, int[] r8) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            java.lang.String r5 = "c.b.pus.ut.CustomSoundUtils"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Throwable"
            r2 = -1
            if (r0 != 0) goto L2d
            java.lang.String r0 = "custom_sound"
            boolean r0 = r6.startsWith(r0)
            if (r0 == 0) goto L1f
            int r0 = r6.length()
            int r0 = r0 + (-1)
            java.lang.String r6 = r6.substring(r0)
        L1f:
            int r1 = java.lang.Integer.parseInt(r6)     // Catch: java.lang.Throwable -> L26
            if (r1 != r2) goto L37
            goto L2d
        L26:
            r1 = move-exception
            java.lang.String r0 = "parseSoundIndexFromChannelId"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        L2d:
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L48
            int r1 = java.lang.Integer.parseInt(r7)     // Catch: java.lang.Throwable -> L41
        L37:
            if (r1 < 0) goto L48
            if (r8 == 0) goto L48
            int r0 = r8.length
            if (r0 <= r1) goto L48
            r2 = r8[r1]
            return r2
        L41:
            r1 = move-exception
            java.lang.String r0 = "parseSoundIndexFromSound"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        L48:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C449390Hd0.LIZIZ(java.lang.String, java.lang.String, int[]):int");
    }

    public static boolean LIZ(Context context, C448470HbW c448470HbW, String str, String str2, C449420Hd3 c449420Hd3) {
        if (c448470HbW != null && !TextUtils.isEmpty(str) && ((str.contains("http://") || str.contains("https://")) && str.endsWith("mp3"))) {
            try {
                String strLIZLLL = LIZLLL(context, str2);
                if (TextUtils.isEmpty(strLIZLLL)) {
                    return false;
                }
                if (new File(strLIZLLL).exists()) {
                    c449420Hd3.LIZ.setSound(LJ(c449420Hd3.LIZIZ, strLIZLLL), Notification.AUDIO_ATTRIBUTES_DEFAULT);
                    C449380Hcz.LJ(c449420Hd3.LIZJ, c449420Hd3.LIZ);
                    return true;
                }
                if (c448470HbW.LIZIZ == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "AsyncSoundDownloaderWrapper_downloadSound_mHandler");
                    c448470HbW.LIZIZ = transmitHandler;
                }
                ThreadPlus.submitRunnable(new RunnableC448480HbX(c448470HbW, str, strLIZLLL, c449420Hd3));
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.ut.CustomSoundUtils", "downLoadCustomSound", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJI("CustomSoundUtils", O.C("Failed to create custom sound channel, create default channel！", th.getMessage()));
            }
        }
        return false;
    }
}
