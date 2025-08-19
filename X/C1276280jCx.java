package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.perflock.TaskScheduler;
import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0jCx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276280jCx extends AbstractC1268410j0G {
    public final String LIZ;
    public final Context LIZIZ;
    public final C1276290jCy LIZJ;

    @Override // X.AbstractC1268410j0G
    public final int LIZ(ScenarioAndActionContext scenarioAndActionContext) {
        Context context = this.LIZIZ;
        if (context == null) {
            return 0;
        }
        C1276290jCy c1276290jCy = this.LIZJ;
        if (c1276290jCy != null) {
            TaskScheduler.scheduleImportantTask(context, c1276290jCy.LIZ, c1276290jCy.LIZIZ, c1276290jCy.LIZJ);
            return 1;
        }
        String str = this.LIZ;
        if (str != null && !str.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            try {
                for (String str2 : str.split(";")) {
                    String[] strArrSplit = str2.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit.length == 3) {
                        C1276290jCy c1276290jCy2 = new C1276290jCy();
                        c1276290jCy2.LIZ = Integer.parseInt(strArrSplit[0]);
                        c1276290jCy2.LIZIZ = Integer.parseInt(strArrSplit[1]);
                        c1276290jCy2.LIZJ = Integer.parseInt(strArrSplit[2]);
                        arrayList.add(c1276290jCy2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C1276290jCy c1276290jCy3 = (C1276290jCy) it.next();
                        TaskScheduler.scheduleImportantTask(this.LIZIZ, c1276290jCy3.LIZ, c1276290jCy3.LIZIZ, c1276290jCy3.LIZJ);
                    }
                    return 1;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dp.ex.tas19", "paimp6tastr", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return 0;
    }

    public C1276280jCx(Context context, String str) {
        this.LIZIZ = context;
        this.LIZ = str;
    }

    public C1276280jCx(Context context, C1276290jCy c1276290jCy) {
        this.LIZIZ = context;
        this.LIZJ = c1276290jCy;
    }
}
