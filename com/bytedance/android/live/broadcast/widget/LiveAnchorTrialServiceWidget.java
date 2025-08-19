package com.bytedance.android.live.broadcast.widget;

import X.C04YG;
import X.C1637570sbg;
import X.C1902007Qh;
import X.C1920107Xg;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1920907Xo;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.viewmodel.AnchorStatusViewModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveAnchorTrialServiceWidget extends RoomRecyclableWidget {
    public final CompositeDisposable a = new CompositeDisposable();
    public Disposable b;
    public boolean c;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        CompositeDisposable compositeDisposable = this.a;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c = false;
    }

    public final void Ig() {
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1162204Zt<InterfaceC1920907Xo> interfaceC1162204ZtCl1;
        if (this.c) {
            return;
        }
        this.c = true;
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        RoomContext roomContext = getRoomContext();
        if (roomContext != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null && value.visibilityRange == 11) {
            AnchorStatusViewModel anchorStatusViewModelLIZ = C1902007Qh.LIZ(C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2));
            if (anchorStatusViewModelLIZ != null && (interfaceC1162204ZtCl1 = anchorStatusViewModelLIZ.cl1()) != null) {
                interfaceC1162204ZtCl1.setValue(new InterfaceC1920907Xo() { // from class: X.07Xf
                    public final int LIZIZ = 1;

                    @Override // X.InterfaceC1920907Xo
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final boolean LIZJ() {
                        return false;
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final int LJ() {
                        return 8;
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final int LJFF() {
                        return 8;
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final String LJI() {
                        return "#00FFFFFF";
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final int LJII() {
                        return 0;
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final int LJIIIIZZ() {
                        return 4;
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final int LJIIIZ() {
                        return 0;
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final int LJIIJ() {
                        return 8;
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final String LJIIL() {
                        return "";
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final int LJIILL() {
                        return 0;
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final int LJIILLIIL() {
                        return 0;
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final ImageModel LJIIZILJ() {
                        return null;
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final ImageModel LJIJ() {
                        return null;
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final String LJIJI() {
                        return "#80FFFFFF";
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final String getBgColor() {
                        return "#3d000000";
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final int getPriority() {
                        return 50;
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final String getSchema() {
                        return "sslocal://webcast_dispatch/AnchorPerfWidget/open";
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final String getTextColor() {
                        return "#ffffff";
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final void LIZLLL() {
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final int LJIIJJI() {
                        return this.LIZIZ;
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final int LIZ() {
                        InterfaceC1920907Xo.LIZ.getClass();
                        return 1;
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final Integer LJIILJJIL() {
                        return Integer.valueOf(R.drawable.__res_0x7f085fa5);
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final String getDescription() {
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118d5e);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        return strLJJIII;
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final Map<String, String> getLogParams() {
                        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("strategy_id", "client100"), TuplesKt.to("text_id", ProfileManager.VERSION), TuplesKt.to("suggest_key", "trial_normal"), TuplesKt.to("suggest_type", "default"));
                    }

                    @Override // X.InterfaceC1920907Xo
                    public final InterfaceC1920907Xo LJIILIIL(C06B8 event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (event instanceof C07XM) {
                            return ((C07XM) event).LIZJ(null);
                        }
                        C2400541IrR c2400541IrR = C2400541IrR.LIZ;
                        InterfaceC1920907Xo interfaceC1920907Xo = C2400541IrR.LIZIZ.get(event.getClass());
                        if (interfaceC1920907Xo == null) {
                            return new C1920107Xg();
                        }
                        return interfaceC1920907Xo;
                    }
                });
            }
            Observable<Long> observableTimer = Observable.timer(5L, TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(observableTimer.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 29), 20)), this.a);
        }
    }

    public final boolean Kg() {
        Integer num = (Integer) this.dataCenter.get("data_cmd_mic_status", (String) 0);
        Integer num2 = (Integer) this.dataCenter.get("data_cmd_temp_status", (String) 1);
        Integer num3 = (Integer) this.dataCenter.get("data_cmd_net_status", (String) 1);
        if (num.intValue() > 4 || num3 == null || num3.intValue() != 1 || num2 == null || num2.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static void Jg(Map map) {
        C2359291HGy.LIZLLL().sendLog("livesdk_mock_live_confirm_popup", map, Room.class, C274780Aj3.class);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBo1;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1162204Zt<InterfaceC1920907Xo> interfaceC1162204ZtCl1;
        RoomContext roomContext = getRoomContext();
        if (roomContext != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null && value.visibilityRange == 11) {
            AnchorStatusViewModel anchorStatusViewModelLIZ = C1902007Qh.LIZ(C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2));
            if (anchorStatusViewModelLIZ != null && (interfaceC1162204ZtCl1 = anchorStatusViewModelLIZ.cl1()) != null) {
                interfaceC1162204ZtCl1.setValue(new C1920107Xg());
            }
            TimeUnit timeUnit = TimeUnit.SECONDS;
            Observable<Long> observableTimer = Observable.timer(20L, timeUnit);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(observableTimer.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 32), 20)), this.a);
            RxUtilKt.LIZIZ(Observable.timer(60L, timeUnit).compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 33), 20)), this.a);
        }
        RoomContext roomContext2 = getRoomContext();
        if (roomContext2 != null && (interfaceC1162204ZtBo1 = roomContext2.Bo1()) != null && (observableOnValueChanged = interfaceC1162204ZtBo1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 34), 20))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.a);
        }
    }
}
