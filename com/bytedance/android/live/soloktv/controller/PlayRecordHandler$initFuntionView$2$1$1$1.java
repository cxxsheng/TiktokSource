package com.bytedance.android.live.soloktv.controller;

import X.AbstractC653280Pd5;
import X.C652510Pbq;
import X.C652600Pbz;
import X.C653220Pcz;
import X.C653240Pd1;
import X.C653580PdZ;
import X.C668970Q5s;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.soloktv.view.SegmentSelectResult;
import com.ss.bytedance.ies.audiorecord.api.BGMProgressListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS58S0200100_15;

/* loaded from: classes8.dex */
public final class PlayRecordHandler$initFuntionView$2$1$1$1 implements BGMProgressListener {
    public long LIZ;
    public final /* synthetic */ PlayRecordHandler LIZIZ;
    public final /* synthetic */ long LIZJ;

    @Override // com.ss.bytedance.ies.audiorecord.api.BGMProgressListener
    public final void onStart() {
        PlayRecordHandler playRecordHandler = this.LIZIZ;
        playRecordHandler.isStoped = false;
        playRecordHandler.onUpdateProgress(0.0f);
        Function1<Long, Unit> progressListener = this.LIZIZ.getProgressListener();
        if (progressListener != null) {
            progressListener.invoke(0L);
        }
    }

    @Override // com.ss.bytedance.ies.audiorecord.api.BGMProgressListener
    public final void onStop() {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS58S0200100_15(this.LIZIZ, this, this.LIZJ, 0));
    }

    @Override // com.ss.bytedance.ies.audiorecord.api.BGMProgressListener
    public final void onProgress(long j) {
        AbstractC653280Pd5 abstractC653280Pd5;
        this.LIZ = j;
        C653580PdZ.G.getClass();
        SegmentSelectResult segmentSelectResultBl1 = C652510Pbq.LIZ().bl1();
        if (segmentSelectResultBl1 == null || j > segmentSelectResultBl1.LIZLLL()) {
            PlayRecordHandler playRecordHandler = this.LIZIZ;
            playRecordHandler.onUpdateProgress(playRecordHandler.calculateProgress(j, this.LIZJ));
        }
        Function1<Long, Unit> progressListener = this.LIZIZ.getProgressListener();
        if (progressListener != null) {
            progressListener.invoke(Long.valueOf(j));
        }
        C653240Pd1 value = this.LIZIZ.getPageUiState().getValue();
        if (value != null) {
            abstractC653280Pd5 = value.LIZ;
        } else {
            abstractC653280Pd5 = null;
        }
        if ((abstractC653280Pd5 instanceof C653220Pcz) && segmentSelectResultBl1 != null && j > segmentSelectResultBl1.LIZIZ() + ((Number) C668970Q5s.LJIILLIIL.getValue(null, C668970Q5s.LIZ[15])).longValue()) {
            PlayRecordHandler playRecordHandler2 = this.LIZIZ;
            playRecordHandler2.isStoped = true;
            playRecordHandler2.sendAction(new C652600Pbz(true));
        }
    }

    public PlayRecordHandler$initFuntionView$2$1$1$1(PlayRecordHandler playRecordHandler, long j) {
        this.LIZIZ = playRecordHandler;
        this.LIZJ = j;
    }
}
