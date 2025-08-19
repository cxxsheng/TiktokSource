package X;

import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.bridge.method.audio.AsrState;
import com.bytedance.android.live.browser.jsbridge.base.StopSpeechRecognitionResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n08, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422090n08 extends AbstractC1412200mkB<C1422100n09, StopSpeechRecognitionResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        int iStop;
        C1E4V c1e4v;
        C1422100n09 params = (C1422100n09) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!Intrinsics.areEqual(params.LIZ(), Boolean.TRUE)) {
            if (context.getHybridView() != null && (c1e4v = C1E4V.o.get(context.getHybridView())) != null) {
                TransmitHandler transmitHandler = c1e4v.i;
                if (transmitHandler != null) {
                    transmitHandler.sendMessage(transmitHandler.obtainMessage(105));
                }
                C1E4V.LIZIZ("stopAsrAudio");
            }
            StopSpeechRecognitionResultModel stopSpeechRecognitionResultModel = new StopSpeechRecognitionResultModel();
            stopSpeechRecognitionResultModel.LIZ(StopSpeechRecognitionResultModel.Code.Success);
            finishWithResult(stopSpeechRecognitionResultModel);
            return;
        }
        if (C1422120n0B.LIZ != AsrState.STARTED) {
            iStop = 1;
        } else {
            iStop = ((InterfaceC1423270n22) Annie.LJIIIZ(InterfaceC1423270n22.class, "host")).stop();
            if (iStop == 0) {
                C1422120n0B.LIZ = AsrState.STOPPING;
                StopSpeechRecognitionResultModel stopSpeechRecognitionResultModel2 = new StopSpeechRecognitionResultModel();
                stopSpeechRecognitionResultModel2.LIZ(StopSpeechRecognitionResultModel.Code.Success);
                finishWithResult(stopSpeechRecognitionResultModel2);
                return;
            }
        }
        StopSpeechRecognitionResultModel stopSpeechRecognitionResultModel3 = new StopSpeechRecognitionResultModel();
        stopSpeechRecognitionResultModel3.LIZ(StopSpeechRecognitionResultModel.Code.Failed);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failed with code: ");
        sb.append(iStop);
        stopSpeechRecognitionResultModel3.LIZIZ(StringBuilderCache.release(sb));
        finishWithResult(stopSpeechRecognitionResultModel3);
    }
}
