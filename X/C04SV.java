package X;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.minigame.SeiMessage;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.04SV, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04SV extends LiveRecyclableWidget implements Observer<KVData> {
    public TextView a;
    public final TransmitHandler b;
    public SeiMessage c;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4159;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    public C04SV() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "SeiMessageWidget_<init>_handler");
        this.b = transmitHandler;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewFindViewById = findViewById(R.id.xnn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.a = (TextView) viewFindViewById;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        TextView textView = this.a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageView");
            textView = null;
        }
        textView.setVisibility(8);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_sei_message", this);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        SeiMessage seiMessage;
        SeiMessage seiMessage2;
        String msg;
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null && !TextUtils.isEmpty(kVData.getKey()) && kVData.getData() != null && Intrinsics.areEqual(kVData.getKey(), "data_sei_message") && (seiMessage = (SeiMessage) kVData.getData()) != null) {
            String action = seiMessage.getAction();
            TextView textView = null;
            if (Intrinsics.areEqual(action, "action_show")) {
                TextView textView2 = this.a;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageView");
                    textView2 = null;
                }
                if (textView2.getVisibility() != 0 && (msg = seiMessage.getMsg()) != null && msg.length() != 0) {
                    TextView textView3 = this.a;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("messageView");
                        textView3 = null;
                    }
                    textView3.setVisibility(0);
                    TextView textView4 = this.a;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("messageView");
                    } else {
                        textView = textView4;
                    }
                    textView.setText(seiMessage.getMsg());
                    this.c = seiMessage;
                    this.b.postDelayed(new Runnable() { // from class: X.04SW
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            String idStr;
                            Room room;
                            TextView textView5 = this.a.a;
                            String string = null;
                            if (textView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("messageView");
                                textView5 = null;
                            }
                            if (textView5.getVisibility() == 0) {
                                TextView textView6 = this.a.a;
                                if (textView6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("messageView");
                                    textView6 = null;
                                }
                                textView6.setVisibility(8);
                                TextView textView7 = this.a.a;
                                if (textView7 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("messageView");
                                    textView7 = null;
                                }
                                textView7.setText("");
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("sei_event", "auto_hide");
                                DataCenter dataCenter = this.a.getDataCenter();
                                if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
                                    idStr = room.getIdStr();
                                } else {
                                    idStr = null;
                                }
                                jSONObject.put("room_id", idStr);
                                SeiMessage seiMessage3 = this.a.c;
                                if (seiMessage3 != null) {
                                    string = seiMessage3.toString();
                                }
                                jSONObject.put("sei_msg", string);
                                ALogger.d("livesdk_live_sei_msg", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            }
                        }
                    }, C04MB.LIZ.getValue().LIZ() * 1000);
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(action, "action_hide")) {
                return;
            }
            TextView textView5 = this.a;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageView");
                textView5 = null;
            }
            if (textView5.getVisibility() != 0 || (seiMessage2 = this.c) == null || seiMessage2.getType() != seiMessage.getType()) {
                return;
            }
            TextView textView6 = this.a;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageView");
                textView6 = null;
            }
            textView6.setVisibility(8);
            TextView textView7 = this.a;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageView");
            } else {
                textView = textView7;
            }
            textView.setText("");
        }
    }
}
