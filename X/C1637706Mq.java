package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.message.model.OChannelGrabMicShowMessage;
import com.bytedance.android.livesdk.microom.dialog.OChannelGrabMicShowDialog;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Mq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1637706Mq extends LiveRecyclableWidget implements OnMessageListener {
    public final CompositeDisposable a = new CompositeDisposable();
    public IMessageManager b;
    public OChannelGrabMicShowDialog c;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    static {
        Intrinsics.checkNotNullExpressionValue(C1637706Mq.class.getSimpleName(), "getSimpleName(...)");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.a.clear();
        IMessageManager iMessageManager = this.b;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        this.b = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.OFFICIAL_CHANNEL_GRAB_MIC_SHOW_MESSAGE.getIntType(), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        OChannelGrabMicShowMessage oChannelGrabMicShowMessage;
        if (iMessage != null && iMessage.getIntType() == MessageType.OFFICIAL_CHANNEL_GRAB_MIC_SHOW_MESSAGE.getIntType() && (iMessage instanceof OChannelGrabMicShowMessage) && (oChannelGrabMicShowMessage = (OChannelGrabMicShowMessage) iMessage) != null && this.context != null) {
            if (this.c == null) {
                Context context = this.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                OChannelGrabMicShowDialog oChannelGrabMicShowDialog = new OChannelGrabMicShowDialog(context, this.a);
                this.c = oChannelGrabMicShowDialog;
                oChannelGrabMicShowDialog.setCanceledOnTouchOutside(false);
            }
            OChannelGrabMicShowDialog oChannelGrabMicShowDialog2 = this.c;
            if (oChannelGrabMicShowDialog2 != null) {
                oChannelGrabMicShowDialog2.setOChannelGrabMicShowMessage(oChannelGrabMicShowMessage);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(oChannelGrabMicShowDialog2);
            }
        }
    }
}
