package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.io.File;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* renamed from: X.0jft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294220jft {
    public static C1294300jg1 LIZ;

    public static void LIZIZ() {
        try {
            if (LIZ == null) {
                synchronized (C1294300jg1.class) {
                    if (LIZ == null) {
                        String path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C840820Wrt.LIZJ()).getPath();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(path);
                        sb.append(File.separator);
                        sb.append("runnableCache");
                        File file = new File(StringBuilderCache.release(sb));
                        if (file.exists()) {
                            FileUtils.LJIIIZ(file.getAbsolutePath());
                        }
                        LIZ = C1294300jg1.LJIIL(file, (int) C840820Wrt.LIZ().getVersionCode(), 52428800L);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ut.ter1", "inlruca", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static Runnable LIZ(String str) throws Throwable {
        ObjectInputStream objectInputStream;
        C1294300jg1 c1294300jg1 = LIZ;
        ObjectInputStream objectInputStream2 = null;
        if (c1294300jg1 == null) {
            return null;
        }
        try {
            objectInputStream = new ObjectInputStream(c1294300jg1.LJI(str).a[0]);
            try {
                try {
                    Runnable runnable = (Runnable) objectInputStream.readObject();
                    IOUtils.close(objectInputStream);
                    return runnable;
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ut.ter1", "gfdis3ca", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    IOUtils.close(objectInputStream);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                objectInputStream2 = objectInputStream;
                IOUtils.close(objectInputStream2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            objectInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            IOUtils.close(objectInputStream2);
            throw th;
        }
    }

    public static void LIZJ(Runnable runnable, String str) throws Throwable {
        ObjectOutputStream objectOutputStream;
        C1294280jfz c1294280jfzLJFF;
        C1294300jg1 c1294300jg1 = LIZ;
        if (c1294300jg1 == null) {
            return;
        }
        ObjectOutputStream objectOutputStream2 = null;
        try {
            try {
                c1294280jfzLJFF = c1294300jg1.LJFF(str);
                objectOutputStream = new ObjectOutputStream(c1294280jfzLJFF.LIZJ());
            } catch (Throwable th) {
                th = th;
                objectOutputStream = objectOutputStream2;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            objectOutputStream.writeObject(runnable);
            c1294280jfzLJFF.LIZIZ();
            IOUtils.close(objectOutputStream);
        } catch (Exception e2) {
            e = e2;
            objectOutputStream2 = objectOutputStream;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ut.ter1", "putdis3ca", "java/lang/Exception", ProfileManager.VERSION);
            IOUtils.close(objectOutputStream2);
        } catch (Throwable th2) {
            th = th2;
            IOUtils.close(objectOutputStream);
            throw th;
        }
    }
}
