package X;

import Y.AConsumerS91S0100000_3;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05zV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1575805zV extends GestureWidget {
    public static final List<String> z = CollectionsKt__CollectionsKt.mutableListOf("homepage_follow", "homepage_follow_ecom", "homepage_ecom_follow");
    public Disposable y;

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        Disposable disposable;
        super.onDestroy();
        Disposable disposable2 = this.y;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.y) != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
    public final void Mh() {
        float fLIZLLL;
        View viewXh = xh();
        if (viewXh == null) {
            return;
        }
        float x = viewXh.getX();
        float width = viewXh.getWidth();
        C060E c060e = C1576505zc.LIZ;
        if (c060e.LIZIZ()) {
            fLIZLLL = c060e.LIZLLL();
        } else {
            fLIZLLL = 2.0f;
        }
        if (x >= width / fLIZLLL) {
            Yh(CameraPositionSearchWaitTime.DEFAULT, 0.0f);
        } else {
            Yh(-1.0f, 0.0f);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        RoomContext roomContextZh = zh();
        GestureDetectLayout gestureDetectLayout = this.d;
        if (roomContextZh != null && gestureDetectLayout != null) {
            if (!VrUtils.LJIILLIIL(this.dataCenter, true)) {
                ALogger.e("GestureDetectEvent", "registerGestureLayoutListener fail for not in vr landscape mode.");
                return;
            }
            this.y = roomContextZh.io1().onEvent().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 522), 302), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(368), 302));
            List<C1575905zW> list = roomContextZh.z9;
            roomContextZh.z9 = null;
            if (list == null) {
                return;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Zh(list.get(i));
            }
            return;
        }
        ALogger.e("GestureDetectEvent", "registerGestureLayoutListener fail for dataContext or mGestureDetectLayout is null.");
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
    public final void Rh(MotionEvent motionEvent) {
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        InterfaceC1549305vE interfaceC1549305vE;
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null && (interfaceC1549305vE = (InterfaceC1549305vE) interfaceC1572905z2LIZ.getAbility(InterfaceC1549305vE.class)) != null) {
            interfaceC1549305vE.tO();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
    public final boolean C8(MotionEvent e) {
        InterfaceC1573905zC interfaceC1573905zCLJIIIZ;
        InterfaceC1573905zC interfaceC1573905zCLJIIIZ2;
        Intrinsics.checkNotNullParameter(e, "e");
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1573905zCLJIIIZ = C1572805z1.LJIIIZ(componentContext)) != null && interfaceC1573905zCLJIIIZ.oB(e)) {
            ALogger.e("GestureWidget", "onDiggTap isMagicClick is true ");
            LayerContext componentContext2 = getComponentContext();
            if (componentContext2 != null && (interfaceC1573905zCLJIIIZ2 = C1572805z1.LJIIIZ(componentContext2)) != null) {
                interfaceC1573905zCLJIIIZ2.Ur0();
            }
            return false;
        }
        return super.C8(e);
    }

    public final void Zh(C1575905zW c1575905zW) {
        if (c1575905zW == null) {
            ALogger.e("GestureDetectEvent", "registerBehaviorEvents fail for null gestureDetectEvent.");
            return;
        }
        C06OH c06oh = c1575905zW.LIZIZ;
        GestureDetectLayout gestureDetectLayout = this.d;
        if (c06oh != null && gestureDetectLayout != null) {
            int i = c1575905zW.LIZ;
            if (i != 1) {
                if (i == 2) {
                    gestureDetectLayout.LIZLLL(c06oh);
                    return;
                }
                return;
            }
            gestureDetectLayout.LIZ(c06oh);
            return;
        }
        ALogger.e("GestureDetectEvent", "registerBehaviorEvents fail for null behavior or mGestureDetectLayout.");
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
    public final void th(float f, float f2) {
        InterfaceC1576105zY interfaceC1576105zYVh;
        if (f > 0.0f && (interfaceC1576105zYVh = vh()) != null) {
            interfaceC1576105zYVh.Wx0(f2);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
    public final boolean Qh(MotionEvent e, boolean z2) {
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        InterfaceC1549305vE interfaceC1549305vE;
        Intrinsics.checkNotNullParameter(e, "e");
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null && (interfaceC1549305vE = (InterfaceC1549305vE) interfaceC1572905z2LIZ.getAbility(InterfaceC1549305vE.class)) != null) {
            interfaceC1549305vE.pp0();
            return true;
        }
        return true;
    }

    public final boolean Yh(float f, float f2) {
        RoomContext roomContextZh;
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
        C078C value;
        View viewXh = xh();
        Room room = getRoom();
        RoomContext roomContextZh2 = zh();
        if (viewXh == null) {
            return false;
        }
        if (C1639130seC.LIZ(getContext())) {
            if (f >= 0.0f) {
            }
            return false;
        }
        if (f > 0.0f) {
            return false;
        }
        if (viewXh.getTranslationX() == 0.0f && C286110B3e.LIZIZ() && room != null && !room.isMediaRoom() && !isAnchor() && !room.withAggregateColumn) {
            InterfaceC1540405tn interfaceC1540405tn = this.a;
            if (interfaceC1540405tn != null) {
                interfaceC1540405tn.D70();
            }
            if (C285200Azr.LIZIZ(getRoom()) && ((!z.contains(C278020AoH.LJIILL().getReqFrom()) || ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) && viewXh.getTranslationX() == 0.0f && Math.abs(f) >= 100)) {
                Intrinsics.checkNotNull(roomContextZh2);
                if (!roomContextZh2.En1().getValue().booleanValue() && ((roomContextZh = zh()) == null || (interfaceC1162704ZyIl1 = roomContextZh.Il1()) == null || (value = interfaceC1162704ZyIl1.getValue()) == null || !value.f6(EXTERNAL_CONFIG_TYPE.Gesture, "leftScroll"))) {
                    Bundle bundle = new Bundle();
                    bundle.putString("pull_type", "draw");
                    RxBus.LIZJ().LIZ(new C1127404Mj("draw", null));
                    C1EL5.LIZLLL(uh(), true, bundle, this.dataCenter, false);
                    C276610Am0.LIZIZ();
                    return false;
                }
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
    public final boolean Nh(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z2;
        if (motionEvent != null && motionEvent2 != null) {
            float x = motionEvent2.getX() - motionEvent.getX();
            float y = motionEvent2.getY() - motionEvent.getY();
            float f3 = 100;
            if (Math.abs(x) >= f3 && Math.abs(f) >= f3) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (Math.abs(y) >= f3) {
                Math.abs(f2);
            }
            if (z2) {
                Yh(x, f);
            }
        }
        return false;
    }
}
