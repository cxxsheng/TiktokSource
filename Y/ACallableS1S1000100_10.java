package Y;

import X.C0H60;
import X.C2262271DZu;
import X.C2262291DZw;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ACallableS1S1000100_10 implements Callable {
    public final int $t;
    public long j1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS1S1000100_10 aCallableS1S1000100_10) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = aCallableS1S1000100_10.s0;
            if (str == null) {
                str = "";
            }
            jSONObject.put("group_id", str);
            C0H60.LIZ = SystemClock.uptimeMillis() - aCallableS1S1000100_10.j1;
            jSONObject.put("duration", String.valueOf(C0H60.LIZ));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri5.PoiVisitStoreTabFragmentV2$onRefreshResult$1", "cal", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "AwemeListFragment", e.getMessage());
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("post_list", jSONObject, "com.ss.android.ugc.aweme.privatedomain.PoiVisitStoreTabFragmentV2", "com.ss.android.ugc.aweme.privatedomain.PoiVisitStoreTabFragmentV2$onRefreshResult$1", "call", "()Ljava/lang/Object;", "0");
        return null;
    }

    public static final Object call$1(ACallableS1S1000100_10 aCallableS1S1000100_10) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = aCallableS1S1000100_10.s0;
            if (str == null) {
                str = "";
            }
            jSONObject.put("group_id", str);
            C0H60.LIZ = SystemClock.uptimeMillis() - aCallableS1S1000100_10.j1;
            jSONObject.put("duration", String.valueOf(C0H60.LIZ));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.col2.CollectTabVideoFragment$onRefreshResult$1", "cal", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("post_list", jSONObject, "com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectTabVideoFragment", "com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectTabVideoFragment$onRefreshResult$1", "call", "()Ljava/lang/Object;", "0");
        return null;
    }

    public static final Object call$2(ACallableS1S1000100_10 aCallableS1S1000100_10) throws JSONException {
        String str = aCallableS1S1000100_10.s0;
        long j = aCallableS1S1000100_10.j1;
        int i = C2262271DZu.v1;
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = "";
        }
        try {
            jSONObject.put("group_id", str);
            C0H60.LIZ = SystemClock.uptimeMillis() - j;
            jSONObject.put("duration", String.valueOf(C0H60.LIZ));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.pri3", "lambda$onRefreshResult$8", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("post_list", jSONObject, "com.ss.android.ugc.aweme.social.PrivateFragment", "com.ss.android.ugc.aweme.social.PrivateFragment", "lambda$onRefreshResult$8", "(Ljava/lang/String;J)Ljava/lang/Object;", ProfileManager.VERSION);
        return null;
    }

    public static final Object call$3(ACallableS1S1000100_10 aCallableS1S1000100_10) throws JSONException {
        String str = aCallableS1S1000100_10.s0;
        long j = aCallableS1S1000100_10.j1;
        int i = C2262291DZw.U;
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = "";
        }
        try {
            jSONObject.put("group_id", str);
            C0H60.LIZ = SystemClock.uptimeMillis() - j;
            jSONObject.put("duration", String.valueOf(C0H60.LIZ));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.dep2.old", "lamrefres44", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("post_list", jSONObject, "com.ss.android.ugc.aweme.profile.deprecated.OldCollectTabFragment", "com.ss.android.ugc.aweme.profile.deprecated.OldCollectTabFragment", "lambda$onRefreshResult$4", "(Ljava/lang/String;J)Ljava/lang/Object;", ProfileManager.VERSION);
        return null;
    }

    public ACallableS1S1000100_10(String str, long j, int i) {
        this.$t = i;
        switch (i) {
            case 0:
            case 1:
                this.s0 = str;
                this.j1 = j;
                break;
            default:
                this.s0 = str;
                this.j1 = j;
                break;
        }
    }
}
