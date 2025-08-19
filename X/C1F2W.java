package X;

import com.bytedance.android.bst.impl.results.ExposureComputeResult;

/* renamed from: X.1F2W, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F2W {
    public static final C2304621F2r<ExposureComputeResult> LIZ = new C2304621F2r<>(new InterfaceC2304631F2s<ExposureComputeResult>() { // from class: X.1F2V
        @Override // X.InterfaceC2304631F2s
        public final ExposureComputeResult create() {
            return new ExposureComputeResult(-1L, false, -1L, false, false, 0.0f);
        }

        @Override // X.InterfaceC2304631F2s
        public final void LIZIZ(ExposureComputeResult exposureComputeResult) {
            exposureComputeResult.setAvailable(true);
        }

        @Override // X.InterfaceC2304631F2s
        public final void LIZ(ExposureComputeResult exposureComputeResult) {
            ExposureComputeResult exposureComputeResult2 = exposureComputeResult;
            exposureComputeResult2.setKey(-1L);
            exposureComputeResult2.setAvailable(false);
            exposureComputeResult2.setCreateTime(-1L);
            exposureComputeResult2.setVisible(false);
            exposureComputeResult2.setCovered(false);
            exposureComputeResult2.setExposurePercent(0.0f);
        }
    });
}
