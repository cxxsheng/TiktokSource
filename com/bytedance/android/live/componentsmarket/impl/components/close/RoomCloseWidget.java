package com.bytedance.android.live.componentsmarket.impl.components.close;

import X.AnonymousClass0569;
import X.C04YG;
import X.C067R;
import X.C06EV;
import X.C06KL;
import X.C06KR;
import X.C06KT;
import X.C06KU;
import X.C1528505rs;
import X.C1539405td;
import X.C1559205wp;
import X.C1567205y7;
import X.C1618306Fe;
import X.C1621630sBy;
import X.C1635206Lr;
import X.C1699506eM;
import X.C1GQ6;
import X.InterfaceC1631406Kf;
import X.InterfaceC1702406ep;
import Y.ACListenerS17S0200000_3;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.live.componentsmarket.impl.components.close.RoomCloseWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.schedule.DelegateWidgetLoadTaskScheduler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

@PlayerViewControl(key = PlayerViewControl.KEY.MatchRoomCount, needDynamicControl = true, type = PlayerViewControl.Type.TOP)
/* loaded from: classes34.dex */
public final class RoomCloseWidget extends C06KT implements InterfaceC1631406Kf, AnonymousClass0569 {
    public Disposable s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5740t = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 27));

    @Override // X.C06KT
    public final ViewModel LJJJJIZL(FragmentActivity cxt) {
        Intrinsics.checkNotNullParameter(cxt, "cxt");
        return null;
    }

    @Override // X.C06KT
    public final C06KU LJJJJJL() {
        return null;
    }

    @Override // X.C06KT
    public final void LJJJJL() {
    }

    @Override // X.C06KT, com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AnonymousClass0569
    public final Set<C067R<?>> H2() {
        return SetsKt__SetsJVMKt.setOf(this.f5740t.getValue());
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C06EV.class, C1559205wp.class});
    }

    @Override // X.C06KT, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        DataCenter dataCenter;
        super.onDestroy();
        if (new SSettingKey<Boolean>() { // from class: X.06KO
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() && (dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter()) != null) {
            dataCenter.removeObserver("data_media_introduction_showing", this);
        }
        Disposable disposable = this.s;
        if (disposable != null) {
            disposable.dispose();
        }
        this.s = null;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.06Lr] */
    @Override // X.C06KT, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        long roomId;
        InterfaceC1702406ep<DelegateWidgetLoadTaskScheduler> interfaceC1702406epQn1;
        boolean zBooleanValue;
        Scheduler schedulerMainThread;
        Boolean bool;
        super.LJJIJLIJ();
        final C1567205y7 c1567205y7 = (C1567205y7) LJJIJIIJI();
        ?? r4 = new C1GQ6() { // from class: X.06Lr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String idStr;
                Object parent;
                String str;
                String idStr2;
                DataCenter dataCenter;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                Room room;
                Room room2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                String ownerUserIdString = null;
                if (C06KL.LIZJ(c1567205y7.getDataCenter())) {
                    ViewGroup viewGroupLJJJJI = this.LJJJJI();
                    if (viewGroupLJJJJI != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLJJJJI, R.id.mhd)) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: X.04kV
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ViewEventTracker.onViewClick(view);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view);
                                } else {
                                    OperateMonitor.onClick(view, ViewOnClickListenerC1228004kV.class.getName());
                                    LIZ(this, view);
                                }
                            }

                            public static void LIZ(ViewOnClickListenerC1228004kV viewOnClickListenerC1228004kV, View view) {
                                String simpleName;
                                viewOnClickListenerC1228004kV.getClass();
                                RxBus.LIZJ().LIZ(new Object() { // from class: X.04kW
                                });
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(viewOnClickListenerC1228004kV.toString());
                                        sb.append(',');
                                        if (view == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.com47.im.com7.clo51.RoomCloseWidget$initCloseLayout$task$1$run$1", "com_bytedance_android_live_componentsmarket_impl_components_close_RoomCloseWidget$initCloseLayout$task$1$run$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                    }
                    if (C06KL.LJ(c1567205y7.getDataCenter())) {
                        str = "2";
                    } else {
                        str = "3";
                    }
                    RoomCloseWidget roomCloseWidget = this;
                    roomCloseWidget.getClass();
                    Pair[] pairArr = new Pair[3];
                    pairArr[0] = TuplesKt.to("icon_location", str);
                    DataCenter dataCenter2 = ((MiddlewareBaseLayerContext) roomCloseWidget.LJJIJIIJI()).getDataCenter();
                    if (dataCenter2 != null && (room2 = DataCenterExtensionsKt.room(dataCenter2)) != null) {
                        idStr2 = room2.getIdStr();
                    } else {
                        idStr2 = null;
                    }
                    pairArr[1] = TuplesKt.to("room_id", String.valueOf(idStr2));
                    DataCenter dataCenter3 = ((MiddlewareBaseLayerContext) roomCloseWidget.LJJIJIIJI()).getDataCenter();
                    if (dataCenter3 != null && (room = DataCenterExtensionsKt.room(dataCenter3)) != null) {
                        ownerUserIdString = room.getOwnerUserIdString();
                    }
                    pairArr[2] = TuplesKt.to("anchor_id", String.valueOf(ownerUserIdString));
                    Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    ViewGroup viewGroupLJJJJI2 = roomCloseWidget.LJJJJI();
                    if (viewGroupLJJJJI2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLJJJJI2, R.id.cjj)) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS17S0200000_3(mapMutableMapOf, roomCloseWidget, 18));
                    }
                    C2359291HGy.LIZLLL().sendLog("livesdk_leave_icon_show", mapMutableMapOf, IRoom.class, C274780Aj3.class);
                    C1567205y7 c1567205y72 = c1567205y7;
                    if (c1567205y72 != null && (dataCenter = c1567205y72.getDataCenter()) != null) {
                        dataCenter.lambda$put$1("key_report_more_btn_click_location", str);
                    }
                } else if (this.LJJJJI() != null) {
                    ViewGroup viewGroupLJJJJI3 = this.LJJJJI();
                    if (viewGroupLJJJJI3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroupLJJJJI3, new ACListenerS41S0100000_3(c1567205y7, 35));
                    }
                    if (new SSettingKey<C1635506Lu>() { // from class: X.06Lt
                        {
                            new C1635506Lu();
                            new C1635506Lu();
                        }
                    }.getValue().LIZIZ()) {
                        RoomCloseWidget roomCloseWidget2 = this;
                        ViewGroup viewGroupLJJJJI4 = roomCloseWidget2.LJJJJI();
                        if (viewGroupLJJJJI4 != null) {
                            parent = viewGroupLJJJJI4.getParent();
                        } else {
                            parent = null;
                        }
                        View view = (View) parent;
                        if (view != null) {
                            final Rect rect = new Rect();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(roomCloseWidget2.LJJJJI(), rect);
                            rect.top -= LayoutParamExtensionsKt.LJII(roomCloseWidget2.LJJJJI());
                            rect.right += LayoutParamExtensionsKt.LJI(roomCloseWidget2.LJJJJI());
                            rect.left -= LayoutParamExtensionsKt.LJFF(roomCloseWidget2.LJJJJI());
                            if (LayoutParamExtensionsKt.LJ(roomCloseWidget2.LJJJJI()) == 0) {
                                rect.bottom += C1621630sBy.LIZJ(r12.getValue().LIZ());
                            } else {
                                rect.bottom += LayoutParamExtensionsKt.LJ(roomCloseWidget2.LJJJJI());
                            }
                            final ViewGroup viewGroupLJJJJI5 = roomCloseWidget2.LJJJJI();
                            view.setTouchDelegate(new TouchDelegate(rect, viewGroupLJJJJI5) { // from class: X.06Ls
                                @Override // android.view.TouchDelegate
                                public final boolean onTouchEvent(MotionEvent event) {
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    return super.onTouchEvent(event);
                                }
                            });
                        }
                    }
                    MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                    Pair[] pairArr2 = new Pair[3];
                    pairArr2[0] = TuplesKt.to("icon_location", ProfileManager.VERSION);
                    Room roomLJIJ = C1618306Fe.LJIJ(c1567205y7);
                    if (roomLJIJ != null) {
                        idStr = roomLJIJ.getIdStr();
                    } else {
                        idStr = null;
                    }
                    pairArr2[1] = TuplesKt.to("room_id", String.valueOf(idStr));
                    Room roomLJIJ2 = C1618306Fe.LJIJ(c1567205y7);
                    if (roomLJIJ2 != null) {
                        ownerUserIdString = roomLJIJ2.getOwnerUserIdString();
                    }
                    pairArr2[2] = TuplesKt.to("anchor_id", String.valueOf(ownerUserIdString));
                    middlewareLiveLoggerInst.sendLog("livesdk_leave_icon_show", MapsKt__MapsKt.mutableMapOf(pairArr2), IRoom.class, C274780Aj3.class);
                }
                LIZIZ(true);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("live_close_view");
            }
        };
        if (C1539405td.LIZ.getValue().booleanValue()) {
            ViewGroup viewGroupLJJJJI = LJJJJI();
            if (viewGroupLJJJJI != null) {
                UtilityKotlinExtentionsKt.LJIL(viewGroupLJJJJI);
            }
        } else {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = c1567205y7.getDataCenter();
            Room roomLJIJ = C1618306Fe.LJIJ(c1567205y7);
            if (roomLJIJ != null) {
                roomId = roomLJIJ.getRoomId();
            } else {
                roomId = 0;
            }
            c04yg.getClass();
            RoomContext roomContextLIZ = C04YG.LIZ(roomId, dataCenter);
            if (roomContextLIZ != null && (interfaceC1702406epQn1 = roomContextLIZ.qn1()) != null) {
                interfaceC1702406epQn1.LIZ(new ALambdaS476S0200000_3((C1635206Lr) r4, this, 5));
            }
        }
        LiveAccessibilityHelper.LIZIZ(LJJJJI(), C1621630sBy.LJJIII(R.string.__res_0x7f119f3d), true);
        DataCenter dataCenter2 = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        if (dataCenter2 != null) {
            dataCenter2.observe("data_media_introduction_showing", this);
        }
        if (new SSettingKey<Boolean>() { // from class: X.06KP
            {
                Boolean bool2 = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            DataCenter dataCenter3 = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
            if (dataCenter3 != null && (bool = (Boolean) dataCenter3.get("enable_rxjava_async", (String) Boolean.FALSE)) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C06KR.class);
            final ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(this, 55);
            Observable observableFilter = observableLIZIZ.filter(new Predicate(aLambdaS887S0100000_3) { // from class: X.06KN
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS887S0100000_3, "function");
                    this.a = aLambdaS887S0100000_3;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            });
            if (zBooleanValue) {
                schedulerMainThread = Schedulers.io();
            } else {
                schedulerMainThread = AndroidSchedulers.mainThread();
            }
            Disposable disposableSubscribe = observableFilter.subscribeOn(schedulerMainThread).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 56), 30));
            Disposable disposable = this.s;
            if (disposable != null) {
                disposable.dispose();
            }
            this.s = disposableSubscribe;
        }
    }

    @Override // X.C06KT, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((KVData) obj);
    }

    @Override // X.C06KT, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return super.LJJIIZ(inflater);
    }

    @Override // X.C06KT
    /* renamed from: LJJJJLL */
    public final void onChanged(KVData kVData) {
        String key;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 309908432 && key.equals("data_media_introduction_showing")) {
            Boolean bool = (Boolean) kVData.getData(Boolean.FALSE);
            if (bool != null && bool.booleanValue()) {
                ViewGroup viewGroupLJJJJI = LJJJJI();
                if (viewGroupLJJJJI != null) {
                    viewGroupLJJJJI.setImportantForAccessibility(4);
                    return;
                }
                return;
            }
            ViewGroup viewGroupLJJJJI2 = LJJJJI();
            if (viewGroupLJJJJI2 == null) {
                return;
            }
            viewGroupLJJJJI2.setImportantForAccessibility(0);
        }
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        int i;
        ViewGroup viewGroupLJJJJI;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1559205wp) {
            int i2 = ((C1559205wp) event).LIZ;
            ViewGroup viewGroupLJJJJI2 = LJJJJI();
            if (viewGroupLJJJJI2 != null) {
                viewGroupLJJJJI2.setTranslationY(i2);
                return;
            }
            return;
        }
        if (!(event instanceof C06EV)) {
            return;
        }
        C06EV c06ev = (C06EV) event;
        boolean z = c06ev.LIZ;
        boolean z2 = c06ev.LIZIZ;
        if (z) {
            i = 4;
        } else {
            i = 0;
        }
        if (z2 || (viewGroupLJJJJI = LJJJJI()) == null) {
            return;
        }
        viewGroupLJJJJI.setVisibility(i);
    }

    @Override // X.C06KT
    public final ConstraintLayout LJJJJJ(C1699506eM inflater) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (C06KL.LJ(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter())) {
            i = R.layout.__res_0x7f0d38e2;
        } else if (C06KL.LJFF(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter())) {
            i = R.layout.__res_0x7f0d3f98;
        } else {
            DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
            C06KL.LIZ.getClass();
            if (C06KL.LIZLLL(dataCenter) && C06KL.LIZ(dataCenter) == 3) {
                i = R.layout.__res_0x7f0d38e1;
            } else {
                i = R.layout.__res_0x7f0d38e0;
            }
        }
        View viewLIZJ = inflater.LIZJ(i);
        Intrinsics.checkNotNull(viewLIZJ, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        return (ConstraintLayout) viewLIZJ;
    }
}
