package Y;

import X.C0H8G;
import X.C0H8H;
import X.C0H8N;
import X.C0H8P;
import X.C0H8Q;
import X.C0I36;
import X.C0I37;
import X.C0I3A;
import X.C0I3L;
import X.C1281850jLw;
import X.C394801Yp;
import X.C463390Hza;
import android.app.Application;
import android.content.Context;
import android.util.Pair;
import com.bytedance.android.push.permission.boot.component.GoogleTopSysActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.widget.template.AppWidgetKey;
import com.bytedance.widget.template.AppWidgetUtils;
import com.bytedance.widget.template.BaseAppWidgetAction;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.awemepushapi.PullNoticeEvent;
import com.ss.android.ugc.awemepushlib.interaction.PushInitializer;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.push.permission_dialog.PushPermissionDialogManager;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ARunnableS147S0000000_10 implements Runnable {
    public final int $t;

    public static final void run$11(ARunnableS147S0000000_10 aRunnableS147S0000000_10) {
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                PushInitializer.LJ();
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS147S0000000_10 aRunnableS147S0000000_10) {
        C463390Hza.LIZ.LJ(false);
    }

    public static final void run$2(ARunnableS147S0000000_10 aRunnableS147S0000000_10) {
        C463390Hza.LIZ.LJ(false);
    }

    public static final void run$3(ARunnableS147S0000000_10 aRunnableS147S0000000_10) {
        C463390Hza.LIZ.LJ(false);
    }

    public static final void run$4(ARunnableS147S0000000_10 aRunnableS147S0000000_10) {
        C463390Hza.LIZ.LJ(false);
    }

    public static final void run$5(ARunnableS147S0000000_10 aRunnableS147S0000000_10) {
        C463390Hza.LIZ.LJ(false);
    }

    public static final void run$6(ARunnableS147S0000000_10 aRunnableS147S0000000_10) {
        Worker.EXECUTOR = ThreadPoolHelper.getDefaultExecutor();
    }

    public static final void run$9(ARunnableS147S0000000_10 aRunnableS147S0000000_10) {
        ExecutorService executorService = PushPermissionDialogManager.LIZ;
        PushPermissionDialogManager.LIZ();
    }

    public static final void run$10(ARunnableS147S0000000_10 aRunnableS147S0000000_10) {
        GoogleTopSysActivity googleTopSysActivity;
        WeakReference<GoogleTopSysActivity> weakReference = GoogleTopSysActivity.h;
        if (weakReference != null) {
            googleTopSysActivity = weakReference.get();
        } else {
            googleTopSysActivity = null;
        }
        googleTopSysActivity.finish();
    }

    public static final void run$12(ARunnableS147S0000000_10 aRunnableS147S0000000_10) {
        LocalTest.get().openTestSetting(ApplicationHolder.getCurrentActivity());
    }

    public static final void run$7(ARunnableS147S0000000_10 aRunnableS147S0000000_10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PullNoticeEvent.SCREEN_ON);
        PushService.createIPushApibyMonsterPlugin(false).sendEventToPushServer(arrayList, null);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public ARunnableS147S0000000_10(int r3) {
        /*
            r2 = this;
            r2.$t = r3
            switch(r3) {
                case 0: goto Lc;
                case 1: goto Lc;
                case 2: goto Lc;
                case 3: goto Lc;
                case 4: goto Lc;
                case 5: goto Lc;
                case 6: goto Lc;
                case 7: goto Lc;
                case 8: goto Lc;
                case 9: goto L5;
                case 10: goto Lc;
                case 11: goto Lc;
                case 12: goto Lc;
                case 13: goto Lc;
                default: goto L5;
            }
        L5:
            r1 = r2
            java.util.concurrent.ExecutorService r0 = com.ss.android.ugc.push.permission_dialog.PushPermissionDialogManager.LIZ
        L8:
            r1.<init>()
            return
        Lc:
            r1 = r2
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS147S0000000_10.<init>(int):void");
    }

    public static final void run$0(ARunnableS147S0000000_10 aRunnableS147S0000000_10) {
        Context applicationContext;
        AppWidgetKey[] appWidgetKeyArrValues = AppWidgetKey.values();
        int length = appWidgetKeyArrValues.length;
        int i = 0;
        while (i < length) {
            AppWidgetKey appWidgetKey = appWidgetKeyArrValues[i];
            i++;
            Application application = C0I37.LIZ;
            if (application != null && (applicationContext = application.getApplicationContext()) != null) {
                AppWidgetUtils.LIZIZ().getClass();
                BaseAppWidgetAction baseAppWidgetActionLIZ = C0I3A.LIZ(appWidgetKey);
                if ((baseAppWidgetActionLIZ instanceof C0I3L) && baseAppWidgetActionLIZ != null) {
                    AppWidgetUtils.LIZ().getClass();
                    int[] iArrLIZIZ = C0I36.LIZIZ(applicationContext, appWidgetKey);
                    if (iArrLIZIZ.length == 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("widget ");
                        sb.append(appWidgetKey.getValue());
                        sb.append(" is not installed, return.");
                        StringBuilderCache.release(sb);
                    } else {
                        AppWidgetUtils.LIZIZ().getClass();
                        BaseAppWidgetAction baseAppWidgetActionLIZ2 = C0I3A.LIZ(appWidgetKey);
                        if (baseAppWidgetActionLIZ2 != null) {
                            baseAppWidgetActionLIZ2.LJ(applicationContext, appWidgetKey, iArrLIZIZ, null);
                        }
                    }
                }
            } else {
                return;
            }
        }
    }

    public static final void run$13(ARunnableS147S0000000_10 aRunnableS147S0000000_10) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("hardware", C1281850jLw.LJ());
            jSONObject.put("core_num", C0H8Q.LIZ());
            List<Pair<Long, Long>> listLIZ = C0H8P.LIZ();
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) listLIZ;
                if (i >= arrayList.size()) {
                    break;
                }
                sb.append(((Pair) arrayList.get(i)).second);
                if (i < arrayList.size() - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                i++;
            }
            jSONObject.put("available_freq_max", sb.toString());
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < C0H8Q.LIZ(); i2++) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("/sys/devices/system/cpu/cpu");
                sb2.append(i2);
                sb2.append("/topology/physical_package_id");
                arrayList2.add(Integer.valueOf(C0H8N.LIZ(C0H8G.LIZIZ(StringBuilderCache.release(sb2)), -1)));
            }
            jSONObject.put("physical_package_id", C394801Yp.LIZ(arrayList2));
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < C0H8Q.LIZ(); i3++) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("/sys/devices/system/cpu/cpu");
                sb3.append(i3);
                sb3.append("/topology/package_cpus");
                arrayList3.add(Integer.valueOf(C0H8N.LIZ(C0H8G.LIZIZ(StringBuilderCache.release(sb3)), -1)));
            }
            jSONObject.put("package_cpus", C394801Yp.LIZ(arrayList3));
            List<Pair<String, String>> listLIZ2 = C0H8H.LIZ();
            if (listLIZ2 != null) {
                ArrayList arrayList4 = (ArrayList) listLIZ2;
                jSONObject.put("cluster_num", arrayList4.size());
                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                    jSONObject.put("cluster" + i4 + "_cpus", ((Pair) arrayList4.get(i4)).second);
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("prf_exp_map_cpu_info", jSONObject, "com.ss.android.ugc.aweme.legoImp.task.jarvis.expmap.CpuInfoCollector", "com.ss.android.ugc.aweme.legoImp.task.jarvis.expmap.CpuInfoCollector", "lambda$reportTeaAsync$0", "()V", ProfileManager.VERSION);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.ja.expmap.CpuInfoCollector", "dumpCpuInfo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
