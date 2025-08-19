package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KYD, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KYD {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(File file, File destFile) throws Throwable {
        Intrinsics.checkNotNullParameter(destFile, "destFile");
        if (!destFile.getParentFile().exists()) {
            destFile.getParentFile().mkdirs();
        }
        if (!destFile.exists()) {
            destFile.createNewFile();
        }
        FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = null;
        FileChannel channel = new FileInputStream(file).getChannel();
        try {
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(new FileOutputStream(destFile));
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.transferFrom(channel, 0L, channel.size());
            channel.close();
            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
        } catch (Throwable th2) {
            th = th2;
            if (channel != null) {
                channel.close();
            }
            if (fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel != null) {
                fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
            }
            throw th;
        }
    }

    public static void LIZIZ(String str, String str2) {
        try {
            File file = new File(str);
            File file2 = new File(str2, file.getName());
            if (file.isDirectory()) {
                for (String str3 : file.list()) {
                    LIZIZ(new File(file, str3).getPath(), file2.getPath());
                }
                return;
            }
            LIZ(file, file2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.do.ba.DownloadUtils", "copyFileOrDirectory", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
