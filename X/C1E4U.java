package X;

import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.bridge.method.audio.AsrStateChangeEvent;
import com.bytedance.android.live.browser.jsbridge.base.StartSpeechRecognitionResultModel;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1E4U, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E4U extends AbstractC1412180mk9<C1E4W, StartSpeechRecognitionResultModel> implements InterfaceC2279511E4c {
    public final JSBridgeManager a;

    public C1E4U(JSBridgeManager jSBridgeManager) {
        this.a = jSBridgeManager;
    }

    public C1E4U(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        JSBridgeManager jSBridgeManager = (JSBridgeManager) contextProviderFactory.provideInstance(JSBridgeManager.class);
        if (jSBridgeManager != null) {
            this.a = jSBridgeManager;
        }
    }

    @Override // X.InterfaceC2279511E4c
    public final void LIZIZ(boolean z) {
        StartSpeechRecognitionResultModel startSpeechRecognitionResultModel = new StartSpeechRecognitionResultModel();
        if (z) {
            startSpeechRecognitionResultModel.LIZ(StartSpeechRecognitionResultModel.Code.Success);
        } else {
            startSpeechRecognitionResultModel.LIZ(StartSpeechRecognitionResultModel.Code.Failed);
            startSpeechRecognitionResultModel.LIZIZ("ASR setup failed");
        }
        finishWithResult(startSpeechRecognitionResultModel);
    }

    public final void LJIIIIZZ(AsrStateChangeEvent.Type type, String str) throws JSONException {
        JSBridgeManager jSBridgeManager = this.a;
        if (jSBridgeManager != null) {
            AsrStateChangeEvent asrStateChangeEvent = new AsrStateChangeEvent();
            asrStateChangeEvent.LIZJ(type);
            asrStateChangeEvent.LIZIZ(str);
            jSBridgeManager.sendJSEvent("asrStateChange", asrStateChangeEvent.LIZLLL());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x009e, code lost:
    
        if (r1.intValue() <= 0) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.1E4K] */
    /* JADX WARN: Type inference failed for: r4v11, types: [X.1E4R] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.lang.Object r17, com.bytedance.ies.web.jsbridge2.CallContext r18) {
        /*
            Method dump skipped, instructions count: 811
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1E4U.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }
}
