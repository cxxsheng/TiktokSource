package X;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import androidx.collection.RenamedLongSparseArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.IntentCacheConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.0HrQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458330HrQ {
    public static volatile boolean LIZ;
    public static final C458360HrT LIZIZ = new C458370HrU<Boolean>() { // from class: X.0HrT
        @Override // X.C458370HrU
        public final Boolean LIZIZ() {
            return Boolean.valueOf(Keva.getRepo("ab_repo_cold_boot").getBoolean("key_rebuild_application_launch_main", false));
        }
    };
    public static final C458350HrS LIZJ = new C458370HrU<Boolean>() { // from class: X.0HrS
        @Override // X.C458370HrU
        public final Boolean LIZIZ() {
            if (C709802j7.LIZIZ()) {
                return Boolean.valueOf(Keva.getRepo("ab_repo_cold_boot").getBoolean("key_save_instance_opt", false));
            }
            return Boolean.FALSE;
        }
    };
    public static Class LIZLLL = null;
    public static final RenamedLongSparseArray<Intent> LJ = new RenamedLongSparseArray<>();
    public static final long LJFF;
    public static final AtomicLong LJI;
    public static final WeakHashMap<Activity, Intent> LJII;
    public static C458340HrR LJIIIIZZ;
    public static boolean LJIIIZ;
    public static Field LJIIJ;
    public static final HashMap<Integer, Bundle> LJIIJJI;
    public static Field LJIIL;
    public static final Bundle LJIILIIL;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0HrT] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0HrS] */
    static {
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) % 1000000000;
        LJFF = jCurrentTimeMillis;
        LJI = new AtomicLong(jCurrentTimeMillis);
        LJII = new WeakHashMap<>();
        LJIIIIZZ = null;
        LJIIIZ = false;
        LJIIJ = null;
        LJIIJJI = new HashMap<>();
        LJIIL = null;
        LJIILIIL = new Bundle();
    }

    public static void LIZIZ(Activity activity) {
        if (LIZJ.LIZ().booleanValue() && activity.isFinishing()) {
            LJIIJJI.remove(Integer.valueOf(LJII(activity)));
        }
    }

    public static void LIZJ(Activity activity) {
        if (LIZJ.LIZ().booleanValue()) {
            HashMap<Integer, Bundle> map = LJIIJJI;
            if (!map.isEmpty()) {
                map.remove(Integer.valueOf(LJII(activity)));
            }
        }
    }

    public static int LJII(Activity activity) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = LJIIL;
            if (declaredField == null) {
                declaredField = Activity.class.getDeclaredField("mIdent");
                declaredField.setAccessible(true);
                LJIIL = declaredField;
            }
            return declaredField.getInt(activity);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int10.IntentCacheManage", "getIdent", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    public static boolean LJIIIIZZ(Intent intent) throws NumberFormatException {
        if (LJIIIZ(intent)) {
            try {
                long j = Long.parseLong(intent.getAction().substring(1, 10));
                if (j > 0 && j != LJFF && LIZIZ.LIZ().booleanValue()) {
                    return true;
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int10.IntentCacheManage", "parseLaunchTime", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean LJIIIZ(Intent intent) {
        String action = intent.getAction();
        if (action == null || action.length() < 22 || action.charAt(0) != '`' || action.charAt(10) != '@' || action.charAt(20) != '#') {
            return false;
        }
        if (action.charAt(21) != ',' && action.charAt(21) != '.') {
            return false;
        }
        return true;
    }

    public static Intent LJ(Intent intent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        boolean z;
        boolean zContains;
        C458340HrR c458340HrR;
        if (!LIZ) {
            return null;
        }
        synchronized (C458330HrQ.class) {
            ComponentName component = intent.getComponent();
            z = false;
            if (component != null) {
                if (LJIIIIZZ == null) {
                    if (!C709802j7.LIZIZ()) {
                        c458340HrR = null;
                    } else {
                        c458340HrR = new C458340HrR();
                        List list = (List) IntentCacheConfig.LIZIZ.getValue();
                        if (list != null) {
                            c458340HrR.LIZ.addAll(list);
                        }
                    }
                    LJIIIIZZ = c458340HrR;
                }
                C458340HrR c458340HrR2 = LJIIIIZZ;
                if (c458340HrR2 != null) {
                    String className = component.getClassName();
                    if (className != null) {
                        zContains = c458340HrR2.LIZ.contains(className);
                    } else {
                        zContains = false;
                    }
                    if (zContains) {
                        z = true;
                    }
                }
            }
        }
        if (z && !LJIIIZ) {
            Bundle bundleLJI = LJI(intent, null);
            Intent intent2 = new Intent(intent);
            intent2.setSelector(null);
            if (bundleLJI != null) {
                LJI(intent, bundleLJI);
            }
            long andIncrement = LJI.getAndIncrement() % 1000000000;
            intent2.putExtra("intent_cache_id@", andIncrement);
            long j = LJFF;
            String action = intent2.getAction();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("`");
            sb.append(C587402Ar.LIZ(j));
            sb.append("@");
            sb.append(C587402Ar.LIZ(andIncrement));
            sb.append("#");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            if (action == null) {
                sb2.append(".");
            } else {
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb2.append(action);
            }
            intent2.setAction(StringBuilderCache.release(sb2));
            LJ.append(andIncrement, new Intent(intent));
            return intent2;
        }
        return intent;
    }

    public static boolean LJFF(Intent intent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        RenamedLongSparseArray<Intent> renamedLongSparseArray;
        Intent intent2;
        long j = -1;
        if (LJIIIZ(intent)) {
            try {
                j = Long.parseLong(intent.getAction().substring(11, 20));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int10.IntentCacheManage", "pak", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (j < 0 || (intent2 = (renamedLongSparseArray = LJ).get(j)) == null) {
            return false;
        }
        renamedLongSparseArray.remove(j);
        Bundle bundle = LJIILIIL;
        Bundle bundleLJI = LJI(intent, bundle);
        Bundle bundleLJI2 = LJI(intent2, bundle);
        if (bundleLJI2 != null) {
            bundleLJI2.setClassLoader(bundleLJI.getClassLoader());
            intent.putExtras(bundleLJI2);
        }
        intent.removeExtra("intent_cache_id@");
        String action = intent.getAction();
        if (action.charAt(21) == '.') {
            intent.setAction(null);
            return true;
        }
        if (action.length() == 22) {
            intent.setAction("");
            return true;
        }
        intent.setAction(action.substring(22));
        return true;
    }

    public static void LIZLLL(Activity activity, Bundle bundle) throws NoSuchFieldException, SecurityException {
        Intent intent;
        if (LIZ && (intent = LJII.get(activity)) != null) {
            bundle.putParcelable("@intent@key", intent);
        }
        if (LIZJ.LIZ().booleanValue()) {
            Bundle bundle2 = new Bundle(bundle);
            bundle.clear();
            int iLJII = LJII(activity);
            if (iLJII != -1) {
                bundle.putInt("@save_instance@key", iLJII);
            }
            LJIIJJI.put(Integer.valueOf(iLJII), bundle2);
        }
    }

    public static void LIZ(Activity activity, Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        int i;
        if (LIZJ.LIZ().booleanValue() && bundle != null && (i = bundle.getInt("@save_instance@key", -1)) != -1) {
            Bundle bundleRemove = LJIIJJI.remove(Integer.valueOf(i));
            bundle.remove("@save_instance@key");
            if (bundleRemove != null) {
                bundle.putAll(bundleRemove);
            }
        }
        Intent intent = activity.getIntent();
        if (!LIZ) {
            return;
        }
        if (bundle != null) {
            Intent intent2 = (Intent) bundle.getParcelable("@intent@key");
            if (intent2 != null) {
                LJII.put(activity, new Intent(intent2));
                Bundle bundle2 = LJIILIIL;
                Bundle bundleLJI = LJI(intent, bundle2);
                Bundle bundleLJI2 = LJI(intent2, bundle2);
                if (bundleLJI2 != null) {
                    bundleLJI2.setClassLoader(bundleLJI.getClassLoader());
                    intent.putExtras(bundleLJI2);
                }
                intent.removeExtra("intent_cache_id@");
                bundle.remove("@intent@key");
                return;
            }
            return;
        }
        if (LJFF(intent)) {
            LJII.put(activity, new Intent(intent));
        }
    }

    public static Bundle LJI(Intent intent, Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Bundle bundle2;
        if (LJIIJ == null && !LJIIIZ) {
            try {
                Field declaredField = Intent.class.getDeclaredField("mExtras");
                declaredField.setAccessible(true);
                LJIIJ = declaredField;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int10.IntentCacheManage", "trin", "java/lang/Exception", ProfileManager.VERSION);
                LJIIIZ = true;
            }
        }
        try {
            bundle2 = (Bundle) LJIIJ.get(intent);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.int10.IntentCacheManage", "getAndSetBundle", "java/lang/Exception", ProfileManager.VERSION);
            LJIIIZ = true;
            bundle2 = null;
        }
        if (LJIIIZ) {
            return null;
        }
        if (LJIILIIL != bundle) {
            try {
                LJIIJ.set(intent, bundle);
                return bundle2;
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.int10.IntentCacheManage", "getAndSetBundle", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e3);
            }
        }
        return bundle2;
    }
}
