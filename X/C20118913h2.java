package X;

import android.text.TextUtils;
import bolts.Task;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.PAGE;
import com.ss.android.ugc.aweme.main.IMainActivity;
import io.reactivex.functions.Consumer;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13h2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20118913h2 {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;

    public static void LIZ(boolean z) {
        if (z && !LIZIZ) {
            synchronized (C20118913h2.class) {
                if (!LIZIZ) {
                    LIZIZ = true;
                    AppMonitor.INSTANCE.getActivityPausedOb().subscribe(new Consumer() { // from class: X.13h4
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            if ((obj instanceof IMainActivity) && C20118913h2.LIZ) {
                                C20118913h2.LIZIZ(ProfileManager.VERSION, null);
                            }
                        }
                    });
                    Feed0VVManagerUtils.LIZIZ = new InterfaceC20119213h5() { // from class: X.13h3
                        @Override // X.InterfaceC20119213h5
                        public final void LIZ(PAGE page) {
                            if (C20118913h2.LIZ && PAGE.FEED != page) {
                                C20118913h2.LIZIZ("2", null);
                            }
                        }
                    };
                }
            }
        }
        if (LIZ != z) {
            LIZ = z;
        }
    }

    public static void LIZIZ(final String str, final String str2) {
        if (LIZ && !TextUtils.isEmpty(str)) {
            final String strLIZIZ = Feed0VVManagerUtils.LIZIZ();
            final String strLIZJ = Feed0VVManagerUtils.LIZJ();
            Task.call(new Callable() { // from class: X.13h1
                @Override // java.util.concurrent.Callable
                public final Object call() throws JSONException {
                    String str3 = strLIZIZ;
                    String str4 = strLIZJ;
                    String str5 = str;
                    String str6 = str2;
                    C1289540jYL c1289540jYL = new C1289540jYL();
                    c1289540jYL.LIZIZ("top_activity", str3);
                    c1289540jYL.LIZIZ("feed_tab", str4);
                    c1289540jYL.LIZIZ("err_code", str5);
                    c1289540jYL.LIZIZ("play_sess", String.valueOf(str6));
                    JSONObject jSONObjectLIZJ = c1289540jYL.LIZJ();
                    try {
                        jSONObjectLIZJ.put("preloader_type", C687002fR.LIZIZ());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.vid252", "lam28pre2err", "java/lang/Exception", ProfileManager.VERSION);
                        ExceptionMonitor.ensureNotReachHere(e);
                    }
                    MobClick mobClickObtain = MobClick.obtain();
                    mobClickObtain.setEventName("video_prepare_error");
                    mobClickObtain.setLabelName("perf_monitor");
                    mobClickObtain.setJsonObject(jSONObjectLIZJ);
                    MobClickHelper.onEvent(mobClickObtain);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("video_prepare_error", jSONObjectLIZJ, "com.ss.android.ugc.aweme.feed.VideoRequestStatus", "com.ss.android.ugc.aweme.feed.VideoRequestStatus", "lambda$statPrepareError$0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", ProfileManager.VERSION);
                    boolean z = C19919112pu.LIZIZ;
                    C19919112pu.LIZIZ(System.currentTimeMillis(), "video_prepare_error", jSONObjectLIZJ);
                    return null;
                }
            }, MobClickHelper.getExecutorService());
        }
    }
}
