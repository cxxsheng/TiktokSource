package X;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdk.message.model.InteractEffectOpenDataMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QFB, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QFB extends C0QJM implements OnMessageListener, Observer<KVData> {
    @Override // X.C0QJM
    public final void Ig() {
    }

    @Override // X.C0QJM, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0QJM, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        this.dataCenter.observe("data_message_manager", this);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(MessageType.ANCHOR_INTERACT_EFFECT_OPEN_DATA_MESSAGE.getIntType(), this);
            ALogger.d("BroadcastIMMessageWidget", "remove message listener successful");
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (!this.isDestroyed && kVData != null && kVData.getKey().equals("data_message_manager")) {
            IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
            if (iMessageManager != null) {
                iMessageManager.addMessageListener(MessageType.ANCHOR_INTERACT_EFFECT_OPEN_DATA_MESSAGE.getIntType(), this);
                ALogger.d("BroadcastIMMessageWidget", "add interact effect message");
            } else {
                ALogger.d("BroadcastIMMessageWidget", "messageManager is null");
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage instanceof InteractEffectOpenDataMessage) {
            InteractEffectOpenDataMessage interactEffectOpenDataMessage = (InteractEffectOpenDataMessage) iMessage;
            if (!TextUtils.isEmpty(interactEffectOpenDataMessage.g) && interactEffectOpenDataMessage.a != 0) {
                List<String> list = LiveEffectContext.LJII;
                LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
                Sticker sticker = (Sticker) CollectionsKt___CollectionsKt.firstOrNull((List) C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().getCurrentSticker(C1431860nFt.LIZLLL));
                Sticker sticker2 = (Sticker) CollectionsKt___CollectionsKt.firstOrNull((List) C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().getCurrentSticker(C1431860nFt.LIZJ));
                if (sticker == null && (sticker = sticker2) == null) {
                    ALogger.i("BroadcastIMMessageWidget", "currentSticker&currentInteractSticker is null");
                    return;
                }
                if (!Intrinsics.areEqual(sticker.getEffectId(), String.valueOf(interactEffectOpenDataMessage.a))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("currentSticker not match message sticker,currentSticker is ");
                    sb.append(sticker.getEffectId());
                    sb.append(",message effect id is id:");
                    sb.append(interactEffectOpenDataMessage.a);
                    ALogger.i("BroadcastIMMessageWidget", StringBuilderCache.release(sb));
                    return;
                }
                C638600OuV c638600OuV = new C638600OuV(interactEffectOpenDataMessage.d, interactEffectOpenDataMessage.e, interactEffectOpenDataMessage.f, interactEffectOpenDataMessage.g);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("currentSticker broadcastMessage call onEffectMessage,msg:");
                sb2.append(GsonProtectorUtils.toJson(GsonHelper.get(), c638600OuV));
                ALogger.i("BroadcastIMMessageWidget", StringBuilderCache.release(sb2));
                C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().LLJILLL(c638600OuV, ILiveEffectComposerManager.EffectInstanceType.DEFAULT, "WebcastInteractEffectOpenDataMessage im message");
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("messageData is null or effect id is zero,effectId:");
            sb3.append(interactEffectOpenDataMessage.a);
            ALogger.i("BroadcastIMMessageWidget", StringBuilderCache.release(sb3));
        }
    }
}
