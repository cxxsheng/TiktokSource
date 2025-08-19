package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.monitor.NearbyBaseMonitorType;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bPO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976470bPO extends C978470bSc {
    public final C991430bnW LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public GuessLikePageViewModel LJIIJJI;
    public final HashMap<String, String> LJIIL;
    public String LJIILIIL;

    @Override // X.C465480I7b, X.InterfaceC976370bPE
    public final void report() {
        C975330bNY c975330bNYLJFF;
        Map<String, Object> mapLJIIJ;
        long j = this.LJIIIIZZ;
        long j2 = this.LJII;
        long j3 = j - j2;
        long j4 = this.LJIIJ - this.LJIIIZ;
        if (j2 > 0 && j3 > 0) {
            LJFF("total_request_time", String.valueOf(j3));
        }
        if (this.LJIIIZ > 0 && j4 > 0) {
            LJFF("dito_parse_time", String.valueOf(j4));
        }
        Map<String, ? extends Object> map = this.LJI.r;
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                LIZIZ(entry.getKey(), entry.getValue().toString(), NearbyMonitorParameterType.METRIC);
            }
        }
        GuessLikePageViewModel guessLikePageViewModel = this.LJIIJJI;
        if (guessLikePageViewModel != null && (c975330bNYLJFF = guessLikePageViewModel.LJFF()) != null && (mapLJIIJ = c975330bNYLJFF.LJIIJ()) != null) {
            for (Map.Entry<String, Object> entry2 : mapLJIIJ.entrySet()) {
                String key = entry2.getKey();
                Object value = entry2.getValue();
                if (value != null) {
                    LIZIZ(key, value.toString(), NearbyMonitorParameterType.METRIC);
                }
            }
        }
        if (StringUtilsKt.isNonNullOrEmpty(this.LJIILIIL)) {
            try {
                HashMap map2 = (HashMap) GsonUtil.fromJson(this.LJIILIIL, (Class) new HashMap().getClass());
                Intrinsics.checkNotNull(map2);
                for (Map.Entry entry3 : map2.entrySet()) {
                    LIZIZ((String) entry3.getKey(), (String) entry3.getValue(), NearbyMonitorParameterType.METRIC);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.mon.gue27", "r", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        LIZ(this.LJIIL, NearbyMonitorParameterType.METRIC);
        super.report();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C976470bPO(C991430bnW guessLikeContext) {
        super("life_feed_request_monitor", NearbyBaseMonitorType.REPORT_TEA);
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
        this.LJI = guessLikeContext;
        this.LJIIL = new HashMap<>();
    }

    public final void LJFF(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LJIIL.put(key, str);
    }
}
