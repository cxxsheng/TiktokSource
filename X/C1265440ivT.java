package X;

import Y.ACallableS221S0000000_27;
import Y.AComparatorS80S0000000_27;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.util.DateUtils;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ivT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265440ivT {
    public static boolean LJIIIIZZ = true;
    public static int LJIIIZ = 1;
    public static long LJIIJ = -1;
    public static boolean LJIIJJI;
    public static boolean LJIIL;
    public static boolean LJIILIIL;
    public static final String[] LJIILJJIL = {"last_create_activity", "last_start_activity", "last_resume_activity", "last_pause_activity", "last_stop_activity", "last_destroy_activity"};
    public static final String[] LJIILL = {"onCreate", "onStart", "onResume", "onPause", "onStop", "onDestroy"};
    public static volatile C1265440ivT LJIILLIIL;
    public String LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public final Map<Integer, C1266400ix1> LIZLLL = new HashMap();
    public final List<C1266400ix1> LJ = new ArrayList();
    public final C1266570ixI[] LJFF = new C1266570ixI[6];
    public final LinkedList<C1265550ive> LJI = new LinkedList<>();
    public final ArrayList<WeakReference<Activity>> LJII = new ArrayList<>();

    public static C1265440ivT LIZJ() {
        if (LJIILLIIL == null) {
            synchronized (C1265440ivT.class) {
                if (LJIILLIIL == null) {
                    LJIILLIIL = new C1265440ivT();
                }
            }
        }
        return LJIILLIIL;
    }

    public static void LJ() {
        Context contextLJ = C1264990iuk.LJ();
        if (contextLJ == null) {
            return;
        }
        contextLJ.getPackageName();
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.tra8.ActivityLifecycle", "isForegroundByAms", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static JSONArray LIZIZ() {
        JSONArray jSONArray = new JSONArray();
        Iterator it = new ArrayList(LIZJ().LJI).iterator();
        while (it.hasNext()) {
            C1265550ive c1265550ive = (C1265550ive) it.next();
            long j = c1265550ive.LIZIZ;
            C1266400ix1 c1266400ix1 = c1265550ive.LIZ;
            jSONArray.put(C1265550ive.LIZ(c1266400ix1.LIZIZ, c1265550ive.LIZJ, j, c1266400ix1.LIZ));
        }
        return jSONArray;
    }

    public final boolean LJFF() {
        ArrayList arrayList = new ArrayList(((HashMap) this.LIZLLL).entrySet());
        for (int i = 0; i < arrayList.size(); i++) {
            if (((C1266400ix1) ((Map.Entry) arrayList.get(i)).getValue()).LIZJ < 3) {
                return true;
            }
        }
        return false;
    }

    public C1265440ivT() {
        Application applicationLIZJ = C1264990iuk.LIZJ();
        if (Build.VERSION.SDK_INT >= 24 && applicationLIZJ != null) {
            applicationLIZJ.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0ivW
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    this.a.LJIIIZ(1, activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    this.a.LJIIIZ(4, activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    this.a.LJIIIZ(5, activity);
                    try {
                        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(activity.getClass().getMethod("getSupportFragmentManager", new Class[0]), activity, new Object[0]);
                        if (C1265450ivU.LIZJ(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke)) {
                            ((FragmentManager) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).unregisterFragmentLifecycleCallbacks(C1266380iwz.LIZ());
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.cr.tra8.fra.FragmentLifeManager", "unr1", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    C1265440ivT c1265440ivT = this.a;
                    c1265440ivT.getClass();
                    c1265440ivT.LIZ = activity.getClass().getName();
                    C1265440ivT c1265440ivT2 = this.a;
                    int i = c1265440ivT2.LIZJ - 1;
                    c1265440ivT2.LIZJ = i;
                    if (i == 0) {
                        c1265440ivT2.LIZIZ = false;
                        C1265440ivT.LJIIJJI = false;
                    } else if (i < 0) {
                        c1265440ivT2.LIZJ = 0;
                        c1265440ivT2.LIZIZ = false;
                        C1265440ivT.LJIIJJI = false;
                    }
                    c1265440ivT2.LJIIIZ(3, activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    this.a.LJIIIZ(2, activity);
                    this.a.getClass();
                    String name = activity.getClass().getName();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C1265440ivT c1265440ivT = this.a;
                    c1265440ivT.LIZJ++;
                    if (!c1265440ivT.LIZIZ) {
                        c1265440ivT.LIZIZ = true;
                        if (C1265440ivT.LJIIIIZZ) {
                            C1265440ivT.LJIIIIZZ = false;
                            C1265440ivT.LJIIIZ = 1;
                            C1265440ivT.LJIIJ = jCurrentTimeMillis;
                        }
                        if (name.equals(c1265440ivT.LIZ)) {
                            if (C1265440ivT.LJIIJJI && !C1265440ivT.LJIIL) {
                                C1265440ivT.LJIIIZ = 4;
                                C1265440ivT.LJIIJ = jCurrentTimeMillis;
                            } else {
                                if (C1265440ivT.LJIIJJI) {
                                    return;
                                }
                                C1265440ivT.LJIIIZ = 3;
                                C1265440ivT.LJIIJ = jCurrentTimeMillis;
                            }
                        }
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    boolean z;
                    if (bundle != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C1265440ivT.LJIIL = z;
                    this.a.LJIIIZ(0, activity);
                    C1265440ivT.LJIIJJI = true;
                    this.a.LJII.add(new WeakReference<>(activity));
                    try {
                        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(activity.getClass().getMethod("getSupportFragmentManager", new Class[0]), activity, new Object[0]);
                        if (C1265450ivU.LIZJ(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke)) {
                            C1265450ivU.LIZ = true;
                            ((FragmentManager) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).registerFragmentLifecycleCallbacks(C1266380iwz.LIZ(), false);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.cr.tra8.fra.FragmentLifeManager", "reg", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        }
        try {
            C1266750ixa.LIZ = new ACallableS221S0000000_27(0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.Flavor", "setActivityImpl", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static boolean LIZLLL() {
        if (!((HashMap) LIZJ().LIZLLL).isEmpty()) {
            if (LIZJ().LJFF()) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1265440ivT c1265440ivTLIZJ = LIZJ();
            c1265440ivTLIZJ.getClass();
            ArrayList arrayList = new ArrayList(((HashMap) c1265440ivTLIZJ.LIZLLL).entrySet());
            long j = 0;
            int i = 0;
            long j2 = 0;
            while (true) {
                if (i < arrayList.size()) {
                    C1266400ix1 c1266400ix1 = (C1266400ix1) ((Map.Entry) arrayList.get(i)).getValue();
                    if (c1266400ix1.LIZJ < 3) {
                        break;
                    }
                    long j3 = c1266400ix1.LIZLLL;
                    if (j2 < j3) {
                        j2 = j3;
                    }
                    i++;
                } else {
                    j = j2;
                    break;
                }
            }
            if (jCurrentTimeMillis - j > 2000) {
                return true;
            }
            return false;
        }
        LJ();
        return true;
    }

    public static void LJIIIIZZ(JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = new ArrayList(LIZJ().LJI).iterator();
            while (it.hasNext()) {
                C1265550ive c1265550ive = (C1265550ive) it.next();
                long j = c1265550ive.LIZIZ;
                C1266400ix1 c1266400ix1 = c1265550ive.LIZ;
                jSONArray.put(C1265550ive.LIZ(c1266400ix1.LIZIZ, c1265550ive.LIZJ, j, c1266400ix1.LIZ));
            }
            C1260250in6.LIZ(jSONObject, "activity_track", jSONArray);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.tra8.ActivityLifecycle", "loadActivityTrack", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJII(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (int i = 0; i < 6; i++) {
                if (LIZJ().LJFF[i] != null && LIZJ().LJFF[i].LIZ != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("name", LIZJ().LJFF[i].LIZ.LIZ);
                    jSONObject3.put("time", LIZJ().LJFF[i].LIZIZ);
                    jSONObject2.put(LJIILJJIL[i], jSONObject3);
                }
            }
            ArrayList arrayList = new ArrayList(((HashMap) LIZJ().LIZLLL).entrySet());
            Collections.sort(arrayList, new AComparatorS80S0000000_27(33));
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("name", ((C1266400ix1) entry.getValue()).LIZ);
                jSONObject4.put("time", ((C1266400ix1) entry.getValue()).LJ);
                jSONArray.put(jSONObject4);
            }
            jSONObject2.put("alive_activities", jSONArray);
            Object jSONArray2 = new JSONArray();
            int size = ((ArrayList) LIZJ().LJ).size();
            while (true) {
                size--;
                if (size >= 0) {
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("name", ((C1266400ix1) ((ArrayList) LIZJ().LJ).get(size)).LIZ);
                    jSONObject5.put("time", ((C1266400ix1) ((ArrayList) LIZJ().LJ).get(size)).LIZLLL);
                } else {
                    jSONObject2.put("finish_activities", jSONArray2);
                    jSONObject.put("activity_trace", jSONObject2);
                    return;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.tra8.ActivityLifecycle", "loadActivityTrace", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0179 A[LOOP:3: B:34:0x0173->B:36:0x0179, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.io.File r10) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1265440ivT.LIZ(java.io.File):void");
    }

    public static void LJI(File file, JSONObject jSONObject) throws JSONException, IOException, NumberFormatException {
        try {
            jSONObject.put("is_background", new File(file, "background").exists());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.tra8.ActivityLifecycle", "lo", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String strLJFF = C1265480ivX.LJFF(new File(file, "activity_trace.json"));
        if (strLJFF != null) {
            try {
                C1265410ivQ.LIZLLL(jSONObject, new JSONObject(strLJFF));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.cr.tra8.ActivityLifecycle", "lo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            JSONArray jSONArray = new JSONArray();
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(file, "activity_track.inf")));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                String strLIZIZ = C1265550ive.LIZIZ(line);
                if (strLIZIZ != null) {
                    jSONArray.put(strLIZIZ);
                }
            }
            C1260250in6.LIZ(jSONObject, "activity_track", jSONArray);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.tra8.ActivityLifecycle", "lo", "java/io/IOException", ProfileManager.VERSION);
        }
        try {
            C1265450ivU.LIZLLL(file, jSONObject);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.cr.tra8.ActivityLifecycle", "lo", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LJIIIZ(int i, Activity activity) {
        C1265550ive c1265550ive;
        final String str;
        long j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iHashCode = activity.hashCode();
        C1266400ix1 c1266400ix1 = (C1266400ix1) ((HashMap) this.LIZLLL).get(Integer.valueOf(iHashCode));
        String name = null;
        if (c1266400ix1 == null) {
            if (i == 0) {
                j = jCurrentTimeMillis;
            } else {
                j = 0;
            }
            if (TextUtils.isEmpty(null)) {
                name = activity.getClass().getName();
            }
            c1266400ix1 = new C1266400ix1(name, j, iHashCode);
            ((HashMap) this.LIZLLL).put(Integer.valueOf(iHashCode), c1266400ix1);
        }
        c1266400ix1.LIZJ = i;
        c1266400ix1.LIZLLL = jCurrentTimeMillis;
        if (C1260270in8.LJI.LIZ) {
            final String str2 = c1266400ix1.LIZ;
            final long j2 = c1266400ix1.LJ;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    str = "";
                                } else {
                                    str = "onDestroy";
                                }
                            } else {
                                str = "onStop";
                            }
                        } else {
                            str = "onPause";
                        }
                    } else {
                        str = "onResume";
                    }
                } else {
                    str = "onStart";
                }
            } else {
                str = "onCreate";
            }
            final int iHashCode2 = activity.hashCode();
            HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0in7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append('.');
                    sb.append(str);
                    sb.append('@');
                    sb.append(Long.toHexString(iHashCode2));
                    String strRelease = StringBuilderCache.release(sb);
                    long j3 = j2;
                    try {
                        File fileLIZ = C1260270in8.LIZ();
                        if (fileLIZ != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("activityLifeCycle");
                            sb2.append(' ');
                            sb2.append(strRelease);
                            sb2.append(' ');
                            if (DateUtils.LIZJ == null) {
                                DateUtils.LIZJ = new SimpleDateFormat("yyyy-MM-dd@HH-mm-ss", Locale.getDefault());
                            }
                            sb2.append(DateUtils.LIZJ.format(new Date(j3)));
                            sb2.append('\n');
                            FileUtils.LJI(fileLIZ, StringBuilderCache.release(sb2), true);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.cr.tra8.ProcessTracker", "addEvent", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (this.LJI.size() < 50 || (c1265550ive = this.LJI.poll()) == null) {
            c1265550ive = new C1265550ive();
        }
        this.LJI.add(c1265550ive);
        c1265550ive.LIZ = c1266400ix1;
        long j3 = c1266400ix1.LIZLLL;
        c1265550ive.LIZIZ = j3;
        c1265550ive.LIZJ = c1266400ix1.LIZJ;
        C1266570ixI[] c1266570ixIArr = this.LJFF;
        if (c1266570ixIArr[i] == null) {
            c1266570ixIArr[i] = new C1266570ixI();
        }
        C1266570ixI c1266570ixI = c1266570ixIArr[i];
        c1266570ixI.LIZ = c1266400ix1;
        c1266570ixI.LIZIZ = j3;
        if (i == 5) {
            ((HashMap) this.LIZLLL).remove(Integer.valueOf(c1266400ix1.LIZIZ));
            if (((ArrayList) this.LJ).size() == 20) {
                ((ArrayList) this.LJ).remove(19);
            }
            ((ArrayList) this.LJ).add(c1266400ix1);
        }
    }
}
