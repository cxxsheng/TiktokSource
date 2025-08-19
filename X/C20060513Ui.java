package X;

import android.os.SystemClock;
import bolts.Task;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.model.FeedAppLogParams;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.OneTimeEnum;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13Ui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20060513Ui {
    public static final C20060613Uj LIZJ = new Object() { // from class: X.13Uj
    };
    public static final int LIZLLL = CameraPositionSearchWaitTime.DEFAULT;
    public long LIZ;
    public volatile boolean LIZIZ = C19905412nh.LIZ.LIZ(OneTimeEnum.FEED_REQ);

    public final void LIZIZ(final String requestMethod) {
        Intrinsics.checkNotNullParameter(requestMethod, "requestMethod");
        C1240930iHw c1240930iHw = C1240930iHw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start requestMethod=");
        sb.append(requestMethod);
        sb.append(",mIsFirst=");
        sb.append(this.LIZIZ);
        c1240930iHw.info("FeedReqAppLogUtil", StringBuilderCache.release(sb));
        this.LIZ = SystemClock.elapsedRealtime();
        long j = C1257210iiC.LIZ;
        long jElapsedRealtime = 0;
        C1257210iiC.LIZ = 0L;
        if (j > 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        }
        final String string = Long.toString(jElapsedRealtime);
        final String strLIZIZ = Feed0VVManagerUtils.LIZIZ();
        final String strLIZJ = Feed0VVManagerUtils.LIZJ();
        Task.call(new Callable() { // from class: X.13Uh
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                C1289540jYL c1289540jYL = new C1289540jYL();
                c1289540jYL.LIZIZ("is_first", String.valueOf(this.a.LIZIZ ? 1 : 0));
                c1289540jYL.LIZIZ("feed_tab", strLIZJ);
                c1289540jYL.LIZIZ("top_activity", strLIZIZ);
                c1289540jYL.LIZIZ("request_method", requestMethod);
                c1289540jYL.LIZIZ("duration", string);
                if (strLIZJ.equals("FEED_VIDEO_HOTSOON")) {
                    c1289540jYL.LIZIZ("enter_from", "homepage_video_hotsoon");
                }
                c1289540jYL.LIZIZ("access", NetworkUtils.getNetworkAccessTypeWithCert(AppContextManager.INSTANCE.getApplicationContext(), TokenCert.Companion.with("bpea-player_report_net_type")));
                c1289540jYL.LIZ(Double.valueOf(C13Q2.LIZ().LIZ), "network_speed");
                c1289540jYL.LIZ(Long.valueOf(C13Q2.LIZ().LIZIZ), "network_speed_timestamp");
                c1289540jYL.LIZ(Integer.valueOf(TTNetInit.getEffectiveConnectionType()), "network_status");
                C13WZ.a.getClass();
                c1289540jYL.LIZ(Integer.valueOf(C13WZ.b.get()), "is_weak_net_status");
                JSONObject jSONObjectLIZJ = c1289540jYL.LIZJ();
                TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_request", jSONObjectLIZJ, "com.ss.android.ugc.aweme.feed.FeedReqAppLogUtil", "com.ss.android.ugc.aweme.feed.FeedReqAppLogUtil$start$1", "call", "()Ljava/lang/Object;", "0");
                boolean z = C19919112pu.LIZIZ;
                C19919112pu.LIZIZ(System.currentTimeMillis(), "feed_request", jSONObjectLIZJ);
                return null;
            }
        }, MobClickHelper.getExecutorService());
    }

    public final void LIZ(final int i, final String requestMethod, final FeedAppLogParams feedAppLogParams, final Exception exc) {
        int i2;
        Intrinsics.checkNotNullParameter(requestMethod, "requestMethod");
        FeedCacheLoader.LIZ.getClass();
        final boolean z = FeedCacheLoader.LJ;
        FeedCacheLoader.LJ = false;
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZ;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final String strLIZJ = Feed0VVManagerUtils.LIZJ();
        final String strLIZIZ = Feed0VVManagerUtils.LIZIZ();
        if (z) {
            i2 = -1;
        } else if (this.LIZIZ) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        final String strValueOf = String.valueOf(i2);
        C1240930iHw c1240930iHw = C1240930iHw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("log isFirst=");
        sb.append(strValueOf);
        sb.append(",isPreloadCache=");
        sb.append(z);
        sb.append(",requestMethod=");
        sb.append(requestMethod);
        sb.append("，feedTab=");
        sb.append(strLIZJ);
        c1240930iHw.info("FeedReqAppLogUtil", StringBuilderCache.release(sb));
        Task.call(new Callable() { // from class: X.13jI
            /* JADX WARN: Can't wrap try/catch for region: R(22:0|2|(5:4|174|5|(7:161|9|(1:25)(7:17|159|18|(0)(1:22)|165|27|(2:29|(2:31|(1:33))))|26|165|27|(0))(1:37)|98)(3:38|(6:40|169|41|(1:43)|44|(5:46|(1:58)(1:50)|60|171|(8:163|62|63|(1:65)|66|(2:68|(1:70))|71|72)(6:75|(1:77)|78|155|(1:84)(2:82|83)|154))(2:51|(5:53|(0)(2:57|59)|60|171|(0)(0))(0)))(3:89|157|90)|95)|99|(1:140)(1:103)|104|(18:106|(1:108)(17:130|(1:132)|133|(4:135|(1:137)|110|(1:112))|113|(1:115)(1:129)|116|(1:118)|119|(3:121|(1:123)(1:128)|124)|125|(6:127|167|141|(2:144|142)|176|145)|148|172|149|152|153)|109|110|(0)(0)|113|(0)(0)|116|(0)|119|(0)|125|(0)|148|172|149|152|153)(1:138)|139|113|(0)(0)|116|(0)|119|(0)|125|(0)|148|172|149|152|153|(1:(0))) */
            /* JADX WARN: Code restructure failed: missing block: B:150:0x051f, code lost:
            
                r3 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:151:0x0520, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, "c.s.a.u.aw.f.fee67", "rfereres1sta", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r3);
             */
            /* JADX WARN: Removed duplicated region for block: B:101:0x037e  */
            /* JADX WARN: Removed duplicated region for block: B:106:0x0397  */
            /* JADX WARN: Removed duplicated region for block: B:112:0x03a5  */
            /* JADX WARN: Removed duplicated region for block: B:115:0x0415  */
            /* JADX WARN: Removed duplicated region for block: B:118:0x0424  */
            /* JADX WARN: Removed duplicated region for block: B:121:0x046a  */
            /* JADX WARN: Removed duplicated region for block: B:127:0x0491  */
            /* JADX WARN: Removed duplicated region for block: B:129:0x049b  */
            /* JADX WARN: Removed duplicated region for block: B:138:0x04bd  */
            /* JADX WARN: Removed duplicated region for block: B:140:0x04c3  */
            /* JADX WARN: Removed duplicated region for block: B:163:0x0172 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00af A[Catch: Exception -> 0x0366, TryCatch #5 {Exception -> 0x0366, blocks: (B:27:0x00a0, B:29:0x00af, B:31:0x00bc, B:33:0x00c4), top: B:165:0x00a0 }] */
            /* JADX WARN: Removed duplicated region for block: B:58:0x0162  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x02e8 A[Catch: Exception -> 0x0332, TRY_ENTER, TryCatch #8 {Exception -> 0x0332, blocks: (B:72:0x02dc, B:75:0x02e8, B:77:0x02f7, B:78:0x0311, B:80:0x0317, B:82:0x031f), top: B:171:0x0170 }] */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object call() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1346
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.CallableC20132913jI.call():java.lang.Object");
            }
        }, MobClickHelper.getExecutorService());
        if (C1259460ilp.LIZIZ < 0) {
            C1259460ilp.LIZIZ = SystemClock.elapsedRealtime();
        }
        if (!z) {
            this.LIZIZ = false;
        }
        if (i == 1) {
            C20118913h2.LIZ(true);
        }
    }
}
