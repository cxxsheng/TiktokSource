package com.bytedance.android.livesdk.chatroom.previewtabrecom;

import X.C275970Aky;
import X.C918490Zts;
import X.C924990a4M;
import X.InterfaceC1616790s4A;
import Y.AConsumerS109S0100000_22;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.model.PreviewCardConditionRecord;
import com.bytedance.android.livesdk.chatroom.previewtabrecom.PreviewExitGuideCondition;
import com.bytedance.android.livesdk.chatroom.viewmodel.UserRoomActionContext;
import com.bytedance.android.livesdk.config.LIVE_CELL_CHANNEL_GUIDE_CONFIG;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreviewExitGuideCondition implements ByteXGenericLifecycleObserver {
    public static PreviewCardConditionRecord d;
    public final CompositeDisposable a;
    public Disposable b;
    public final long c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a.clear();
    }

    public PreviewExitGuideCondition(FragmentActivity fragmentActivity, Map<String, String> map) {
        String str;
        InterfaceC1616790s4A<Room> interfaceC1616790s4AZk1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        InterfaceC1616790s4A<Boolean> onDrawerOpen;
        PublishSubject publishSubjectOnEvent2;
        Disposable disposableSubscribe2;
        InterfaceC1616790s4A<Object> interfaceC1616790s4ABl1;
        PublishSubject publishSubjectOnEvent3;
        Disposable disposableSubscribe3;
        String str2;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.a = compositeDisposable;
        this.c = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        LIVE_CELL_CHANNEL_GUIDE_CONFIG live_cell_channel_guide_config = LIVE_CELL_CHANNEL_GUIDE_CONFIG.INSTANCE;
        this.c = live_cell_channel_guide_config.getValue().getStay_time() / 1000;
        d = C924990a4M.LIZIZ(Long.valueOf(C918490Zts.LJI((map == null || (str2 = map.get("room_id")) == null) ? "0L" : str2, 0L)));
        if (live_cell_channel_guide_config.getValue().getEnable() || live_cell_channel_guide_config.getValue().getNewWidgetEnable()) {
            String str3 = null;
            if (map != null) {
                str = map.get("enter_from_merge");
                str3 = map.get("enter_method");
            } else {
                str = null;
            }
            if (Intrinsics.areEqual("homepage_hot", str) && Intrinsics.areEqual("live_cell", str3) && d != null && fragmentActivity != null) {
                fragmentActivity.getLifecycle().addObserver(this);
                UserRoomActionContext.f.getClass();
                C275970Aky.LIZIZ(fragmentActivity);
                UserRoomActionContext userRoomActionContextLIZ = C275970Aky.LIZ();
                if (userRoomActionContextLIZ != null && (interfaceC1616790s4AZk1 = userRoomActionContextLIZ.Zk1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AZk1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 158), 59))) != null) {
                    compositeDisposable.add(disposableSubscribe);
                }
            }
        }
        if (!live_cell_channel_guide_config.getValue().LIZJ()) {
            UserRoomActionContext.f.getClass();
            UserRoomActionContext userRoomActionContextLIZ2 = C275970Aky.LIZ();
            if (userRoomActionContextLIZ2 != null && (interfaceC1616790s4ABl1 = userRoomActionContextLIZ2.bl1()) != null && (publishSubjectOnEvent3 = interfaceC1616790s4ABl1.onEvent()) != null && (disposableSubscribe3 = publishSubjectOnEvent3.subscribe((Consumer) new Consumer() { // from class: X.0a4g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    PreviewCardConditionRecord previewCardConditionRecord = PreviewExitGuideCondition.d;
                    if (previewCardConditionRecord != null) {
                        previewCardConditionRecord.LJFF = true;
                        if (previewCardConditionRecord != null && previewCardConditionRecord.getExitGuideOccupyStatus()) {
                            ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).sendExitGuideButtonEvent(false);
                            PreviewCardConditionRecord previewCardConditionRecord2 = PreviewExitGuideCondition.d;
                            if (previewCardConditionRecord2 != null) {
                                previewCardConditionRecord2.setExitGuideOccupyStatus(false);
                            }
                        }
                    }
                    ALogger.d("PreviewExitGuideCondition", "onSlide");
                }
            })) != null) {
                compositeDisposable.add(disposableSubscribe3);
            }
            UserRoomActionContext userRoomActionContextLIZ3 = C275970Aky.LIZ();
            if (userRoomActionContextLIZ3 != null && (onDrawerOpen = userRoomActionContextLIZ3.getOnDrawerOpen()) != null && (publishSubjectOnEvent2 = onDrawerOpen.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent2.subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(81), 59))) != null) {
                compositeDisposable.add(disposableSubscribe2);
            }
        }
    }
}
