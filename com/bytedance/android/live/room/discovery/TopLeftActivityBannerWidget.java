package com.bytedance.android.live.room.discovery;

import X.AbstractC1816306xC;
import X.C0E5W;
import X.C1486590ogA;
import X.C1780506rQ;
import X.C2359291HGy;
import X.C274770Aj2;
import X.C274780Aj3;
import X.InterfaceC1684206bt;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.rowcontract.RowRecyclableWidget;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.LogValueMapUtil;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.RemoveStagingFlagLog;
import com.bytedance.android.livesdk.message.model.InRoomBannerMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class TopLeftActivityBannerWidget extends RowRecyclableWidget implements OnMessageListener, Observer<KVData> {
    public static final /* synthetic */ int f = 0;
    public C1486590ogA a;
    public LinearLayout b;
    public IMessageManager c;
    public Room d;
    public boolean e;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d43ac;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a129";
    }

    @Override // com.bytedance.android.live.rowcontract.RowRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        View viewLIZ;
        LinearLayout linearLayout;
        IMessageManager iMessageManager = this.c;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        C1486590ogA c1486590ogA = this.a;
        if (c1486590ogA != null && (viewLIZ = c1486590ogA.LIZ()) != null && (linearLayout = this.b) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(linearLayout, viewLIZ);
        }
        C1486590ogA c1486590ogA2 = this.a;
        if (c1486590ogA2 != null) {
            c1486590ogA2.release();
        }
        this.dataCenter.removeObserver(this);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final Animator startShowAnimation() {
        if (C1780506rQ.LIZ.getValue().booleanValue()) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 0.0f).setDuration(500L);
            Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 1.0f).setDuration(300L);
            Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(duration, duration2);
            animatorSet.start();
            return animatorSet;
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.b = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.yz3);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.mki)).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.eke).setVisibility(8);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -1357019912) {
                if (iHashCode != 1060055221 || !key.equals("data_keyboard_status")) {
                    return;
                }
            } else if (!key.equals("data_pre_show_keyboard")) {
                return;
            }
            if (!Intrinsics.areEqual(kVData.getKey(), "data_pre_show_keyboard")) {
                Boolean bool = (Boolean) kVData.getData();
                Intrinsics.checkNotNull(bool);
                if (bool.booleanValue()) {
                    this.contentView.setVisibility(8);
                } else {
                    this.contentView.setVisibility(0);
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        long roomId;
        InterfaceC918970Zue interfaceC918970Zue;
        this.d = (Room) this.dataCenter.get("data_room", (String) new Room());
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        this.e = DataCenterExtensionsKt.common(dataCenter).isAnchor();
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager");
        this.c = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.IN_ROOM_BANNER_MESSAGE.getIntType(), this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        dataCenter2.observe("data_pre_show_keyboard", this);
        dataCenter2.observe("data_xt_landscape_tab_change", this);
        dataCenter2.observe("data_keyboard_status", this);
        InterfaceC1684206bt interfaceC1684206bt = (InterfaceC1684206bt) this.dataCenter.get("data_in_room_banner_manager", (String) null);
        if (interfaceC1684206bt != null) {
            Room room = this.d;
            if (room != null) {
                roomId = room.getRoomId();
            } else {
                roomId = 0;
            }
            Observable observableLIZ = interfaceC1684206bt.LIZ(0, roomId);
            if (observableLIZ != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableLIZ.as(autoDispose())) != null) {
                interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 108), 52));
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        Object obj;
        Object obj2;
        String str;
        String string;
        String ownerUserIdString;
        String requestId;
        String log_pb;
        String str2;
        String str3;
        if (iMessage instanceof InRoomBannerMessage) {
            InRoomBannerMessage inRoomBannerMessage = (InRoomBannerMessage) iMessage;
            if (inRoomBannerMessage.getPosition() == 2) {
                String json = GsonProtectorUtils.toJson(C0E5W.LIZJ, (JsonElement) inRoomBannerMessage.getExtra());
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "refresh");
                jSONObject.put("data", json);
                JSONObject jSONObject2 = new JSONObject();
                ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                String str4 = "";
                if (!(filter instanceof C274770Aj2)) {
                    obj = "";
                    obj2 = "";
                } else {
                    AbstractC1816306xC abstractC1816306xC = (AbstractC1816306xC) filter;
                    if (!abstractC1816306xC.LIZ.containsKey("enter_from")) {
                        str2 = "";
                    } else {
                        str2 = abstractC1816306xC.LIZ.get("enter_from");
                    }
                    if (!abstractC1816306xC.LIZ.containsKey("source")) {
                        str3 = "";
                    } else {
                        str3 = abstractC1816306xC.LIZ.get("source");
                    }
                    HashMap map = new HashMap();
                    LogValueMapUtil.dataMapping(str2, str3, map);
                    obj = map.get("enter_from_merge");
                    obj2 = map.get("enter_method");
                }
                JSONObject jSONObjectPut = jSONObject2.put("enter_from_merge", obj).put("enter_method", obj2);
                if (this.e) {
                    str = "live_take_detail";
                } else {
                    str = "live_detail";
                }
                JSONObject jSONObjectPut2 = jSONObjectPut.put("event_page", str);
                Room room = this.d;
                if (room == null || (string = Long.valueOf(room.getId()).toString()) == null) {
                    string = "";
                }
                JSONObject jSONObjectPut3 = jSONObjectPut2.put("room_id", string);
                Room room2 = this.d;
                if (room2 == null || (ownerUserIdString = room2.getOwnerUserIdString()) == null) {
                    ownerUserIdString = "";
                }
                JSONObject jSONObjectPut4 = jSONObjectPut3.put("anchor_id", ownerUserIdString);
                Room room3 = this.d;
                if (room3 == null || (requestId = room3.getRequestId()) == null) {
                    requestId = "";
                }
                JSONObject jSONObjectPut5 = jSONObjectPut4.put("request_id", requestId);
                Room room4 = this.d;
                if (room4 != null && (log_pb = room4.getLog_pb()) != null) {
                    str4 = log_pb;
                }
                jSONObjectPut5.put("log_pb", str4);
                jSONObject.put("log", jSONObject2);
                C1486590ogA c1486590ogA = this.a;
                if (c1486590ogA != null) {
                    c1486590ogA.sendJsEvent("H5_roomStatusChange", jSONObject);
                }
            }
        }
    }

    public final void Ig(String str, String str2) {
        String str3;
        HashMap map = new HashMap();
        map.put("banner_id", str);
        map.put("request_page", "topleft");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Object[] objArr = new Object[3];
        objArr[0] = Room.class;
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_function";
        if (this.e) {
            str3 = "live_take_detail";
        } else {
            str3 = "live_detail";
        }
        c274780Aj3.LIZIZ = str3;
        objArr[1] = c274780Aj3;
        objArr[2] = new RemoveStagingFlagLog();
        iLiveLoggerLIZLLL.sendLog(str2, map, objArr);
    }
}
