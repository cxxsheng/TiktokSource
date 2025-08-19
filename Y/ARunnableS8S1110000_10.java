package Y;

import X.C463520Hzn;
import com.bytedance.user.engagement.hw.search.donate.HwSearchServiceImpl;
import com.bytedance.user.engagement.hw.search.donate.service.impl.SearchIndexDataRequestServiceImpl$requestSearchDonationData$3;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ARunnableS8S1110000_10 implements Runnable {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    public static final void run$0(ARunnableS8S1110000_10 aRunnableS8S1110000_10) throws JSONException {
        HwSearchServiceImpl.m643onItemClickEd$lambda0((JSONObject) aRunnableS8S1110000_10.l1, aRunnableS8S1110000_10.s0, aRunnableS8S1110000_10.z2);
    }

    public static final void run$1(ARunnableS8S1110000_10 aRunnableS8S1110000_10) {
        SearchIndexDataRequestServiceImpl$requestSearchDonationData$3.m644lambda$semisugar$invoke$lambda0$0(aRunnableS8S1110000_10.z2, (C463520Hzn) aRunnableS8S1110000_10.l1, aRunnableS8S1110000_10.s0);
    }

    public static final void run$2(ARunnableS8S1110000_10 aRunnableS8S1110000_10) {
        SearchIndexDataRequestServiceImpl$requestSearchDonationData$3.m646lambda$semisugar$invoke$lambda2$0(aRunnableS8S1110000_10.z2, (C463520Hzn) aRunnableS8S1110000_10.l1, aRunnableS8S1110000_10.s0);
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS8S1110000_10(String str, Object obj, boolean z, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.z2 = z;
    }
}
