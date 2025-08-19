package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.keva.Keva;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1Ipy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2399631Ipy {
    @JvmStatic
    public static final void LIZ() {
        switch (Keva.getRepo("ab_repo_cold_boot").getInt("report_no_did_params_int", -1)) {
            case 0:
                ABManager.getInstance().getIntValue(true, "no_did_feed_req_exp_0", ClientExpManager.no_did_feed_req_exp_0());
                break;
            case 1:
                ABManager.getInstance().getIntValue(true, "no_did_feed_req_exp_1", ClientExpManager.no_did_feed_req_exp_1());
                break;
            case 2:
                ABManager.getInstance().getIntValue(true, "no_did_feed_req_exp_2", ClientExpManager.no_did_feed_req_exp_2());
                break;
            case 3:
                ABManager.getInstance().getIntValue(true, "no_did_feed_req_exp_3", ClientExpManager.no_did_feed_req_exp_3());
                break;
            case 4:
                ABManager.getInstance().getIntValue(true, "no_did_feed_req_exp_4", ClientExpManager.no_did_feed_req_exp_4());
                break;
            case 5:
                ABManager.getInstance().getIntValue(true, "no_did_feed_req_exp_5", ClientExpManager.no_did_feed_req_exp_5());
                break;
            case 6:
                ABManager.getInstance().getIntValue(true, "no_did_feed_req_exp_6", ClientExpManager.no_did_feed_req_exp_6());
                break;
            case 7:
                ABManager.getInstance().getIntValue(true, "no_did_feed_req_exp_7", ClientExpManager.no_did_feed_req_exp_7());
                break;
            case 8:
                ABManager.getInstance().getIntValue(true, "no_did_feed_req_exp_8", ClientExpManager.no_did_feed_req_exp_8());
                break;
            case 9:
                ABManager.getInstance().getIntValue(true, "no_did_feed_req_exp_9", ClientExpManager.no_did_feed_req_exp_9());
                break;
        }
    }
}
