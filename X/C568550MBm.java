package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;

/* renamed from: X.0MBm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568550MBm {
    public static final List<String> LIZ = new ArrayList();
    public static final StringBuilder LIZIZ;
    public static final Formatter LIZJ;

    static {
        int i = 1;
        while (true) {
            List<String> list = LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Filter_0");
            sb.append(i);
            list.add(StringBuilderCache.release(sb));
            while (true) {
                i++;
                if (i <= 19) {
                    if (i >= 10) {
                        List<String> list2 = LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Filter_");
                        sb2.append(i);
                        list2.add(StringBuilderCache.release(sb2));
                    }
                } else {
                    new ArrayList();
                    StringBuilder sb3 = new StringBuilder();
                    LIZIZ = sb3;
                    LIZJ = new Formatter(sb3, Locale.getDefault());
                    return;
                }
            }
        }
    }

    public static String LIZIZ(int i) {
        int iFloor = (int) Math.floor(i / 1000.0d);
        int i2 = iFloor % 60;
        int i3 = (iFloor / 60) % 60;
        int i4 = iFloor / 3600;
        LIZIZ.setLength(0);
        if (i4 > 0) {
            return LIZJ.format("%1$d小时%2$d分%3$d秒", Integer.valueOf(i4), Integer.valueOf(i3), Integer.valueOf(i2)).toString();
        }
        return LIZJ.format("%1$d分%2$d秒", Integer.valueOf(i3), Integer.valueOf(i2)).toString();
    }

    public static String LIZJ(int i) {
        int iFloor = (int) Math.floor(i / 1000.0d);
        int i2 = iFloor % 60;
        int i3 = (iFloor / 60) % 60;
        int i4 = iFloor / 3600;
        LIZIZ.setLength(0);
        if (i4 > 0) {
            return LIZJ.format("%d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3), Integer.valueOf(i2)).toString();
        }
        return LIZJ.format("%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i2)).toString();
    }

    public static boolean LIZ(InputStream inputStream, String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                File file = new File(str);
                if (!file.exists() && !file.mkdirs()) {
                    try {
                        inputStream.close();
                        return false;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.a.ed.co.ut.FileUtil", "saveInputStream", "java/lang/Exception", ProfileManager.VERSION);
                        return false;
                    }
                }
                fileOutputStream = new FileOutputStream(new File(file, str2));
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i != -1) {
                            fileOutputStream.write(bArr, 0, i);
                        } else {
                            try {
                                fileOutputStream.close();
                                inputStream.close();
                                return true;
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.u.a.ed.co.ut.FileUtil", "saveInputStream", "java/lang/Exception", ProfileManager.VERSION);
                                return true;
                            }
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    fileOutputStream2 = fileOutputStream;
                    CatcherTrace.reportThrowable(e, "c.s.u.a.ed.co.ut.FileUtil", "saveInputStream", "java/lang/Exception", ProfileManager.VERSION);
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.s.u.a.ed.co.ut.FileUtil", "saveInputStream", "java/lang/Exception", ProfileManager.VERSION);
                            return false;
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Throwable th) {
                    th = th;
                    try {
                        fileOutputStream.close();
                        inputStream.close();
                        throw th;
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.u.a.ed.co.ut.FileUtil", "saveInputStream", "java/lang/Exception", ProfileManager.VERSION);
                        throw th;
                    }
                }
            } catch (Exception e6) {
                e = e6;
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = fileOutputStream2;
            if (fileOutputStream != null) {
            }
            inputStream.close();
            throw th;
        }
    }
}
