package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.liveinteract.voicechat.interactacting.InteractActingStatus;
import com.bytedance.android.live.liveinteract.voicechat.interactacting.InteractActingWidget$initDataContext$pair$1;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.message.model.LinkmicPlaymodeMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BU0, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BU0 extends MiddlewareRoomWidget implements OnMessageListener {
    public C293080BTz a;
    public final CompositeDisposable b = new CompositeDisposable();
    public IMessageManager c;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        IMessageManager iMessageManager = this.c;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.b.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        IMessageManager iMessageManager;
        IWRDSMessageManager iWRDSMessageManager;
        IWRDSMessageManager iWRDSMessageManager2;
        super.onCreate();
        Pair pairLIZ = C183P.LIZ(InteractActingWidget$initDataContext$pair$1.INSTANCE);
        C293080BTz c293080BTz = (C293080BTz) pairLIZ.getFirst();
        C183Q.LIZ(InterfaceC293070BTy.class, c293080BTz);
        Intrinsics.checkNotNullParameter(c293080BTz, "<set-?>");
        this.a = c293080BTz;
        this.b.add((Disposable) pairLIZ.getSecond());
        DataCenter dataCenter = this.dataCenter;
        IMessage newestWRDSMessage = null;
        if (dataCenter != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        } else {
            iMessageManager = null;
        }
        this.c = iMessageManager;
        if (iMessageManager instanceof IWRDSMessageManager) {
            iWRDSMessageManager = (IWRDSMessageManager) iMessageManager;
        } else {
            iWRDSMessageManager = null;
        }
        if (iWRDSMessageManager != null) {
            newestWRDSMessage = iWRDSMessageManager.getNewestWRDSMessage(MessageType.LINK_MIC_PLAYMODE.getIntType(), "InteractActingSubSyncKey");
        }
        Ig(newestWRDSMessage);
        IMessageManager iMessageManager2 = this.c;
        if ((iMessageManager2 instanceof IWRDSMessageManager) && (iWRDSMessageManager2 = (IWRDSMessageManager) iMessageManager2) != null) {
            iWRDSMessageManager2.addWRDSMessageListener(MessageType.LINK_MIC_PLAYMODE.getIntType(), this, "InteractActingSubSyncKey");
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Ig(iMessage);
    }

    public final void Ig(IMessage iMessage) {
        boolean z;
        if (iMessage instanceof LinkmicPlaymodeMessage) {
            LinkmicPlaymodeMessage linkmicPlaymodeMessage = (LinkmicPlaymodeMessage) iMessage;
            if (Intrinsics.areEqual(linkmicPlaymodeMessage.getWRDSSubKey(), "InteractActingSubSyncKey")) {
                C2531109pC interactActingMessage = linkmicPlaymodeMessage.getInteractActingMessage();
                if (interactActingMessage != null && interactActingMessage.c == InteractActingStatus.START.getValue()) {
                    z = true;
                } else {
                    z = false;
                }
                C293080BTz c293080BTz = null;
                if (z) {
                    C293080BTz c293080BTz2 = this.a;
                    if (c293080BTz2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                        c293080BTz2 = null;
                    }
                    InteractActingStatus value = c293080BTz2.Zk1().getValue();
                    InteractActingStatus interactActingStatus = InteractActingStatus.START;
                    if (value != interactActingStatus) {
                        System.currentTimeMillis();
                        C293080BTz c293080BTz3 = this.a;
                        if (c293080BTz3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                            c293080BTz3 = null;
                        }
                        ((InterfaceC1162304Zu) c293080BTz3.d.LIZ(c293080BTz3, C293080BTz.f[2])).setValue(Long.valueOf(System.currentTimeMillis()));
                    }
                    C293080BTz c293080BTz4 = this.a;
                    if (c293080BTz4 != null) {
                        c293080BTz = c293080BTz4;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                    }
                    c293080BTz.Zk1().setValue(interactActingStatus);
                    return;
                }
                C2531109pC interactActingMessage2 = linkmicPlaymodeMessage.getInteractActingMessage();
                if (interactActingMessage2 == null || interactActingMessage2.c != InteractActingStatus.END.getValue()) {
                    return;
                }
                C293080BTz c293080BTz5 = this.a;
                if (c293080BTz5 != null) {
                    c293080BTz = c293080BTz5;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                }
                c293080BTz.Zk1().setValue(InteractActingStatus.END);
            }
        }
    }
}
