package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.spi.AbstractInterruptibleChannel;

/* renamed from: X.0iyg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267430iyg {
    public static boolean LIZ(String str) {
        try {
            return new File(str).exists();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.rec1.ut.FileUtils", "fiexi2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZIZ(File file, File file2, String str) throws Throwable {
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel;
        if (file2 == null) {
            return false;
        }
        AbstractInterruptibleChannel abstractInterruptibleChannel = null;
        try {
            try {
                try {
                    if (!file.exists()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("moveFile failed, ");
                        sb.append(file.getAbsolutePath());
                        sb.append(" not exists.");
                        BdpLogger.e("FileUtils", StringBuilderCache.release(sb));
                        return false;
                    }
                    if (!file2.exists() && !file2.mkdirs()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("failed to create dir: ");
                        sb2.append(file2.getAbsolutePath());
                        BdpLogger.e("FileUtils", StringBuilderCache.release(sb2));
                        return false;
                    }
                    fileOutputStream = new FileOutputStream(new File(file2, str));
                    try {
                        fileInputStream = new FileInputStream(file);
                    } catch (Exception e) {
                        e = e;
                        fileInputStream = null;
                        fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = null;
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = null;
                    }
                    try {
                        fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(fileOutputStream);
                        try {
                            FileChannel channel = fileInputStream.getChannel();
                            long jTransferTo = channel.transferTo(0L, channel.size(), fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel);
                            channel.close();
                            fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
                            if (jTransferTo <= 0) {
                                BdpLogger.e("FileUtils", "transfer error");
                                try {
                                    fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
                                    channel.close();
                                    fileOutputStream.close();
                                    fileInputStream.close();
                                    return false;
                                } catch (IOException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.mi.me.min1.ubasicbase.sta.sta2.rec1.ut.FileUtils", "moveFile", "java/io/IOException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("error: ");
                                    sb3.append(e2.getMessage());
                                    BdpLogger.e("FileUtils", StringBuilderCache.release(sb3));
                                    return false;
                                }
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                            try {
                                fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
                                channel.close();
                                fileOutputStream.close();
                                fileInputStream.close();
                                return true;
                            } catch (IOException e3) {
                                CatcherTrace.reportThrowable(e3, "c.mi.me.min1.ubasicbase.sta.sta2.rec1.ut.FileUtils", "moveFile", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("error: ");
                                sb4.append(e3.getMessage());
                                BdpLogger.e("FileUtils", StringBuilderCache.release(sb4));
                                return true;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.rec1.ut.FileUtils", "moveFile", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("moveFile failed, exception: ");
                            sb5.append(e.getMessage());
                            BdpLogger.e("FileUtils", StringBuilderCache.release(sb5));
                            if (fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel != null) {
                                try {
                                    fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
                                } catch (IOException e5) {
                                    CatcherTrace.reportThrowable(e5, "c.mi.me.min1.ubasicbase.sta.sta2.rec1.ut.FileUtils", "moveFile", "java/io/IOException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("error: ");
                                    sb6.append(e5.getMessage());
                                    BdpLogger.e("FileUtils", StringBuilderCache.release(sb6));
                                    return false;
                                }
                            }
                            if (0 != 0) {
                                abstractInterruptibleChannel.close();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            if (fileInputStream != null) {
                                fileInputStream.close();
                                return false;
                            }
                            return false;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                            throw th;
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (str != 0) {
                        str.close();
                    }
                    if (0 != 0) {
                        abstractInterruptibleChannel.close();
                    }
                }
            } catch (Exception e7) {
                e = e7;
                fileInputStream = null;
                fileOutputStream = null;
                fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = null;
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
                fileOutputStream = null;
            }
        } catch (IOException e8) {
            CatcherTrace.reportThrowable(e8, "c.mi.me.min1.ubasicbase.sta.sta2.rec1.ut.FileUtils", "moveFile", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("error: ");
            sb7.append(e8.getMessage());
            BdpLogger.e("FileUtils", StringBuilderCache.release(sb7));
            throw th;
        }
    }
}
