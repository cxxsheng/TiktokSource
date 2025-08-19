package X;

import Y.AConsumerS109S0100000_22;
import Y.AConsumerS4S0100100_22;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.app.dataholder.LongSparseLongArray;
import com.bytedance.android.livesdk.chatroom.event.ApmTraceEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.internal.subscribers.LambdaSubscriber;

/* renamed from: X.0a6T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C926300a6T extends LiveRecyclableWidget {
    public Room a;
    public String b;
    public String c;
    public String d;
    public C04MP e;
    public LambdaSubscriber f;
    public final CompositeDisposable g = new CompositeDisposable();
    public final LongSparseLongArray h = new LongSparseLongArray();
    public boolean i = false;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a125";
    }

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
        LambdaSubscriber lambdaSubscriber = this.f;
        if (lambdaSubscriber != null && !lambdaSubscriber.isDisposed()) {
            this.f.dispose();
        }
        CompositeDisposable compositeDisposable = this.g;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        LongSparseLongArray longSparseLongArray = this.h;
        if (longSparseLongArray != null) {
            longSparseLongArray.clear();
        }
    }

    public final void Ig() {
        Room room = this.a;
        if (room != null && room.getId() > 0 && ServiceManager.getService(IRoomModuleService.class) != null) {
            C921500Zyj value = C921510Zyk.LIZ.getValue();
            if (value != null && this.h != null && value.LIZIZ()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.h.get(this.a.getId()) < value.LIZ()) {
                    ALogger.i("UserPermissionCheckWidget", "intercept double check");
                    return;
                }
                this.h.put(this.a.getId(), jCurrentTimeMillis);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reEnter: ");
            sb.append(this.a.getId());
            Jg(StringBuilderCache.release(sb));
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Observable<C1430760nE7<Room, Extra>> observableEnterRoom = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getRoomManager().enterRoom(this.a.getId(), this.a.getRequestId(), this.b, this.c, this.d);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            ((InterfaceC918970Zue) observableEnterRoom.compose(new C945080aal()).as(autoDispose())).LIZJ(new AConsumerS4S0100100_22(jCurrentTimeMillis2, this, 0), new AConsumerS4S0100100_22(jCurrentTimeMillis2, this, 1));
        }
    }

    public void onEvent(C926310a6U c926310a6U) {
        Jg("pad_cast_login");
        Ig();
    }

    public final void Jg(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        RxBus.LIZJ().LIZ(new ApmTraceEvent("login", str));
        ALogger.d("UserPermissionCheckWidget", str);
    }

    public void onGlobalLoginEvent(C926320a6V c926320a6V) {
        Jg("global_login");
        if (!this.i && C1557705wa.LIZ.getValue().booleanValue()) {
            Jg("block_check_permission_when_re_enter");
        } else {
            Ig();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C1633706Lc.LIZJ(this);
        this.a = (Room) this.dataCenter.get("data_room");
        C04MP c04mp = (C04MP) this.dataCenter.get("data_room_logger");
        this.e = c04mp;
        if (c04mp != null) {
            this.b = c04mp.getEnterType();
            this.c = this.e.LJJIFFI();
            this.d = this.e.LJIIZILJ();
        }
        this.i = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin();
        this.f = (LambdaSubscriber) ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).LJII.LJJIJ(new AConsumerS109S0100000_22(this, 67));
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C926310a6U.class).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS109S0100000_22(this, 68));
        if (C921510Zyk.LIZ.getValue().LIZIZ()) {
            AConsumerS109S0100000_22 aConsumerS109S0100000_22 = new AConsumerS109S0100000_22(this, 69);
            CompositeDisposable compositeDisposable = this.g;
            if (compositeDisposable != null) {
                compositeDisposable.add(RxBus.LIZJ().LIZIZ(C926320a6V.class).subscribe(aConsumerS109S0100000_22));
            }
        }
        LongSparseLongArray longSparseLongArray = this.h;
        if (longSparseLongArray != null) {
            longSparseLongArray.clear();
        }
    }
}
