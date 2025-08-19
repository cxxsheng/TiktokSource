package X;

import Y.AOSubscribeS757S0100000_2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.06qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1776006qh extends LiveRecyclableWidget implements OnMessageListener {
    public Room a;
    public IMessageManager b;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1633706Lc.LIZLLL(this);
        this.a = null;
        IMessageManager iMessageManager = this.b;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C1633706Lc.LIZJ(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return;
        }
        this.a = (Room) dataCenter.get("data_room", (String) null);
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        this.b = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.CNY_REWARD_MESSAGE.getIntType(), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage message) throws JSONException {
        Room room;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(message, "message");
        if (!(message instanceof C1870707Eg) || (room = this.a) == null) {
            return;
        }
        C1870707Eg c1870707Eg = (C1870707Eg) message;
        C2572809vv c2572809vvLIZLLL = C2572909vw.LIZLLL(room.getId(), null, "", 10, c1870707Eg.a, "#FF004F", "1001", "");
        IMessageManager iMessageManager = this.b;
        if (iMessageManager != null) {
            iMessageManager.insertMessage(c2572809vvLIZLLL, true);
        }
        try {
            JSONObject jSONObjectPut = new JSONObject().put("banner_content", ((C1870707Eg) message).b);
            RxBus rxBusLIZJ = RxBus.LIZJ();
            Intrinsics.checkNotNull(jSONObjectPut);
            rxBusLIZJ.LIZ(new C1776106qi(jSONObjectPut));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.sta8.sta99", "ome", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        RxBus.LIZJ().LIZ(new C1480090oVg(1, 1));
        RxBus.LIZJ().LIZ(new C1480090oVg(2, 1));
        HashMap map = new HashMap();
        map.put("lucky_num", c1870707Eg.b);
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter != null) {
            Map<String, String> map2 = filter.getMap();
            if (map2 != null && (str3 = map2.get("enter_from_merge")) != null) {
                map.put("enter_from_merge", str3);
            }
            Map<String, String> map3 = filter.getMap();
            if (map3 != null && (str2 = map3.get("enter_method")) != null) {
                map.put("enter_method", str2);
            }
            Map<String, String> map4 = filter.getMap();
            if (map4 != null && (str = map4.get("action_type")) != null) {
                map.put("action_type", str);
            }
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_dur_task_finish_show", map, Room.class);
        C936910aNa.LJIIIIZZ("ttlive_cny_stay_time_task_message", 1, new JSONObject());
        Observable.create(new AOSubscribeS757S0100000_2(message, 1)).observeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe();
    }
}
