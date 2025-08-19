package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.07GQ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07GQ extends LiveRecyclableWidget implements OnMessageListener {
    public IMessageManager a;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a164";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onClear() {
        super.onClear();
        this.a = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1633706Lc.LIZLLL(this);
        IMessageManager iMessageManager = this.a;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(MessageType.ANCHOR_GAME_STATE_MESSAGE.getIntType(), this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C1633706Lc.LIZJ(this);
        IMessageManager iMessageManager = this.a;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.ANCHOR_GAME_STATE_MESSAGE.getIntType(), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage message) {
        boolean z;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl1;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getIntType() == MessageType.ANCHOR_GAME_STATE_MESSAGE.getIntType()) {
            C2471409fZ c2471409fZ = (C2471409fZ) message;
            if (c2471409fZ.b == 1) {
                z = true;
            } else {
                z = false;
            }
            try {
                if (c2471409fZ.c != null && new JSONObject(c2471409fZ.c).optInt("game_kind", 0) == 6) {
                    ALogger.d("AnchorGameStateWidget", "不设置游戏状态");
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.anc59", "orec1gasta1me", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.d("AnchorGameStateWidget", e.getMessage());
            }
            ALogger.d("AnchorGameStateWidget", "设置游戏状态为" + z);
            InteractGameContext.o.getClass();
            InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
            if (interactGameContextLIZJ != null && (interfaceC1162204ZtGl1 = interactGameContextLIZJ.gl1()) != null) {
                interfaceC1162204ZtGl1.setValue(Boolean.valueOf(z));
            }
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_update_mini_game_conflict", Boolean.valueOf(z));
            }
        }
    }
}
