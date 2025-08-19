package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobCollectStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kkJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335400kkJ implements InterfaceC1341160ktb<C1335420kkL> {
    public final C1335420kkL LIZ;
    public final MutableLiveData<FlashMobCollectStatus> LIZIZ;

    @Override // X.InterfaceC1341160ktb
    public final void LIZ(long j) {
    }

    @Override // X.InterfaceC1341160ktb
    public final InterfaceC1340790kt0 LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1341160ktb
    public final void LIZJ(boolean z) {
        if (z) {
            MutableLiveData<FlashMobCollectStatus> mutableLiveData = this.LIZIZ;
            if (mutableLiveData != null) {
                mutableLiveData.setValue(FlashMobCollectStatus.COLLECTED);
            }
            this.LIZ.LIZJ(FlashMobCollectStatus.COLLECTED);
            return;
        }
        MutableLiveData<FlashMobCollectStatus> mutableLiveData2 = this.LIZIZ;
        if (mutableLiveData2 != null) {
            mutableLiveData2.setValue(FlashMobCollectStatus.NOT_COLLECTED);
        }
        this.LIZ.LIZJ(FlashMobCollectStatus.NOT_COLLECTED);
    }

    public C1335400kkJ(C1335420kkL collectData, MutableLiveData mutableLiveData) {
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        this.LIZ = collectData;
        this.LIZIZ = mutableLiveData;
    }
}
