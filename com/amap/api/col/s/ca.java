package com.amap.api.col.s;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* loaded from: classes21.dex */
public final class ca {
    public static final String a = bw.c("SYmFja3Vwcw");
    public static final String b = bw.c("SLmFkaXU");
    public static final String c = bw.c("JIw");

    public static String a(Context context) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || (context.getApplicationInfo().targetSdkVersion >= 30 && i >= 30)) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context.getApplicationContext(), "").getAbsolutePath();
        }
        Object systemService = context.getSystemService("storage");
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(bw.c("SYW5kcm9pZC5vcy5zdG9yYWdlLlN0b3JhZ2VWb2x1bWU"));
            Method method = systemService.getClass().getMethod(bw.c("FZ2V0Vm9sdW1lTGlzdA"), new Class[0]);
            Method method2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(bw.c("ZZ2V0UGF0aA"), new Class[0]);
            Method method3 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(bw.c("AaXNSZW1vdmFibGUK"), new Class[0]);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, systemService, new Object[0]);
            int length = Array.getLength(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            for (int i2 = 0; i2 < length; i2++) {
                Object obj = Array.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, i2);
                String str = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, obj, new Object[0]);
                if (!((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method3, obj, new Object[0])).booleanValue()) {
                    return str;
                }
            }
            return null;
        } catch (Throwable unused) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath();
        }
    }

    public static synchronized void a(Context context, String str, String str2) {
        RandomAccessFile randomAccessFile;
        FileChannel channel;
        if (context != null) {
            if (context.checkCallingOrSelfPermission(bw.c("EYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX0VYVEVSTkFMX1NUT1JBR0U=")) == 0 && context.checkCallingOrSelfPermission(bw.c("EYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfRVhURVJOQUxfU1RPUkFHRQ==")) == 0) {
                String strA = a(context);
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(c);
                sb.append(str2);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strA);
                sb2.append(File.separator);
                sb2.append(a);
                File file = new File(StringBuilderCache.release(sb2));
                File file2 = new File(file, b);
                FileLock fileLockTryLock = null;
                try {
                    if (!file.exists() || file.isDirectory()) {
                        file.mkdirs();
                    }
                    file2.createNewFile();
                    randomAccessFile = new RandomAccessFile(file2, "rws");
                    try {
                        channel = randomAccessFile.getChannel();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                }
                try {
                    fileLockTryLock = channel.tryLock();
                    if (fileLockTryLock != null) {
                        channel.write(ByteBuffer.wrap(strRelease.getBytes("UTF-8")));
                        try {
                            fileLockTryLock.release();
                        } catch (IOException unused3) {
                        }
                    }
                    try {
                        channel.close();
                    } catch (IOException unused4) {
                    }
                    try {
                        randomAccessFile.close();
                    } catch (Throwable unused5) {
                    }
                } catch (Throwable unused6) {
                    if (fileLockTryLock != null) {
                        try {
                            fileLockTryLock.release();
                        } catch (IOException unused7) {
                        }
                    }
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException unused8) {
                        }
                    }
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                }
            }
        }
    }
}
