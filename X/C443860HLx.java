package X;

import android.content.Context;
import android.os.Build;
import android.os.storage.StorageManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0HLx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443860HLx {
    public static final String LIZ = new String(C443870HLy.LIZ);
    public static final String LIZIZ = new String(C443870HLy.LIZIZ);
    public static final String LIZJ = new String(C443870HLy.LIZJ);
    public static final String LIZLLL = new String(C443870HLy.LIZLLL);
    public static final String LJ = new String(C443870HLy.LJ);
    public static final String LJFF = new String(C443870HLy.LJFF);
    public static final HashSet<String> LJI = new HashSet<>();
    public static final HashSet<String> LJII = new HashSet<>();
    public static final HashSet<String> LJIIIIZZ = new HashSet<>();
    public static String LJIIIZ = null;
    public static int LJIIJ = 0;
    public static String LJIIJJI = null;
    public static String LJIIL = null;
    public static String LJIILIIL = null;
    public static boolean LJIILJJIL = false;
    public static final C443850HLw<Integer> LJIILL = new C443850HLw<>(new Class[0]);

    public static String LJI() {
        String str = LJIIJJI;
        if (str != null) {
            return str;
        }
        String str2 = LIZ;
        HashSet<String> hashSet = LJII;
        if (!hashSet.isEmpty() && !hashSet.contains(str2)) {
            Iterator<String> it = hashSet.iterator();
            String next = null;
            while (it.hasNext()) {
                next = it.next();
                if (next.startsWith(str2)) {
                    LJIIJJI = next;
                    return next;
                }
            }
            LJIIJJI = next;
            return next;
        }
        LJIIJJI = str2;
        return str2;
    }

    public static void LJII() {
        if (!LJIILJJIL && LJIIJ == 0) {
            C443850HLw<Integer> c443850HLw = LJIILL;
            Object[] objArr = new Object[0];
            c443850HLw.getClass();
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
            try {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(c443850HLw.LIZ, null, objArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.storagehandlerapi.ut.RefUtils$MethodRef", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            Integer num = (Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            if (num != null) {
                LJIIJ = num.intValue();
            }
        }
    }

    public static String LIZLLL(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return new File(str).getCanonicalPath();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.storagehandlerapi.ut.iou1", "getCanonicalPath", "java/io/IOException", ProfileManager.VERSION);
            return str;
        }
    }

    public static String LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        String str2 = LIZLLL;
        sb.append(str2);
        sb.append("/");
        if (str.startsWith(StringBuilderCache.release(sb))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(LJ);
            sb2.append("/");
            sb2.append(LJIIJ);
            sb2.append(str.substring(str2.length()));
            return StringBuilderCache.release(sb2);
        }
        return str;
    }

    public static void LJIIIIZZ(Context context) {
        synchronized (C443860HLx.class) {
            if (LJIILJJIL) {
                return;
            }
            LJII();
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.storagehandlerapi.ut.iou1", "inca", "java/lang/Exception", ProfileManager.VERSION);
            }
            LIZ(context);
            LIZJ(context);
            LIZIZ(context);
            LJIIIZ(context);
            LJIIIZ = context.getPackageName();
            LJIILJJIL = true;
        }
    }

    public static void LIZ(Context context) {
        if (!LJIILJJIL) {
            HashSet<String> hashSet = LJI;
            synchronized (hashSet) {
                if (hashSet.isEmpty() && context != null) {
                    String str = context.getApplicationInfo().dataDir;
                    String strLIZLLL = LIZLLL(str);
                    hashSet.add(str);
                    hashSet.add(strLIZLLL);
                    if (strLIZLLL != null) {
                        String str2 = LIZLLL;
                        if (!strLIZLLL.startsWith(str2)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str2);
                            sb.append("/");
                            sb.append(context.getPackageName());
                            String strRelease = StringBuilderCache.release(sb);
                            String strLJ = LJ(strLIZLLL);
                            hashSet.add(strRelease);
                            hashSet.add(strLJ);
                        }
                    }
                }
            }
        }
    }

    public static HashSet<String> LIZIZ(Context context) {
        if (!LJIILJJIL) {
            synchronized (LJIIIIZZ) {
                Iterator<String> it = LJII.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    HashSet<String> hashSet = LJIIIIZZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(next);
                    sb.append(LIZIZ);
                    sb.append("/");
                    sb.append(context.getPackageName());
                    hashSet.add(StringBuilderCache.release(sb));
                }
            }
        }
        return LJIIIIZZ;
    }

    public static List<String> LJFF(Context context) throws NoSuchMethodException, SecurityException {
        HashSet hashSet = new HashSet();
        try {
            StorageManager storageManager = (StorageManager) context.getSystemService("storage");
            Method declaredMethod = StorageManager.class.getDeclaredMethod(LJFF, new Class[0]);
            declaredMethod.setAccessible(true);
            String[] strArr = (String[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, storageManager, new Object[0]);
            if (strArr != null && strArr.length > 0) {
                for (String str : strArr) {
                    hashSet.add(str);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.storagehandlerapi.ut.iou1", "getExternalStorageList", "java/lang/Exception", ProfileManager.VERSION);
        }
        return new ArrayList(hashSet);
    }

    public static void LJIIIZ(Context context) {
        LJIIL = context.getApplicationInfo().dataDir;
        try {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null) {
                String parent = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getParent();
                LJIILIIL = parent;
                if (parent != null) {
                    Iterator<String> it = LIZJ(context).iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        if (LJIILIIL.startsWith(next)) {
                            LJIIJJI = next;
                            return;
                        }
                    }
                    LJIILIIL = null;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.storagehandlerapi.ut.iou1", "initPrefRoot", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static HashSet<String> LIZJ(Context context) {
        if (!LJIILJJIL) {
            HashSet<String> hashSet = LJII;
            synchronized (hashSet) {
                if (hashSet.isEmpty() && context != null) {
                    try {
                        String str = LIZ;
                        if (new File(str).exists()) {
                            hashSet.add(str);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.storagehandlerapi.ut.iou1", "getAllExternalStorageDir", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    try {
                        String str2 = LIZJ + "/" + LJIIJ;
                        if (new File(str2).exists()) {
                            LJII.add(str2);
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.storagehandlerapi.ut.iou1", "getAllExternalStorageDir", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    try {
                        LJII.addAll(LJFF(context));
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.storagehandlerapi.ut.iou1", "getAllExternalStorageDir", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (Build.VERSION.SDK_INT > 28) {
                        HashSet<String> hashSet2 = LJII;
                        hashSet2.add(LIZ);
                        hashSet2.add(LIZJ + "/" + LJIIJ);
                    }
                    HashSet hashSet3 = new HashSet();
                    Iterator<String> it = LJII.iterator();
                    while (it.hasNext()) {
                        String strLIZLLL = LIZLLL(it.next());
                        if (strLIZLLL != null) {
                            hashSet3.add(strLIZLLL);
                        }
                    }
                    LJII.addAll(hashSet3);
                }
            }
        }
        return LJII;
    }
}
