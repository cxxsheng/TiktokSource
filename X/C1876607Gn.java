package X;

import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.ISubscribe;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Gn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1876607Gn extends RoomRecyclableWidget implements Observer<KVData> {
    public Disposable a;
    public int b;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final Map<String, C2556109tE> Ig() {
        EpisodeExtraInfo episodeExtraInfo;
        Room room = getRoom();
        if (room != null && (episodeExtraInfo = room.episodeExtra) != null) {
            return episodeExtraInfo.getPrivilegeInfo();
        }
        return null;
    }

    public final Boolean Jg() {
        Room room = getRoom();
        if (room != null) {
            return Boolean.valueOf(C1884107Jk.LIZJ(room));
        }
        return null;
    }

    public final boolean Kg() {
        if (Ig() == null || !(!r0.isEmpty())) {
            return false;
        }
        return true;
    }

    public final Boolean Lg() {
        Room room = getRoom();
        if (room != null) {
            return Boolean.valueOf(room.isPaidRoom());
        }
        return null;
    }

    public final Room getRoom() {
        InterfaceC1162204Zt<Room> room;
        RoomContext dataContext = getDataContext();
        if (dataContext != null && (room = dataContext.getRoom()) != null) {
            return room.getValue();
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onClear() {
        uh("start onClear");
        super.onClear();
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        uh("start onUnload");
        this.dataCenter.removeObserver(this);
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a = null;
    }

    public final Boolean th() {
        Room room = getRoom();
        if (room != null) {
            return Boolean.valueOf(room.isPaidSubscribeRoom());
        }
        return null;
    }

    public final String vh() {
        Long lValueOf;
        ISubscribe iSubscribe;
        Room room = getRoom();
        if (room != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("logRoomPaidData: isPaidRoom=");
            sb.append(Lg());
            sb.append(", isPaidSubscribeRoom=");
            sb.append(th());
            sb.append(", isPaidCamera=");
            sb.append(Jg());
            sb.append(", isPaidPrivilege=");
            sb.append(Kg());
            sb.append(", canRoomChangePaidType=");
            User owner = room.getOwner();
            if (owner != null && (iSubscribe = owner.subscribe) != null) {
                lValueOf = Long.valueOf(iSubscribe.getOpen());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            return StringBuilderCache.release(sb);
        }
        return "room == null";
    }

    public final void wh() {
        String string;
        User owner;
        ISubscribe iSubscribe;
        int i = this.b;
        if (i != 2) {
            return;
        }
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("check_loop_count", String.valueOf(i));
        pairArr[1] = TuplesKt.to("is_paid_room", String.valueOf(Lg()));
        pairArr[2] = TuplesKt.to("isPaidSubscribeRoom", String.valueOf(Lg()));
        pairArr[3] = TuplesKt.to("isPaidCamera", String.valueOf(Jg()));
        pairArr[4] = TuplesKt.to("isPaidPrivilege", String.valueOf(Kg()));
        Room room = getRoom();
        if (room == null || (owner = room.getOwner()) == null || (iSubscribe = owner.subscribe) == null || (string = Long.valueOf(iSubscribe.getOpen()).toString()) == null) {
            string = "null";
        }
        pairArr[5] = TuplesKt.to("canRoomChangePaidType", string);
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_SCOPE_CHECK_ALL, new LinkedHashMap(), MapsKt__MapsKt.mutableMapOf(pairArr), null, null, 24, null);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        uh("onLoad");
        this.b = 0;
        this.dataCenter.observe("cmd_widget_loaded", this);
    }

    public final void uh(String str) {
        Long lValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidScopeCheckServiceWidget[");
        sb.append(hashCode());
        sb.append("](");
        Room room = getRoom();
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("){");
        sb.append(this.b);
        sb.append('}');
        ALogger.i(StringBuilderCache.release(sb), str);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Long lValueOf;
        InterfaceC1162304Zu interfaceC1162304Zu;
        PaidSceneState value;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == -1836833765 && key.equals("cmd_widget_loaded")) {
                uh("receive CMD_WIDGET_LOADED");
                Long lValueOf2 = null;
                if (getRoom() == null) {
                    uh("room null, skip startCheckPaidScope");
                } else {
                    Room room = getRoom();
                    if (room != null) {
                        if (!C07PC.LIZIZ(room)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("no need to check PaidScope, ");
                            sb.append(vh());
                            uh(StringBuilderCache.release(sb));
                        } else {
                            Disposable disposable = this.a;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                            this.a = null;
                            this.a = Observable.interval(0L, C04M9.LIZ.getValue().LIZIZ(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 947), 619));
                        }
                    }
                }
                if (getRoom() == null) {
                    uh("room null, skip startCheckPaidScope");
                    return;
                }
                if (!C07PC.LIZIZ(getRoom())) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("no need to check PaidScope, ");
                    sb2.append(vh());
                    uh(StringBuilderCache.release(sb2));
                    return;
                }
                InterfaceC1162204Zt<PaidSceneState> interfaceC1162204ZtNg = C07NN.LIZLLL(this.dataCenter).ng(PaidSceneEnum.PAID_PRIVILEGE_CAMERA);
                if (interfaceC1162204ZtNg != null && (value = interfaceC1162204ZtNg.getValue()) != null && value.hasBuyTicket()) {
                    return;
                }
                Boolean boolLg = Lg();
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(boolLg, bool) && !Kg() && !Intrinsics.areEqual(Jg(), bool) && !Intrinsics.areEqual(th(), bool)) {
                    return;
                }
                C1876507Gm c1876507GmLg = C07NN.LIZLLL(this.dataCenter).lg();
                if (c1876507GmLg != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1876507GmLg.c.LIZ(c1876507GmLg, C1876507Gm.d[0])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("PaidScopeCheckServiceWidget[");
                sb3.append(hashCode());
                sb3.append("](");
                Room room2 = getRoom();
                if (room2 != null) {
                    lValueOf = Long.valueOf(room2.getId());
                } else {
                    lValueOf = null;
                }
                sb3.append(lValueOf);
                sb3.append("){");
                sb3.append(this.b);
                sb3.append('}');
                ALogger.i(StringBuilderCache.release(sb3), "current room PaidCard load error");
                C929640aBr c929640aBr = C929640aBr.LIZIZ;
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("error_msg", "paidcard_load_error");
                Room room3 = getRoom();
                if (room3 != null) {
                    lValueOf2 = Long.valueOf(room3.getId());
                }
                pairArr[1] = TuplesKt.to("room_id", String.valueOf(lValueOf2));
                IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_CARD_CHECK_ERROR, MapsKt__MapsKt.mutableMapOf(pairArr), new LinkedHashMap(), null, null, 24, null);
            }
        }
    }

    public final void xh(String str, Map<String, String> map) {
        if (this.b != 2) {
            return;
        }
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_SCOPE_CHECK_ERROR, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("scope_error_type", str)), map, null, null, 24, null);
    }
}
