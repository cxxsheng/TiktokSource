package X;

import Y.AObjectS143S0100000_3;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Qx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC1648806Qx extends LiveRecyclableWidget {
    public final AObjectS143S0100000_3 a = new AObjectS143S0100000_3(this, 27);
    public C1873007Fd b;
    public Disposable c;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean Jg() {
        if (PadConfigUtils.LIZJ() && C1621630sBy.LJIJI() != null && C1621630sBy.LJIJI().getConfiguration() != null && C1621630sBy.LJIJI().getConfiguration().orientation == 2 && Intrinsics.areEqual(C1648906Qy.LIZ.getValue(), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        ILivePlayerClient currentClient;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        if (C1648706Qw.LIZ.getValue().booleanValue() && (currentClient = LivePlatformPlayerManager.getCurrentClient()) != null && (eventHub = currentClient.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null) {
            firstFrame.removeObserver(this.a);
        }
    }

    public final void Kg() {
        Room value;
        boolean z;
        RoomAuthStatus roomAuthStatus;
        RoomAuthStatus roomAuthStatus2;
        RoomAuthStatus roomAuthStatus3;
        RoomAuthStatus.RoomAuthSpecialStyle roomAuthSpecialStyle;
        RoomAuthStatus.Style style;
        InterfaceC1162204Zt<Room> room;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        boolean z2 = true;
        int i = 0;
        if (value != null && (roomAuthStatus2 = value.getRoomAuthStatus()) != null && roomAuthStatus2.castScreenExplicit == 2 && (roomAuthStatus3 = value.getRoomAuthStatus()) != null && (roomAuthSpecialStyle = roomAuthStatus3.roomAuthSpecialStyle) != null && (style = roomAuthSpecialStyle.castScreenAuth) != null && style.unableStyle == 1) {
            z = true;
        } else {
            z = false;
        }
        if (value != null && (roomAuthStatus = value.getRoomAuthStatus()) != null && roomAuthStatus.castScreenExplicit == 1) {
            z = true;
        }
        C1873007Fd c1873007Fd = this.b;
        if (c1873007Fd == null || !c1873007Fd.LIZ()) {
            z2 = z;
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            if (!z2) {
                i = 8;
            }
            viewGroup.setVisibility(i);
        }
    }

    public final boolean Ig() {
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNn1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if ((roomContextLIZLLL != null && (interfaceC1162204ZtNn1 = roomContextLIZLLL.Nn1()) != null && interfaceC1162204ZtNn1.getValue().booleanValue() && !VSMediaUIConfigHelper.LIZJ(this.dataCenter) && !roomContextLIZLLL.Go1()) || VSMediaUIConfigHelper.LIZJ(this.dataCenter) || (roomContextLIZLLL != null && roomContextLIZLLL.Go1() && LivePlatformPlayerManager.INSTANCE.isVideoHorizontal())) {
            C1641006Nx.h.getClass();
            C1641006Nx c1641006NxLIZ = C06HH.LIZ();
            if ((c1641006NxLIZ == null || (interfaceC1162204ZtZk1 = c1641006NxLIZ.Zk1()) == null || !interfaceC1162204ZtZk1.getValue().booleanValue()) && !Jg()) {
                if (!C1648706Qw.LIZ.getValue().booleanValue()) {
                    return true;
                }
                ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
                if (currentClient != null && (eventHub = currentClient.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null && Intrinsics.areEqual(firstFrame.getValue(), Boolean.TRUE)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        ILivePlayerClient currentClient;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        Object obj;
        Disposable disposableLJII;
        if (C07NN.LIZLLL(this.dataCenter).ch()) {
            C07GL c07gl = C07GC.B2;
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            c07gl.getClass();
            this.b = C07GL.LIZ(dataCenter).Rh0("room_auth_cast_screen_explicit");
            C929640aBr c929640aBr = C929640aBr.LIZIZ;
            Pair[] pairArr = new Pair[2];
            String str = "true";
            if (C07NN.LIZLLL(this.dataCenter).Hg(PaidSceneEnum.PAID_ROOM)) {
                obj = "true";
            } else {
                obj = "false";
            }
            pairArr[0] = TuplesKt.to("has_buy_ticket", obj);
            C1873007Fd c1873007Fd = this.b;
            if (c1873007Fd == null || !c1873007Fd.LIZ()) {
                str = "false";
            }
            pairArr[1] = TuplesKt.to("cast_screen_auth", str);
            c929640aBr.trace(IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_ROOM_AUTH_MONITOR, MapsKt__MapsKt.mutableMapOf(pairArr), new LinkedHashMap(), "IN_ROOM", "ALL");
            DataCenter dataCenter2 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            Property<C1873007Fd> propertyDB = C07GL.LIZ(dataCenter2).dB("room_auth_cast_screen");
            if (propertyDB != null) {
                disposableLJII = RxUtilKt.LJII(propertyDB, new ALambdaS887S0100000_3(this, 178));
            } else {
                disposableLJII = null;
            }
            this.c = disposableLJII;
            Kg();
        }
        if (C1648706Qw.LIZ.getValue().booleanValue() && (currentClient = LivePlatformPlayerManager.getCurrentClient()) != null && (eventHub = currentClient.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null) {
            firstFrame.observe(this, this.a);
        }
    }
}
