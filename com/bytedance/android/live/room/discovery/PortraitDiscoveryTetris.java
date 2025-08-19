package com.bytedance.android.live.room.discovery;

import X.C06W6;
import X.C06WB;
import X.C1528505rs;
import X.C1567205y7;
import X.C1618106Fc;
import X.C1618306Fe;
import X.C1661306Vs;
import X.C1689906co;
import X.C1697906e6;
import X.C1871107Ek;
import X.C2584109xk;
import X.InterfaceC1631406Kf;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.message.ITogetherLiveAnchorChangeMessage;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LivePriorityTetris;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.HideShortTouchAreaEvent;
import com.bytedance.android.livesdk.config.LiveOnMeasureOptConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.common.jato.views.JatoOptFrameLayout;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PortraitDiscoveryTetris extends LivePriorityTetris<C1567205y7> implements Observer<KVData>, InterfaceC1631406Kf, OnMessageListener {
    public final LiveOnMeasureOptConfig A;
    public final CompositeDisposable B;
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 51));
    public Element<?> v;
    public Disposable w;
    public Element<?> x;
    public Element<?> y;
    public Element<?> z;

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.priority.PriorityTetris
    public final void LJJJJI() {
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LivePriorityTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.priority.PriorityTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsJVMKt.listOf(HideShortTouchAreaEvent.class);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.priority.PriorityTetris
    public final boolean LJJJIL() {
        return this.A.getRankOnMeasureOpt();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.priority.PriorityTetris
    public final int LJJJJ() {
        return (int) UtilityKotlinExtentionsKt.LJIIIZ(6.0f);
    }

    public final Room LJJJJLL() {
        return (Room) this.u.getValue();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.priority.PriorityTetris
    public final boolean LJJIZ() {
        Boolean value = C1618106Fc.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.priority.PriorityTetris
    public final boolean LJJJ() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.06W3
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.w;
        if (disposable != null) {
            disposable.dispose();
        }
        DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.B.clear();
    }

    public PortraitDiscoveryTetris() {
        LiveOnMeasureOptConfig value = LiveInfraSettingKeys.LIVE_ON_MEASURE_OPT_CONFIG.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.A = value;
        this.B = new CompositeDisposable();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.priority.PriorityTetris
    public final boolean LJJJI() {
        IMiddlewareMicRoomService iMiddlewareMicRoomService;
        if (!C1689906co.LIZ().booleanValue() || (iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class)) == null || !iMiddlewareMicRoomService.isMicRoom(LJJJJLL())) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.priority.PriorityTetris
    public final int LJJJJIZL() {
        IMiddlewareMicRoomService iMiddlewareMicRoomService;
        if (LJJIZ()) {
            return 3;
        }
        if (C1689906co.LIZ().booleanValue() && (iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class)) != null && iMiddlewareMicRoomService.isMicRoom(LJJJJLL())) {
            return 1;
        }
        return 2;
    }

    public final boolean LJJJJLI() {
        Room roomLJJJJLL;
        RoomAuthStatus roomAuthStatus;
        if (!new SSettingKey<Boolean>() { // from class: X.06W4
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() || (roomLJJJJLL = LJJJJLL()) == null || (((roomAuthStatus = roomLJJJJLL.getRoomAuthStatus()) != null && roomAuthStatus.verticalRank == 2) || roomLJJJJLL.isMediaRoom())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0420  */
    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ() {
        /*
            Method dump skipped, instructions count: 1088
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.discovery.PortraitDiscoveryTetris.LJJIJLIJ():void");
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        float f;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof HideShortTouchAreaEvent) {
            boolean shouldHideShortTouchAreaEvent = ((HideShortTouchAreaEvent) event).getShouldHideShortTouchAreaEvent();
            JatoOptFrameLayout jatoOptFrameLayout = this.q;
            if (jatoOptFrameLayout != null) {
                if (shouldHideShortTouchAreaEvent) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                jatoOptFrameLayout.setAlpha(f);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean zBooleanValue;
        int i;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -1741164106) {
                if (iHashCode != 560852175) {
                    if (iHashCode == 1060055221 && key.equals("data_keyboard_status")) {
                        Boolean bool = (Boolean) kVData.getData(Boolean.TRUE);
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = true;
                        }
                        View viewLJJIJIIJIL = LJJIJIIJIL();
                        if (zBooleanValue) {
                            i = 8;
                        } else {
                            i = 0;
                        }
                        viewLJJIJIIJIL.setVisibility(i);
                        return;
                    }
                    return;
                }
                if (!key.equals("data_union_room_change")) {
                    return;
                }
            } else if (!key.equals("data_user_in_room")) {
                return;
            }
            Boolean value = C1697906e6.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            LJJJJZ(value.booleanValue());
        }
    }

    public final void LJJJJL(boolean z) {
        IMicRoomService iMicRoomService;
        Room roomLJJJJLL;
        C06WB c06wb;
        Room roomLJJJJLL2;
        C06WB c06wb2;
        Class<? extends LiveRecyclableWidget> normalRoomMicListWidget;
        Element<?> element = this.x;
        if (element != null) {
            LJJIIZI(element);
            this.x = null;
        }
        Element<?> element2 = this.v;
        if (element2 != null) {
            C06W6 c06w6 = (C06W6) element2.LJFF(C06W6.class);
            if (c06w6 != null) {
                c06w6.Lb(LJJJJLL());
                return;
            }
            return;
        }
        if (!C1618306Fe.LJII((C1567205y7) LJJIJIIJI()) && (iMicRoomService = (IMicRoomService) ServiceManager.getService(IMicRoomService.class)) != null) {
            if ((!iMicRoomService.isMicRoom(LJJJJLL()) || C1618306Fe.LIZJ((C1567205y7) LJJIJIIJI())) && C1689906co.LIZ().booleanValue() && (roomLJJJJLL = LJJJJLL()) != null && (c06wb = roomLJJJJLL.officialChannelExtraInfo) != null && c06wb.LIZ > 0 && (roomLJJJJLL2 = LJJJJLL()) != null && (c06wb2 = roomLJJJJLL2.officialChannelExtraInfo) != null && c06wb2.LIZIZ != null && (normalRoomMicListWidget = iMicRoomService.getNormalRoomMicListWidget()) != null) {
                this.v = LivePriorityTetris.LJJJJJL(this, normalRoomMicListWidget, new C1661306Vs(950, "NormalRoomMicListWidget"), z, 8);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        IRoomOthersData roomOthers;
        if (iMessage instanceof C1871107Ek) {
            C1871107Ek c1871107Ek = (C1871107Ek) iMessage;
            String str = c1871107Ek.b;
            if (str != null && str.length() > 0) {
                Room roomLJJJJLL = LJJJJLL();
                if (roomLJJJJLL != null) {
                    C06WB c06wb = new C06WB();
                    c06wb.LIZIZ = c1871107Ek.b;
                    c06wb.LIZ = c1871107Ek.a;
                    roomLJJJJLL.officialChannelExtraInfo = c06wb;
                }
                Boolean value = C1697906e6.LIZ.getValue();
                Intrinsics.checkNotNull(value);
                LJJJJL(value.booleanValue());
                return;
            }
            return;
        }
        if (!(iMessage instanceof ITogetherLiveAnchorChangeMessage)) {
            return;
        }
        Room roomLJJJJLL2 = LJJJJLL();
        if (roomLJJJJLL2 != null && (roomOthers = roomLJJJJLL2.getRoomOthers()) != null) {
            if (roomOthers.getAnchorTogetherLive() == null) {
                roomOthers.setAnchorTogetherLive(new C2584109xk());
            }
            C2584109xk anchorTogetherLive = roomOthers.getAnchorTogetherLive();
            if (anchorTogetherLive != null) {
                ITogetherLiveAnchorChangeMessage iTogetherLiveAnchorChangeMessage = (ITogetherLiveAnchorChangeMessage) iMessage;
                anchorTogetherLive.b = iTogetherLiveAnchorChangeMessage.getLiveTogetherStatus();
                anchorTogetherLive.e = iTogetherLiveAnchorChangeMessage.getAvatarTitle();
                anchorTogetherLive.f = iTogetherLiveAnchorChangeMessage.getSchemaUrl();
                anchorTogetherLive.g = iTogetherLiveAnchorChangeMessage.getTogetherAnchor();
                anchorTogetherLive.c = iTogetherLiveAnchorChangeMessage.getEntranceScene();
            }
        }
        Boolean value2 = C1697906e6.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        LJJJJZ(value2.booleanValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZ(boolean r8) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.discovery.PortraitDiscoveryTetris.LJJJJZ(boolean):void");
    }
}
