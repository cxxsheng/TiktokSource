package X;

import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05tW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1538705tW extends MiddlewareRoomWidget implements Observer<KVData> {
    public HandlerC1545905ug a;
    public final int b = 100;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        HandlerC1545905ug handlerC1545905ug = this.a;
        if (handlerC1545905ug != null) {
            QmiHandler.removeCallbacksAndMessages2(handlerC1545905ug, null);
        }
        this.a = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        C1633706Lc.LIZJ(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_sticker_is_selected", this);
        }
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.05ug
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                DataCenter dataCenter2;
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    int i = msg.what;
                    C1538705tW c1538705tW = this.r;
                    if (i == c1538705tW.b && (dataCenter2 = c1538705tW.dataCenter) != null) {
                        dataCenter2.lambda$put$1("data_has_sticker_effective", Boolean.TRUE);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "StickerCompositeWidget_onCreate");
        this.a = (HandlerC1545905ug) transmitHandler;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C1534805st c1534805st;
        KVData kVData = (KVData) obj;
        if (isViewValid()) {
            String key = null;
            if (kVData != null) {
                key = kVData.getKey();
            }
            if (!TextUtils.isEmpty(key) && kVData != null && kVData.getData() != null) {
                String key2 = kVData.getKey();
                if (key2.hashCode() == 2002249609 && key2.equals("cmd_sticker_is_selected") && (c1534805st = (C1534805st) kVData.getData()) != null && isViewValid()) {
                    HandlerC1545905ug handlerC1545905ug = this.a;
                    if (handlerC1545905ug != null) {
                        QmiHandler.removeMessages2(handlerC1545905ug, this.b);
                    }
                    Sticker sticker = c1534805st.LIZ;
                    if (sticker != null && !TextUtils.equals("", sticker.getRealId())) {
                        Message message = new Message();
                        message.obj = c1534805st.LIZ;
                        message.what = this.b;
                        HandlerC1545905ug handlerC1545905ug2 = this.a;
                        if (handlerC1545905ug2 != null) {
                            handlerC1545905ug2.sendMessageDelayed(message, C1540105tk.LIZ.getValue().longValue() * 1000);
                        }
                    }
                }
            }
        }
    }
}
