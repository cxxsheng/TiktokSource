package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.callback.IServiceTimeListener;
import com.ss.android.ugc.aweme.activitytab.data.TimeRes;
import com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager;
import com.ss.android.ugc.aweme.activitytab.title.ActivityTopicTitleTimeManager;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

/* renamed from: X.1FL0, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1FL0 extends ActivityTimeManager {
    public C1FL4 LIZJ;
    public boolean LIZLLL;

    public abstract void LJI(TimeRes timeRes);

    public abstract void LJII();

    public abstract List<TimeRes> LJIIIIZZ();

    @Override // com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager
    public final void LIZ() {
        super.LIZ();
        this.LIZLLL = true;
    }

    @Override // com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager
    public final void LIZLLL() {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.1FLM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJII();
            }
        });
    }

    public final void LJFF() {
        if (!(!(this instanceof ActivityTopicTitleTimeManager))) {
            return;
        }
        long jLIZJ = LIZJ();
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("consume: ");
        sb.append(jLIZJ);
        c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
        List<TimeRes> listLJIIIIZZ = LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            for (TimeRes timeRes : listLJIIIIZZ) {
                boolean zContains = timeRes.contains(jLIZJ);
                C1BTG c1btg2 = C1BTG.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("filter startTime:");
                sb2.append(timeRes.getStartTime());
                sb2.append(" endTime:");
                sb2.append(timeRes.getEndTime());
                sb2.append(", contains:");
                sb2.append(zContains);
                sb2.append(", id:");
                sb2.append(timeRes.getId());
                c1btg2.LIZLLL("ActivityTab", StringBuilderCache.release(sb2));
                if (zContains) {
                    LJI(timeRes);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.1FL4] */
    public final long LJIIIZ() {
        int i;
        if (LocalTest.get().isActivityTabEnableDynamicTime()) {
            TimeManager timeManager = TimeManager.INSTANCE;
            timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            return timeManager.getCurrentTime() / 1000;
        }
        long currentTimeStamp = com.bytedance.ug.sdk.luckydog.api.time.TimeManager.inst().getCurrentTimeStamp();
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ActivityTimeManager] currentServiceTime: ");
        sb.append(currentTimeStamp);
        c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
        boolean z = false;
        if (currentTimeStamp > 0) {
            i = 0;
        } else {
            i = 1;
        }
        C2309221FKj.LJ(i);
        if (currentTimeStamp <= 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[ActivityTimeManager] registerServerTimeChange: ");
            if (this.LIZJ == null) {
                z = true;
            }
            sb2.append(z);
            c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb2));
            if (this.LIZJ == null) {
                this.LIZJ = new IServiceTimeListener() { // from class: X.1FL4
                    @Override // com.bytedance.ug.sdk.luckydog.api.callback.IServiceTimeListener
                    public final void onchange(boolean z2, long j) {
                        C1BTG c1btg2 = C1BTG.LIZIZ;
                        c1btg2.LIZLLL("ActivityTab", "[ActivityTimeManager] TimeManager onchange");
                        com.bytedance.ug.sdk.luckydog.api.time.TimeManager timeManagerInst = com.bytedance.ug.sdk.luckydog.api.time.TimeManager.inst();
                        timeManagerInst.LJ.remove(this.LIZ.LIZJ);
                        C1FL0 c1fl0 = this.LIZ;
                        c1fl0.getClass();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[ActivityTimeManager] handleServerTimeChange: ");
                        sb3.append(c1fl0.LIZLLL);
                        c1btg2.LIZLLL("ActivityTab", StringBuilderCache.release(sb3));
                        if (!c1fl0.LIZLLL) {
                            c1fl0.LIZLLL = true;
                            c1fl0.LIZLLL();
                        }
                    }
                };
                com.bytedance.ug.sdk.luckydog.api.time.TimeManager.inst().registerTimeCheckListener(this.LIZJ);
            }
        }
        return currentTimeStamp / 1000;
    }
}
