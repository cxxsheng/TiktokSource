package X;

import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.ugc.aweme.ml.api.SmartFeedPreloadService;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;

/* renamed from: X.134L, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C134L {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Object LIZ(String str, String str2, int i) {
        String str3;
        SmartService service;
        SmartOutputData smartOutputDataLJII;
        SmartService service2;
        SmartOutputData smartOutputDataLJII2;
        String str4 = "";
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            str3 = "client.staytime_skip_r_score";
        } else {
            str3 = null;
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -1947331341:
                    if (str.equals("stay_time")) {
                        if (str2 != null) {
                            str4 = str2;
                        }
                        AbstractC19939512tC abstractC19939512tCLJ = C19939612tD.LJ(str4);
                        if (abstractC19939512tCLJ != null) {
                            return abstractC19939512tCLJ.LJIJJLI("r_1", str3);
                        }
                    }
                    break;
                case -1412682246:
                    if (str.equals("fast_or_slow")) {
                        SmartFeedPreloadService.Companion.getClass();
                        return C1671170tTs.LIZ.getPredictLabelResult();
                    }
                    break;
                case -624426625:
                    if (str.equals("client_stay_time") && (service = SmartServiceManager.Companion.instance().getService("smart_multi_task_client_feeds")) != null && (smartOutputDataLJII = service.LJII()) != null) {
                        if (str2 != null) {
                            str4 = str2;
                        }
                        SmartOutputData smartOutputDataLJFF = smartOutputDataLJII.LJFF("play_time_bucket", str4);
                        if (smartOutputDataLJFF != null) {
                            return smartOutputDataLJFF.getLabel();
                        }
                    }
                    break;
                case -173715085:
                    if (str.equals("client_skip") && (service2 = SmartServiceManager.Companion.instance().getService("smart_multi_task_client_feeds")) != null && (smartOutputDataLJII2 = service2.LJII()) != null) {
                        if (str2 != null) {
                            str4 = str2;
                        }
                        SmartOutputData smartOutputDataLJFF2 = smartOutputDataLJII2.LJFF("predict_time_binaryCls", str4);
                        if (smartOutputDataLJFF2 != null) {
                            return smartOutputDataLJFF2.getValue();
                        }
                    }
                    break;
                case 3532159:
                    if (str.equals(FreeSpaceBox.TYPE)) {
                        if (str2 != null) {
                            str4 = str2;
                        }
                        AbstractC19939512tC abstractC19939512tCLJ2 = C19939612tD.LJ(str4);
                        if (abstractC19939512tCLJ2 != null) {
                            return abstractC19939512tCLJ2.LJIJJLI("r_2", str3);
                        }
                    }
                    break;
            }
        }
        return null;
    }
}
