package X;

import android.app.Activity;
import android.text.TextUtils;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.ugc.aweme.analysis.Analysis;
import com.ss.android.ugc.aweme.analysis.AnalysisProvider;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.metrics.StayTimeEvent;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;

/* renamed from: X.0VnI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C812490VnI implements GenericLifecycleObserver {
    public long a;
    public final WeakReference<AnalysisProvider> b;
    public final Activity c;

    public C812490VnI(Activity activity) {
        this.c = activity;
        if (activity instanceof AnalysisProvider) {
            this.b = new WeakReference<>(activity);
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        int i = C277480AnP.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2 && this.a != -1) {
                final long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
                if (jCurrentTimeMillis > 0) {
                    Task.call(new Callable() { // from class: X.0i0T
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            AnalysisProvider analysisProvider;
                            Analysis analysis;
                            String strOptString;
                            String strOptString2;
                            String strOptString3;
                            String str;
                            C812490VnI c812490VnI = this.a;
                            long j = jCurrentTimeMillis;
                            WeakReference<AnalysisProvider> weakReference = c812490VnI.b;
                            if (weakReference != null && (analysisProvider = weakReference.get()) != null && (analysis = analysisProvider.getAnalysis()) != null && !TextUtils.isEmpty(analysis.getLabelName())) {
                                MobClickCombiner.onEvent(c812490VnI.c, "stay_time", analysis.getLabelName(), j, analysis.getExt_value());
                                if (analysis.getExt_json() != null) {
                                    JSONObjectProtectorUtils.getString(analysis.getExt_json(), "process_id");
                                    JSONObjectProtectorUtils.getString(analysis.getExt_json(), "challenge_id");
                                }
                                String strOptString4 = "";
                                if (analysis.getOpt_json() == null) {
                                    str = "";
                                    strOptString = "";
                                    strOptString2 = "";
                                } else {
                                    try {
                                        strOptString = analysis.getOpt_json().optString("meta_song_id");
                                    } catch (Exception e) {
                                        e = e;
                                        strOptString = "";
                                    }
                                    try {
                                        strOptString2 = analysis.getOpt_json().optString("music_id");
                                        try {
                                            strOptString3 = analysis.getOpt_json().optString("enter_method");
                                            try {
                                                strOptString4 = analysis.getOpt_json().optString("previous_page");
                                            } catch (Exception e2) {
                                                e = e2;
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.com3.ana2", "lampau2", "java/lang/Exception", ProfileManager.VERSION);
                                                EnsureManager.ensureNotReachHere(c812490VnI.toString());
                                                str = strOptString4;
                                                strOptString4 = strOptString3;
                                                StayTimeEvent stayTimeEvent = new StayTimeEvent();
                                                stayTimeEvent.LJJJJZ = String.valueOf(j);
                                                stayTimeEvent.LIZJ = analysis.getLabelName();
                                                stayTimeEvent.LJJJJIZL(AwemeService.LJIJI().getAwemeById(String.valueOf(analysis.getValue())));
                                                stayTimeEvent.LIZLLL = strOptString4;
                                                stayTimeEvent.LJJLIIIJLJLI = analysis.getExtraParams();
                                                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                                                stayTimeEvent.LJ("meta_song_id", strOptString, c8398039t);
                                                stayTimeEvent.LJ("music_id", strOptString2, c8398039t);
                                                stayTimeEvent.LJ("previous_page", str, c8398039t);
                                                stayTimeEvent.post();
                                                return null;
                                            }
                                        } catch (Exception e3) {
                                            e = e3;
                                            strOptString3 = "";
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        strOptString2 = "";
                                        strOptString3 = "";
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.com3.ana2", "lampau2", "java/lang/Exception", ProfileManager.VERSION);
                                        EnsureManager.ensureNotReachHere(c812490VnI.toString());
                                        str = strOptString4;
                                        strOptString4 = strOptString3;
                                        StayTimeEvent stayTimeEvent2 = new StayTimeEvent();
                                        stayTimeEvent2.LJJJJZ = String.valueOf(j);
                                        stayTimeEvent2.LIZJ = analysis.getLabelName();
                                        stayTimeEvent2.LJJJJIZL(AwemeService.LJIJI().getAwemeById(String.valueOf(analysis.getValue())));
                                        stayTimeEvent2.LIZLLL = strOptString4;
                                        stayTimeEvent2.LJJLIIIJLJLI = analysis.getExtraParams();
                                        C8398039t c8398039t2 = InterfaceC1992507kW.LIZ;
                                        stayTimeEvent2.LJ("meta_song_id", strOptString, c8398039t2);
                                        stayTimeEvent2.LJ("music_id", strOptString2, c8398039t2);
                                        stayTimeEvent2.LJ("previous_page", str, c8398039t2);
                                        stayTimeEvent2.post();
                                        return null;
                                    }
                                    str = strOptString4;
                                    strOptString4 = strOptString3;
                                }
                                StayTimeEvent stayTimeEvent22 = new StayTimeEvent();
                                stayTimeEvent22.LJJJJZ = String.valueOf(j);
                                stayTimeEvent22.LIZJ = analysis.getLabelName();
                                stayTimeEvent22.LJJJJIZL(AwemeService.LJIJI().getAwemeById(String.valueOf(analysis.getValue())));
                                stayTimeEvent22.LIZLLL = strOptString4;
                                stayTimeEvent22.LJJLIIIJLJLI = analysis.getExtraParams();
                                C8398039t c8398039t22 = InterfaceC1992507kW.LIZ;
                                stayTimeEvent22.LJ("meta_song_id", strOptString, c8398039t22);
                                stayTimeEvent22.LJ("music_id", strOptString2, c8398039t22);
                                stayTimeEvent22.LJ("previous_page", str, c8398039t22);
                                stayTimeEvent22.post();
                                return null;
                            }
                            return null;
                        }
                    }, MobClickHelper.getExecutorService());
                }
                this.a = -1L;
                return;
            }
            return;
        }
        this.a = System.currentTimeMillis();
    }
}
