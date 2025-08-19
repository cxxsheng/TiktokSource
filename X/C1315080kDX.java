package X;

import android.os.SystemClock;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.RecordResponse;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.TeenTimeApi;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenMonitorManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeSpHelper;
import com.ss.android.ugc.aweme.teen.host.service.net.TeenRetrofitFactoryServiceImpl;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;

/* renamed from: X.0kDX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1315080kDX {
    public static final C1315080kDX LIZIZ = new C1315080kDX();
    public TeenTimeApi LIZ;

    public static long LIZ(long j) {
        if (j != 0) {
            j += TeenModeSpHelper.LIZ().getLong("teen_time_lock_temp_duration", 0L);
        }
        TeenModeSpHelper.LIZ().storeLong("teen_time_lock_temp_duration", j);
        return j;
    }

    public final void LIZIZ(int i, long j) {
        boolean zLJIIIZ;
        if (TeenageEERefactorExp.LIZIZ()) {
            TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
            zLJIIIZ = TeenageModeManagerNew.LJIIIIZZ();
        } else {
            TeenageModeManager.LIZ.getClass();
            zLJIIIZ = TeenageModeManager.LJIIIZ();
        }
        if (!zLJIIIZ) {
            ALog.i("TeenTimeHelper", "try recordTeenTime but not in teen mode, return");
            return;
        }
        long jLIZ = LIZ(j);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordTeenTime scene: ");
        sb.append(i);
        sb.append(", cache duration: ");
        sb.append(jLIZ);
        sb.append(", interval: ");
        sb.append(30000L);
        ALog.i("TeenTimeHelper", StringBuilderCache.release(sb));
        if (i == 1 && jLIZ < 30000) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("recordTeenTime scene: ");
        sb2.append(i);
        sb2.append(", duration: ");
        sb2.append(jLIZ);
        ALog.i("TeenTimeHelper", StringBuilderCache.release(sb2));
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, Integer.valueOf(i));
        if (this.LIZ == null) {
            this.LIZ = (TeenTimeApi) TeenRetrofitFactoryServiceImpl.LIZJ().LIZIZ().create(Api.LIZIZ).create(TeenTimeApi.class);
        }
        this.LIZ.teenTimeRecord(i, jLIZ / 1000).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<RecordResponse>() { // from class: X.0kDW
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("recordTeenTime error: ");
                sb3.append(th.getMessage());
                ALog.i("TeenTimeHelper", StringBuilderCache.release(sb3));
                boolean z = TeenMonitorManager.LIZ;
                TeenMonitorManager.LJIIJJI("/aweme/v1/minor/screentime/record/", -1, map, null);
            }

            @Override // io.reactivex.Observer
            public final void onNext(RecordResponse recordResponse) {
                RecordResponse recordResponse2 = recordResponse;
                if (recordResponse2.status_code == 0) {
                    long j2 = recordResponse2.totalDuration;
                    if (j2 >= 0) {
                        long j3 = j2 * 1000;
                        SharePrefCache.inst().getTodayVideoPlayTime().LIZLLL(Long.valueOf(j3), false);
                        C1316060kF7.LIZIZ(j3);
                        long j4 = recordResponse2.serverTimeStamp * 1000;
                        long j5 = jElapsedRealtime;
                        if (SettingsManager.getInstance().getBooleanValue("enable_use_server_date", true)) {
                            TimeManager timeManager = TimeManager.INSTANCE;
                            if (Math.abs(timeManager.getCurrentTime() - j4) > 20000) {
                                timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                                TimeManager.LIZIZ(j4, j5);
                            }
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("recordTeenTime success, total duration: ");
                        sb3.append(j3);
                        ALog.i("TeenTimeHelper", StringBuilderCache.release(sb3));
                    }
                }
                boolean z = TeenMonitorManager.LIZ;
                TeenMonitorManager.LJIIJJI("/aweme/v1/minor/screentime/record/", recordResponse2.status_code, map, null);
            }
        });
        LIZ(0L);
    }
}
