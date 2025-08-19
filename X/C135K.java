package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.ml.ab.OHRHistoryRecordExperiment$OHRHistoryRecordModel;

/* renamed from: X.135K, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C135K {
    public static boolean LIZ = false;
    public static OHRHistoryRecordExperiment$OHRHistoryRecordModel LIZIZ = null;
    public static float LIZJ = 0.8f;

    public static OHRHistoryRecordExperiment$OHRHistoryRecordModel LIZ() {
        if (!LIZ) {
            OHRHistoryRecordExperiment$OHRHistoryRecordModel oHRHistoryRecordExperiment$OHRHistoryRecordModel = (OHRHistoryRecordExperiment$OHRHistoryRecordModel) ABManager.getInstance().getValueSafely(true, "smart_ohr_service_record", 31744, OHRHistoryRecordExperiment$OHRHistoryRecordModel.class, null);
            LIZIZ = oHRHistoryRecordExperiment$OHRHistoryRecordModel;
            if (oHRHistoryRecordExperiment$OHRHistoryRecordModel != null) {
                LIZJ = oHRHistoryRecordExperiment$OHRHistoryRecordModel.threshold;
            }
            LIZ = true;
        }
        return LIZIZ;
    }
}
