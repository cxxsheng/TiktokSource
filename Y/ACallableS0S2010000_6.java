package Y;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.Callable;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ACallableS0S2010000_6 implements Callable {
    public final int $t;
    public String s0;
    public String s1;
    public boolean z2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S2010000_6 aCallableS0S2010000_6) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("search_result_id", aCallableS0S2010000_6.s0);
            if (aCallableS0S2010000_6.z2) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("is_inner", i);
            jSONObject.put("search_id", aCallableS0S2010000_6.s1);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("delete_double_column_card", jSONObject, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.jump.CachalotModuleFeedOperator", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.jump.CachalotModuleFeedOperator$mobDeleteDoubleColumnCard$1", "call", "()V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.ju.CachalotModuleFeedOperator$mobDeleteDoubleColumnCard$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS0S2010000_6 aCallableS0S2010000_6) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("search_result_id", aCallableS0S2010000_6.s0);
            if (aCallableS0S2010000_6.z2) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("is_inner", i);
            jSONObject.put("search_id", aCallableS0S2010000_6.s1);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("delete_double_column_card", jSONObject, "com.ss.android.ugc.aweme.search.cachalot.feedback.FeedBackHelper", "com.ss.android.ugc.aweme.search.cachalot.feedback.FeedBackHelper$mobDeleteDoubleColumnCard$1", "call", "()V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.cac.fee2.FeedBackHelper$mobDeleteDoubleColumnCard$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public ACallableS0S2010000_6(String str, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.z2 = true;
        this.s1 = str2;
    }

    public ACallableS0S2010000_6(String str, boolean z, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.z2 = z;
        this.s1 = str2;
    }
}
