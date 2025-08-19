package Y;

import X.C1278880jH9;
import X.C459970Hu4;
import X.C459990Hu6;
import X.C465720I7z;
import android.os.Process;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.jar.JarFile;

/* loaded from: classes3.dex */
public class ACallableS216S0000000_10 implements Callable {
    public final int $t;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public ACallableS216S0000000_10(int i) {
        this.$t = i;
    }

    public static final Object call$0(ACallableS216S0000000_10 aCallableS216S0000000_10) {
        if (!PlayerSettingCenter.getRemoveRedundantParameters()) {
            Task.callInBackground(new ACallableS216S0000000_10(2)).continueWith(new Continuation<C459990Hu6, Void>() { // from class: X.0Hu5
                public final /* synthetic */ boolean a = true;

                @Override // bolts.Continuation
                public final Void then(Task<C459990Hu6> task) {
                    if (task.getResult() != null) {
                        if (this.a && C459970Hu4.LIZIZ != null && task.getResult().LIZIZ != C459970Hu4.LIZIZ.LIZIZ) {
                            C459970Hu4.LIZJ = Integer.valueOf((int) (((task.getResult().LIZ - C459970Hu4.LIZIZ.LIZ) * 100.0d) / (task.getResult().LIZIZ - C459970Hu4.LIZIZ.LIZIZ)));
                        }
                        C459970Hu4.LIZIZ = task.getResult();
                        return null;
                    }
                    return null;
                }
            }, Task.UI_THREAD_EXECUTOR);
            return null;
        }
        return null;
    }

    public static final Object call$3(ACallableS216S0000000_10 aCallableS216S0000000_10) {
        System.nanoTime();
        if (TextUtils.isEmpty(C465720I7z.LIZIZ)) {
            String[] strArr = {"vivo", "oppo", "huawei", "miui", "360", "letv", "lenovo", "meizu", "smartisan"};
            int i = 0;
            while (!C465720I7z.LIZ(strArr[i]) && (i = i + 1) < 9) {
            }
            if (TextUtils.isEmpty(C465720I7z.LIZIZ)) {
                C465720I7z.LIZIZ = "rom_unkown";
                C465720I7z.LIZIZ().storeString("system_opt_cur_rom", "rom_unkown");
                return null;
            }
            return null;
        }
        return null;
    }

    public static final Object call$1(ACallableS216S0000000_10 aCallableS216S0000000_10) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("libcore.net.url.JarURLConnectionImpl").getDeclaredField("jarCache");
            declaredField.setAccessible(true);
            HashMap<URL, JarFile> map = (HashMap) declaredField.get(null);
            C1278880jH9.LIZ = map;
            synchronized (map) {
                HashMap<URL, JarFile> map2 = C1278880jH9.LIZ;
                if (map2 != null) {
                    try {
                        Iterator<Map.Entry<URL, JarFile>> it = map2.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry<URL, JarFile> next = it.next();
                            URL key = next.getKey();
                            if (key.toString().endsWith(".apk") || key.toString().endsWith(".jar")) {
                                try {
                                    next.getValue().close();
                                    it.remove();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.tri1", "lam19jar1", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.tri1", "lam19jar1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            return null;
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ut.tri1", "lam19jar1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object call$2(ACallableS216S0000000_10 aCallableS216S0000000_10) {
        RandomAccessFile randomAccessFile;
        C459990Hu6 c459990Hu6 = new C459990Hu6();
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                String strValueOf = String.valueOf(Process.myPid());
                RandomAccessFile randomAccessFile3 = new RandomAccessFile("/proc/stat", "r");
                try {
                    String[] strArrSplit = randomAccessFile3.readLine().split(" ");
                    int length = strArrSplit.length;
                    double d = 0.0d;
                    for (int i = 2; i < length; i++) {
                        d += Double.parseDouble(strArrSplit[i]);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("/proc/");
                    sb.append(strValueOf);
                    sb.append("/stat");
                    randomAccessFile = new RandomAccessFile(StringBuilderCache.release(sb), "r");
                    try {
                        String[] strArrSplit2 = randomAccessFile.readLine().split(" ");
                        c459990Hu6.LIZ = Double.parseDouble(strArrSplit2[13]) + Double.parseDouble(strArrSplit2[14]) + Double.parseDouble(strArrSplit2[15]) + Double.parseDouble(strArrSplit2[16]);
                        c459990Hu6.LIZIZ = d;
                        C459970Hu4.LIZ(randomAccessFile3);
                    } catch (FileNotFoundException e) {
                        e = e;
                        randomAccessFile2 = randomAccessFile;
                        randomAccessFile = randomAccessFile2;
                        randomAccessFile2 = randomAccessFile3;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        C459970Hu4.LIZ(randomAccessFile2);
                        C459970Hu4.LIZ(randomAccessFile);
                        return c459990Hu6;
                    } catch (IOException e2) {
                        e = e2;
                        randomAccessFile2 = randomAccessFile;
                        randomAccessFile = randomAccessFile2;
                        randomAccessFile2 = randomAccessFile3;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        C459970Hu4.LIZ(randomAccessFile2);
                        C459970Hu4.LIZ(randomAccessFile);
                        return c459990Hu6;
                    } catch (Throwable unused) {
                        randomAccessFile2 = randomAccessFile;
                        randomAccessFile = randomAccessFile2;
                        randomAccessFile2 = randomAccessFile3;
                        C459970Hu4.LIZ(randomAccessFile2);
                        C459970Hu4.LIZ(randomAccessFile);
                        return c459990Hu6;
                    }
                } catch (FileNotFoundException e3) {
                    e = e3;
                } catch (IOException e4) {
                    e = e4;
                } catch (Throwable unused2) {
                }
            } catch (Throwable th) {
                C459970Hu4.LIZ(randomAccessFile2);
                C459970Hu4.LIZ(randomAccessFile);
                throw th;
            }
        } catch (FileNotFoundException e5) {
            e = e5;
            randomAccessFile = null;
        } catch (IOException e6) {
            e = e6;
            randomAccessFile = null;
        } catch (Throwable unused3) {
            randomAccessFile = null;
        }
        C459970Hu4.LIZ(randomAccessFile);
        return c459990Hu6;
    }
}
