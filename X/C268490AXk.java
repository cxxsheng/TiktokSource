package X;

import Y.ACListenerS41S0100000_3;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.ILiveMatrixEntranceChangeContent;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.rowcontract.RowRecyclableWidget;
import com.bytedance.android.livesdk.message.model.ILinkmicEcologyMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveMatrixData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0AXk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268490AXk extends RowRecyclableWidget implements OnMessageListener {
    public long a;
    public TextView b;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f1b;
    }

    @Override // com.bytedance.android.live.rowcontract.RowRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        TextView textView;
        View view = this.contentView;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o7__res_0x7f0a652a);
        } else {
            textView = null;
        }
        this.b = textView;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        long matrixId;
        boolean show;
        String matrixName;
        if (iMessage != null && (iMessage instanceof ILinkmicEcologyMessage)) {
            ILinkmicEcologyMessage iLinkmicEcologyMessage = (ILinkmicEcologyMessage) iMessage;
            ILiveMatrixEntranceChangeContent changeContent = iLinkmicEcologyMessage.getChangeContent();
            if (changeContent != null) {
                matrixId = changeContent.getMatrixId();
            } else {
                matrixId = 0;
            }
            this.a = matrixId;
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("live_matrix_id", Long.valueOf(matrixId));
            }
            ILiveMatrixEntranceChangeContent changeContent2 = iLinkmicEcologyMessage.getChangeContent();
            if (changeContent2 != null) {
                show = changeContent2.getShow();
            } else {
                show = false;
            }
            ILiveMatrixEntranceChangeContent changeContent3 = iLinkmicEcologyMessage.getChangeContent();
            if (changeContent3 != null) {
                matrixName = changeContent3.getMatrixName();
            } else {
                matrixName = null;
            }
            Ig(matrixName, show);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        IRoom value;
        long id;
        boolean z;
        ILiveMatrixData liveMatrixData;
        ILiveMatrixData liveMatrixData2;
        IMessageManager iMessageManager;
        DataCenter dataCenter = this.dataCenter;
        String name = null;
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager.addMessageListener(MessageType.LIVE_MATRIX_ENTRANCE_MESSAGE.getKey(), this);
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            IRoomOthersData others = value.getOthers();
            if (others != null && (liveMatrixData2 = others.getLiveMatrixData()) != null) {
                id = liveMatrixData2.getId();
            } else {
                id = 0;
            }
            this.a = id;
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null) {
                dataCenter2.lambda$put$1("live_matrix_id", Long.valueOf(id));
            }
            IRoomOthersData others2 = value.getOthers();
            if (others2 != null && (liveMatrixData = others2.getLiveMatrixData()) != null) {
                name = liveMatrixData.getName();
            }
            if (this.a != 0) {
                z = true;
            } else {
                z = false;
            }
            Ig(name, z);
        }
        View view = this.contentView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0100000_3(this, 462));
        }
    }

    public final void Ig(String str, boolean z) {
        if (z && ((Boolean) C0Q6W.LLZLLIL.getValue(null, C0Q6W.LIZ[225])).booleanValue()) {
            View view = this.contentView;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
            }
            TextView textView = this.b;
            if (textView != null) {
                if (str == null || StringsKt__StringsKt.isBlank(str)) {
                    str = "关联直播";
                }
                textView.setText(str);
                return;
            }
            return;
        }
        View view2 = this.contentView;
        if (view2 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(view2);
    }
}
