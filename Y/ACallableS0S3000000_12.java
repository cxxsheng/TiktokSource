package Y;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.Callable;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ACallableS0S3000000_12 implements Callable {
    public final int $t;
    public String s0;
    public String s1;
    public String s2;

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

    public static final Object call$0(ACallableS0S3000000_12 aCallableS0S3000000_12) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", ProfileManager.VERSION);
        String str = aCallableS0S3000000_12.s0;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        jSONObject.put("group_id", str);
        String str3 = aCallableS0S3000000_12.s1;
        if (str3 != null) {
            str2 = str3;
        }
        jSONObject.put("enter_from", str2);
        jSONObject.put("activity_id", aCallableS0S3000000_12.s2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("digg_alienation_icon", jSONObject, "com.ss.android.ugc.aweme.feed.widget.helper.MonitorDynamicLikeAnimHelper", "com.ss.android.ugc.aweme.feed.widget.helper.MonitorDynamicLikeAnimHelper", "mobEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS0S3000000_12 aCallableS0S3000000_12) throws JSONException {
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.instance().get(IMonitorReportService.class);
        if (iMonitorReportService != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("finalContainer", aCallableS0S3000000_12.s0);
            if (!TextUtils.isEmpty(aCallableS0S3000000_12.s1)) {
                jSONObject.put("failedReason", aCallableS0S3000000_12.s1);
            }
            String str = aCallableS0S3000000_12.s2;
            if (str.contains("rifle_mega_object_id")) {
                str = aCallableS0S3000000_12.s2.split("&rifle_mega_object_id")[0];
            }
            iMonitorReportService.report(new ReportInfo("cross_load_url_event", str, "web", jSONObject, new JSONObject(), Boolean.FALSE, null, null));
        }
        return Boolean.TRUE;
    }

    public ACallableS0S3000000_12(String str, int i) {
        this.$t = i;
        this.s0 = "Cross";
        this.s1 = "";
        this.s2 = str;
    }

    public ACallableS0S3000000_12(String str, String str2, String str3, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
    }
}
