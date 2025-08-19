package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.effect.utils.VideoGiftLinkMonitor;
import com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidgetOrigin;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftEffectManager;
import com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage;
import com.bytedance.android.livesdk.message.model.IAssetMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1638930sds extends BaseVideoGiftWidgetOrigin {
    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidgetOrigin, com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget, X.AbstractC1639740sfB, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public AbstractC1638930sds() {
        this.b = "BaseVideoGiftWidgetNewQueue";
    }

    @Override // X.InterfaceC1638510sdC
    public final boolean Ba(NormalGiftMessage message) {
        Long lValueOf;
        Long lValueOf2;
        Intrinsics.checkNotNullParameter(message, "message");
        IBaseUser owner = null;
        if (GiftEffectManager.LIZIZ(null, message)) {
            String str = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onConsumeMessage: not consume,because of interceptGiftMsg ");
            sb.append(message);
            C1638910sdq.LIZJ(str, StringBuilderCache.release(sb));
            return false;
        }
        if (message instanceof NormalGiftMessage) {
            InterfaceC1638630sdO interfaceC1638630sdO = message.f6520t;
            if (interfaceC1638630sdO instanceof IGiftMessage) {
                IGiftMessage iGiftMessageLJIILLIIL = message.LJIILLIIL();
                if (iGiftMessageLJIILLIIL.getGift() != null) {
                    VideoGiftLinkMonitor.Event event = VideoGiftLinkMonitor.Event.consume_message;
                    long messageId = iGiftMessageLJIILLIIL.getMessageId();
                    long giftId = iGiftMessageLJIILLIIL.getGiftId();
                    IGift gift = iGiftMessageLJIILLIIL.getGift();
                    Intrinsics.checkNotNull(gift);
                    VideoGiftLinkMonitor.LIZ(event, messageId, giftId, gift.getPrimaryEffectId());
                }
                IRoom iRoom = this.d;
                if (iRoom != null) {
                    Intrinsics.checkNotNull(iRoom);
                    owner = iRoom.getOwner();
                }
                return Wh(C1638920sdr.LIZIZ(owner, message));
            }
            long jLongValue = 0;
            if (interfaceC1638630sdO instanceof IAssetMessage) {
                IAssetMessage iAssetMessageLJIILIIL = message.LJIILIIL();
                VideoGiftLinkMonitor.Event event2 = VideoGiftLinkMonitor.Event.consume_message;
                Intrinsics.checkNotNull(iAssetMessageLJIILIIL);
                Intrinsics.checkNotNullParameter(iAssetMessageLJIILIIL, "<this>");
                ICommonMessageData commonData = iAssetMessageLJIILIIL.getCommonData();
                if (commonData != null && (lValueOf2 = Long.valueOf(commonData.getMessageId())) != null) {
                    jLongValue = lValueOf2.longValue();
                }
                VideoGiftLinkMonitor.LIZ(event2, jLongValue, -1L, iAssetMessageLJIILIIL.getAssetId());
                return Wh(C1638920sdr.LIZLLL(iAssetMessageLJIILIIL));
            }
            if (message.LJIIL() != null) {
                IAssetEffectUtilMessage iAssetEffectUtilMessageLJIIL = message.LJIIL();
                VideoGiftLinkMonitor.Event event3 = VideoGiftLinkMonitor.Event.consume_message;
                Intrinsics.checkNotNull(iAssetEffectUtilMessageLJIIL);
                Intrinsics.checkNotNullParameter(iAssetEffectUtilMessageLJIIL, "<this>");
                ICommonMessageData commonData2 = iAssetEffectUtilMessageLJIIL.getCommonData();
                if (commonData2 != null && (lValueOf = Long.valueOf(commonData2.getMessageId())) != null) {
                    jLongValue = lValueOf.longValue();
                }
                VideoGiftLinkMonitor.LIZ(event3, jLongValue, -1L, iAssetEffectUtilMessageLJIIL.getAssetId());
                return Wh(C1638920sdr.LIZJ(iAssetEffectUtilMessageLJIIL));
            }
            String str2 = this.b;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[onConsumeMessage] ERROR!: message ignored..");
            sb2.append(message.getAssetId());
            C1638910sdq.LIZIZ(str2, StringBuilderCache.release(sb2));
            return false;
        }
        String str3 = this.b;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[onConsumeMessage] ERROR!:not an instanceof NormalGiftMessage , ignored..");
        sb3.append(message);
        C1638910sdq.LIZIZ(str3, StringBuilderCache.release(sb3));
        return false;
    }
}
