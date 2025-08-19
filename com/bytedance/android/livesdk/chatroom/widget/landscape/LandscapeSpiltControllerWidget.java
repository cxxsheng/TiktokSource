package com.bytedance.android.livesdk.chatroom.widget.landscape;

import X.C04YG;
import X.C063J;
import X.C06OO;
import X.C06OV;
import X.C06OW;
import X.C06XK;
import X.C06YB;
import X.C07F3;
import X.C1633706Lc;
import X.C1634230sWI;
import X.C1646530sq8;
import X.C1713006gX;
import X.C1722006hz;
import X.InterfaceC1144304Sw;
import X.InterfaceC1162204Zt;
import X.InterfaceC1584170rDY;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LandscapeRootViewChangeManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.vr.VrMediaViewType;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LandscapeSpiltControllerWidget extends LiveRecyclableWidget implements Observer<KVData> {
    public final C06OO a;
    public final InterfaceC1144304Sw<LandscapeRootViewChangeManager> b;
    public Room c;
    public boolean d;
    public final Lazy e;
    public final CompositeDisposable f;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
    }

    public final boolean Ig() {
        boolean z = this.d;
        Room room = this.c;
        if (room == null) {
            Intrinsics.throwUninitializedPropertyAccessException("room");
            room = null;
        }
        return LandscapePublicScreenUtils.isSpiltMode(z, room);
    }

    public final boolean Jg() {
        if (C1713006gX.LIZLLL().LJ().isRecording() && C1713006gX.LIZLLL().LJ().LJ()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        View view;
        C1633706Lc.LIZLLL(this);
        View view2 = null;
        if (VrUtils.LJIILLIIL(this.dataCenter, true)) {
            Room room = this.c;
            if (room == null) {
                Intrinsics.throwUninitializedPropertyAccessException("room");
                room = null;
            }
            if (room.isMediaRoom()) {
                C06OO c06oo = this.a;
                if (c06oo != null) {
                    view = c06oo.LJIIIZ;
                } else {
                    view = null;
                }
                VrMediaViewType vrMediaViewType = VrMediaViewType.TOP;
                C06OW.LIZLLL(view, false, vrMediaViewType);
                C06OO c06oo2 = this.a;
                if (c06oo2 != null) {
                    view2 = c06oo2.LJIIJ;
                }
                C06OW.LIZLLL(view2, false, vrMediaViewType);
            }
        }
        this.f.clear();
    }

    public final void Lg() {
        FrameLayout frameLayout;
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEn1;
        C06OO c06oo = this.a;
        if (c06oo != null && (frameLayout = c06oo.LJFF) != null) {
            Room room = this.c;
            if (room == null) {
                Intrinsics.throwUninitializedPropertyAccessException("room");
                room = null;
            }
            RoomAuthStatus roomAuthStatus = room.getRoomAuthStatus();
            int i = 0;
            if ((roomAuthStatus != null && !roomAuthStatus.isEnableLandscapeChat()) || InterfaceC1584170rDY.LJI.LIZ().booleanValue() || Jg() || ((roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (interfaceC1162204ZtEn1 = roomContextLIZLLL.En1()) != null && interfaceC1162204ZtEn1.getValue().booleanValue())) {
                i = 8;
            }
            frameLayout.setVisibility(i);
        }
    }

    public final void onEvent(C063J c063j) {
        if (c063j == null) {
            return;
        }
        if (c063j.LIZ) {
            if (Ig()) {
                Kg(this, 8, false, false, false, 14);
            }
        } else {
            if (!Ig()) {
                return;
            }
            Kg(this, 0, false, false, false, 14);
            Lg();
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        String key2;
        int i;
        KVData kVData = (KVData) obj;
        if (isViewValid()) {
            Room room = null;
            if (kVData != null && (key = kVData.getKey()) != null && key.length() != 0 && kVData != null && (key2 = kVData.getKey()) != null) {
                int iHashCode = key2.hashCode();
                if (iHashCode != 966223177) {
                    if (iHashCode == 1871873441 && key2.equals("data_room_comment_status") && Ig()) {
                        Room room2 = this.c;
                        if (room2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("room");
                        } else {
                            room = room2;
                        }
                        if (LandscapePublicScreenUtils.isEnableLandscapeChat(room)) {
                            if (VrUtils.LJIIZILJ(this.dataCenter, true)) {
                                i = 8;
                            } else {
                                i = 0;
                            }
                            Kg(this, i, false, false, false, 12);
                            return;
                        }
                        Kg(this, 8, false, false, false, 12);
                        return;
                    }
                    return;
                }
                if (!key2.equals("cmd_start_replay")) {
                    return;
                }
                Kg(this, 8, false, false, false, 12);
            }
        }
    }

    public final void onEvent(C1722006hz event) {
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!VrUtils.LJIIZILJ(this.dataCenter, true) && !event.LIZ) {
            i = 0;
        } else {
            i = 8;
        }
        if (Ig()) {
            Kg(this, i, true, event.LIZLLL, false, 8);
            Lg();
        }
    }

    public final void onEvent(C06OV event) {
        View view;
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C1646530sq8.LIZ.getValue().LJ()) {
            if (event.LIZ) {
                i = 0;
            } else {
                i = 8;
            }
            Kg(this, i, true, event.LIZIZ, false, 8);
            return;
        }
        C06OO c06oo = this.a;
        if (c06oo == null || (view = c06oo.LIZJ) == null) {
            return;
        }
        if (event.LIZ) {
            UtilityKotlinExtentionsKt.LJIL(view);
        } else {
            UtilityKotlinExtentionsKt.LJIJJ(view);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Room room;
        boolean zBooleanValue;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEn1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        View view;
        View view2;
        boolean z;
        C06XK c06xkProvideVSPlayerViewControlService;
        C06YB c06ybProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        View view3;
        Boolean bool;
        C1633706Lc.LIZJ(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (room = (Room) dataCenter.get("data_room")) != null) {
            this.c = room;
            DataCenter dataCenter2 = this.dataCenter;
            int i = 0;
            if (dataCenter2 != null && (bool = (Boolean) dataCenter2.get("data_is_anchor")) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            this.d = zBooleanValue;
            if (VrUtils.LJIILLIIL(this.dataCenter, true)) {
                Room room2 = this.c;
                if (room2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("room");
                    room2 = null;
                }
                if (room2.isMediaRoom()) {
                    C06OO c06oo = this.a;
                    if (c06oo != null) {
                        view = c06oo.LJIIIZ;
                    } else {
                        view = null;
                    }
                    C06OW.LIZLLL(view, true, VrMediaViewType.TOP);
                    C06OO c06oo2 = this.a;
                    if (c06oo2 != null) {
                        view2 = c06oo2.LJIIJ;
                    } else {
                        view2 = null;
                    }
                    C06OW.LIZLLL(view2, true, VrMediaViewType.BOTTOM);
                    C06OO c06oo3 = this.a;
                    if (c06oo3 != null && (view3 = c06oo3.LJIIIZ) != null && view3.getVisibility() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C06OW.LIZ = z;
                    IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
                    if (iVSPlayerService != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.dataCenter)) != null && (c06ybProvideContext = c06xkProvideVSPlayerViewControlService.provideContext()) != null && (interfaceC1162204ZtCl1 = c06ybProvideContext.cl1()) != null) {
                        C06OW.LIZJ(interfaceC1162204ZtCl1.getValue().booleanValue());
                        RxUtilKt.LIZIZ(interfaceC1162204ZtCl1.onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(452), 478)), this.f);
                    }
                }
            }
            if (Ig()) {
                if (VrUtils.LJIIZILJ(this.dataCenter, true)) {
                    i = 8;
                }
                Kg(this, i, false, false, VrUtils.LJIIZILJ(this.dataCenter, true), 4);
                Lg();
            }
            registerRxBus(C1722006hz.class, new AConsumerS91S0100000_3(this, 475));
            registerRxBus(C06OV.class, new AConsumerS91S0100000_3(this, 476));
            registerRxBus(C063J.class, new AConsumerS91S0100000_3(this, 477));
            DataCenter dataCenter3 = this.dataCenter;
            if (dataCenter3 != null) {
                dataCenter3.lambda$put$1("data_is_hiding_landscape_buttons", Boolean.FALSE);
            }
            DataCenter dataCenter4 = this.dataCenter;
            if (dataCenter4 != null) {
                dataCenter4.observe("data_room_comment_status", this);
                dataCenter4.observe("cmd_start_replay", this);
            }
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1162204ZtEn1 = roomContextLIZLLL.En1()) != null && (observableOnValueChanged = interfaceC1162204ZtEn1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 729), 478))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.f);
            }
            C07F3.LIZLLL().LIZ.observe(this, new AObjectS143S0100000_3(this, 113));
        }
    }

    public final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }

    public LandscapeSpiltControllerWidget(C06OO c06oo, InterfaceC1144304Sw<LandscapeRootViewChangeManager> landscapeRootViewChangeManagerGetter) {
        Intrinsics.checkNotNullParameter(landscapeRootViewChangeManagerGetter, "landscapeRootViewChangeManagerGetter");
        this.a = c06oo;
        this.b = landscapeRootViewChangeManagerGetter;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(252));
        this.f = new CompositeDisposable();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void Kg(com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeSpiltControllerWidget r14, int r15, boolean r16, boolean r17, boolean r18, int r19) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeSpiltControllerWidget.Kg(com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeSpiltControllerWidget, int, boolean, boolean, boolean, int):void");
    }
}
