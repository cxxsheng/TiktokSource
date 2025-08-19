package X;

import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge;
import com.bytedance.android.livesdk.message.model.IAnchorGuideInfo;
import com.bytedance.android.livesdk.message.model.IAnchorGuideInfoItem;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS111S0101000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;

/* renamed from: X.0CBK, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CBK extends C0CHR implements OnMessageListener {
    public final CompositeDisposable b = new CompositeDisposable();
    public boolean c = true;

    @Override // X.C0CHV
    public final void detach() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS890S0100000_6(this, 284));
        }
        this.b.clear();
    }

    public final void onMultiLinkAudioAnchorGuideAnimEvent() {
        C666540PyT.LIZ("AudioAnchorGuide", "onMultiLinkAudioAnchorGuideAnimEvent", false);
        LIZ().LJII(new C664600PvL(0, null));
    }

    @Override // X.C0CHV
    public final void LIZIZ() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS890S0100000_6(this, 283));
        }
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C314480CEh.class).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 285), 129));
        if (disposableSubscribe != null) {
            this.b.add(disposableSubscribe);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJFF(ILinkMicGuideMessageBridge iLinkMicGuideMessageBridge) {
        Integer num;
        IAnchorGuideInfo anchorGuideInfo;
        List<IAnchorGuideInfoItem> infoItems;
        if (!C0Q6X.LJIIIIZZ()) {
            return true;
        }
        if (LIZ().LJJLJ().size() >= iLinkMicGuideMessageBridge.getAudienceLimit()) {
            ALogger.e("VoiceAnchorGuideInfoHandler", "intercept guide since online count hits limit");
            return true;
        }
        if (!this.c) {
            ALogger.e("VoiceAnchorGuideInfoHandler", "intercept guide since message too often");
            return true;
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKa = C309360Bxj.LJFF().Ka();
        if (interfaceC1162204ZtKa != null && interfaceC1162204ZtKa.getValue().booleanValue()) {
            ALogger.e("VoiceAnchorGuideInfoHandler", "intercept guide since in ktv mode");
            return true;
        }
        Integer num2 = (Integer) C0C7H.LJIIJ().LIZIZ;
        if ((num2 != null && num2.intValue() == 1) || ((num = (Integer) C0C7H.LJIIJ().LIZIZ) != null && num.intValue() == 2)) {
            ALogger.e("VoiceAnchorGuideInfoHandler", "intercept guide since guest is not idle");
            return true;
        }
        IAnchorGuideInfo anchorGuideInfo2 = iLinkMicGuideMessageBridge.getAnchorGuideInfo();
        if (anchorGuideInfo2 != null && anchorGuideInfo2.getInfoItems() != null && (anchorGuideInfo = iLinkMicGuideMessageBridge.getAnchorGuideInfo()) != null && (infoItems = anchorGuideInfo.getInfoItems()) != null && infoItems.size() == 3) {
            return false;
        }
        ALogger.e("VoiceAnchorGuideInfoHandler", "intercept guide since message not complete");
        return true;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        int i;
        if (iMessage instanceof ILinkMicGuideMessageBridge) {
            ILinkMicGuideMessageBridge iLinkMicGuideMessageBridge = (ILinkMicGuideMessageBridge) iMessage;
            if (iLinkMicGuideMessageBridge.getGuidelineType() == 0) {
                C666540PyT.LIZ("AudioAnchorGuide", "receive ILinkMicGuideMessageBridge", false);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleAudioGuideLineMsg, intercept = ");
                sb.append(LJFF(iLinkMicGuideMessageBridge));
                sb.append(", audienceLimit = ");
                sb.append(iLinkMicGuideMessageBridge.getAudienceLimit());
                sb.append(", anchorGuideInfo = ");
                sb.append(iLinkMicGuideMessageBridge.getAnchorGuideInfo());
                C666540PyT.LIZ("AudioAnchorGuide", StringBuilderCache.release(sb), false);
                if (!LJFF(iLinkMicGuideMessageBridge)) {
                    int audienceLimit = iLinkMicGuideMessageBridge.getAudienceLimit();
                    IAnchorGuideInfo anchorGuideInfo = iLinkMicGuideMessageBridge.getAnchorGuideInfo();
                    if (anchorGuideInfo != null) {
                        if (C309430Bxq.LJJI()) {
                            i = C0Q6X.LIZ().LIZIZ;
                        } else {
                            i = C0Q6X.LIZ().LIZJ;
                        }
                        this.c = false;
                        this.b.add(Observable.timer(i, TimeUnit.SECONDS).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS111S0101000_6(i, this, 5), 129)));
                        LIZ().LJII(new C664600PvL(audienceLimit, anchorGuideInfo));
                    }
                }
            }
        }
    }
}
