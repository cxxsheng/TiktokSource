package com.bytedance.android.livesdk.ktvimpl.base;

import X.C0PQ6;
import X.C0PQD;
import X.C0PRG;
import X.C311420C2n;
import X.C648770PQa;
import X.C936650aNA;
import android.os.SystemClock;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS58S0200100_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class KtvCoreController$bgmProgressListener$1 implements AudioEffectProcessor.CallbackV2 {
    public final /* synthetic */ KtvCoreController LIZ;

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor.Callback
    public final void stop() {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS846S0100000_15(this.LIZ, 268));
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor.Callback
    public final void start() {
        KtvCoreController ktvCoreController = this.LIZ;
        ktvCoreController.LJIJI = 0L;
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS540S0200000_15(ktvCoreController, this, 41));
    }

    public KtvCoreController$bgmProgressListener$1(KtvCoreController ktvCoreController) {
        this.LIZ = ktvCoreController;
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor.Callback
    public final void onProgress(long j) {
        C311420C2n.c.getClass();
        if (C648770PQa.LJI()) {
            return;
        }
        if (this.LIZ.LJII > 0) {
            if (SystemClock.elapsedRealtime() - this.LIZ.LJIJI < r2.LJII) {
                return;
            }
        }
        this.LIZ.LJIJI = SystemClock.elapsedRealtime();
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS58S0200100_15(this.LIZ, j, this, 1));
    }

    @Override // com.ss.avframework.livestreamv2.audioeffect.AudioEffectProcessor.CallbackV2
    public final void onError(final int i, final Exception exc) {
        final KtvCoreController ktvCoreController = this.LIZ;
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController$bgmProgressListener$1$onError$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                String message;
                KtvCoreController ktvCoreController2 = ktvCoreController;
                ktvCoreController2.LJIILLIIL = false;
                ktvCoreController2.LJIIIZ.onNext(new C0PQ6() { // from class: X.0PQ5
                });
                this.stop();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("livecore error");
                sb.append(", invoke class :");
                sb.append(KtvCoreController$bgmProgressListener$1.class.getSimpleName());
                ALogger.i("logKtvMainPath", StringBuilderCache.release(sb));
                KtvCoreController ktvCoreController3 = ktvCoreController;
                MusicPanel musicPanel = ktvCoreController3.LJIIIIZZ;
                if (musicPanel != null) {
                    int i2 = i;
                    Exception exc2 = exc;
                    C0PRG c0prg = C0PRG.LIZIZ;
                    String strName = ktvCoreController3.LJIJ.name();
                    c0prg.getClass();
                    C0PRG.LJJJJI(musicPanel, strName, i2, exc2);
                    if (exc2 == null || (message = exc2.getMessage()) == null) {
                        message = "setBgm error";
                    }
                    JSONObject jSONObject = new JSONObject();
                    C0PQD.LIZIZ(musicPanel, jSONObject);
                    jSONObject.put("track", musicPanel.getTrack());
                    C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.MusicPlayFlow, "setBgmError", i2, message, jSONObject, 64);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("error on ");
                    sb2.append(ktvCoreController3.LJIJ.name());
                    sb2.append(", status_code: ");
                    sb2.append(i2);
                    ALogger.e("KtvCoreController", StringBuilderCache.release(sb2), exc2);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
