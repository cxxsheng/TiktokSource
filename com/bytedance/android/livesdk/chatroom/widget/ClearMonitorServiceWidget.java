package com.bytedance.android.livesdk.chatroom.widget;

import X.C04YG;
import X.C06TI;
import X.C078C;
import X.C1683006bh;
import X.C1683106bi;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1551305vY;
import X.InterfaceC1682806bf;
import X.InterfaceC1683406bl;
import X.RunnableC1682406bb;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$GuideType;
import com.bytedance.android.livesdk.chatroom.widget.ClearMonitorServiceWidget;
import com.bytedance.android.livesdk.clearscreen.ClearGuideManager;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import com.bytedance.android.livesdk.utils.condition.base.Condition;
import com.bytedance.android.livesdk.utils.condition.base.ConditionConstant$ConditionRepo;
import com.bytedance.android.livesdk.utils.condition.base.ConditionConstant$ConditionType;
import com.bytedance.android.livesdk.utils.condition.base.ConditionConstant$Target;
import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ClearMonitorServiceWidget extends LiveRecyclableWidget {
    public final TransmitHandler a;
    public final long b;
    public RunnableC1682406bb c;
    public final CompositeDisposable d;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStart() {
        super.onStart();
        RunnableC1682406bb runnableC1682406bb = this.c;
        if (runnableC1682406bb != null) {
            this.a.postDelayed(runnableC1682406bb, this.b);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        super.onStop();
        RunnableC1682406bb runnableC1682406bb = this.c;
        if (runnableC1682406bb != null) {
            QmiHandler.removeCallbacks2(this.a, runnableC1682406bb);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        RunnableC1682406bb runnableC1682406bb = this.c;
        if (runnableC1682406bb != null) {
            QmiHandler.removeCallbacks2(this.a, runnableC1682406bb);
        }
        this.d.clear();
        ClearGuideManager.LIZ();
        ClearGuideManager.LIZLLL().clear();
        ClearGuideManager.LIZ = new InterfaceC1683406bl() { // from class: X.06bk
            @Override // X.InterfaceC1683406bl
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1683406bl
            public final boolean LIZIZ() {
                return false;
            }
        };
    }

    public ClearMonitorServiceWidget() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ClearMonitorServiceWidget_<init>_mMainHandler");
        this.a = transmitHandler;
        this.b = PageSessionHandleDelay.DEFAULT;
        this.d = new CompositeDisposable();
    }

    /* JADX WARN: Type inference failed for: r0v48, types: [X.06bb] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.060a] */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.060a] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1551305vY interfaceC1551305vY;
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
        C078C value;
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl12;
        C078C value2;
        if (CleanScreenABUtils.canShowClearGuide()) {
            C04YG c04yg = RoomContext.R9;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
            if (roomContextLIZLLL != null && (interfaceC1162704ZyIl12 = roomContextLIZLLL.Il1()) != null && (value2 = interfaceC1162704ZyIl12.getValue()) != null && value2.f6(EXTERNAL_CONFIG_TYPE.Gesture, "rightScroll")) {
                return;
            }
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
            if (roomContextLIZLLL2 != null && (interfaceC1162704ZyIl1 = roomContextLIZLLL2.Il1()) != null && (value = interfaceC1162704ZyIl1.getValue()) != null && value.f6(EXTERNAL_CONFIG_TYPE.Guide, "rightScrollGuide")) {
                return;
            }
            ALogger.d("CLEAR_GUIDE_TAG", "可以展示CLEAR_GUIDE");
            Lazy lazy = ClearScreenHelper.LIZ;
            if (ClearScreenHelper.LJ(this.dataCenter) && ClearScreenHelper.LJIIL(this.dataCenter) && ClearScreenHelper.LJIIJ().LJIIJJI() && C06TI.LIZ()) {
                RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
                if (roomContextLIZLLL3 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL3.i9.LIZ(roomContextLIZLLL3, RoomContext.S9[32])) != null && (interfaceC1551305vY = (InterfaceC1551305vY) interfaceC1162304Zu.getValue()) != null) {
                    Disposable disposableSubscribe = RxUtilKt.LJ(interfaceC1551305vY.LIZJ()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 691), 450));
                    if (disposableSubscribe != null) {
                        RxUtilKt.LIZIZ(disposableSubscribe, this.d);
                    }
                    if (!interfaceC1551305vY.LIZIZ()) {
                        interfaceC1551305vY.LIZ();
                        return;
                    }
                    return;
                }
                return;
            }
            InterfaceC1683406bl interfaceC1683406bl = ClearGuideManager.LIZ;
            final Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(context);
            sharedPrefHelperLIZIZ.LJFF(ClearGuideManager.LIZLLL, 0);
            sharedPrefHelperLIZIZ.LJFF(ClearGuideManager.LJ, 0);
            sharedPrefHelperLIZIZ.LJI(ClearGuideManager.LJFF, 0L);
            String str = ClearGuideManager.LIZJ;
            if (sharedPrefHelperLIZIZ.LJFF(str, 0) != 0 && !ClearScreenHelper.LJIIJJI().LIZJ()) {
                return;
            }
            if (sharedPrefHelperLIZIZ.LJFF(str, 0) == 0 || ClearScreenHelper.LJIIJJI().LIZJ()) {
                ConditionConstant$ConditionRepo conditionConstant$ConditionRepo = ConditionConstant$ConditionRepo.SHOW_CLEAR_GUIDE;
                ConditionConstant$Target conditionConstant$Target = ConditionConstant$Target.SHOW_CLEAR_GUIDE;
                final String str2 = "0";
                C1683006bh c1683006bh = new C1683006bh(conditionConstant$Target, new Runnable() { // from class: X.060a
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ClearScreenHelper.LJ(null)) {
                            RxBus.LIZJ().LIZ(new C06XB(ClearScreenConst$GuideType.SHOW_CLICK_CLEAR, str2));
                        } else {
                            RxBus.LIZJ().LIZ(new C06XB(ClearScreenConst$GuideType.SHOW_CLEAR, str2));
                        }
                    }
                });
                ClearGuideManager.LIZ = new InterfaceC1683406bl() { // from class: X.06bc
                    @Override // X.InterfaceC1683406bl
                    public final boolean LIZ() {
                        SharedPrefHelper sharedPrefHelperLIZIZ2 = SharedPrefHelper.LIZIZ(context);
                        InterfaceC1683406bl interfaceC1683406bl2 = ClearGuideManager.LIZ;
                        if (sharedPrefHelperLIZIZ2.LJFF(ClearGuideManager.LIZJ, 0) != 0) {
                            return false;
                        }
                        return true;
                    }

                    @Override // X.InterfaceC1683406bl
                    public final boolean LIZIZ() {
                        RoomContext roomContextLIZLLL4;
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
                        if (SharedPrefHelper.LIZIZ(context).LJFF(ClearGuideManager.LIZJ, 0) != 0 || ((roomContextLIZLLL4 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (interfaceC1162204ZtLJI = roomContextLIZLLL4.LJI()) != null && interfaceC1162204ZtLJI.getValue().booleanValue())) {
                            return false;
                        }
                        return true;
                    }
                };
                conditionConstant$ConditionRepo.getId();
                String description = conditionConstant$ConditionRepo.getDescription();
                Intrinsics.checkNotNullExpressionValue(description, "getDescription(...)");
                C1683106bi c1683106bi = new C1683106bi(description);
                InterfaceC1683406bl interfaceC1683406blLIZJ = ClearGuideManager.LIZJ();
                ConditionConstant$ConditionType conditionConstant$ConditionType = ConditionConstant$ConditionType.SHOW_COMMENT;
                final long jLIZ = ClearScreenHelper.LJIIJJI().LIZ();
                Condition condition = new Condition(conditionConstant$ConditionType, interfaceC1683406blLIZJ, new InterfaceC1682806bf() { // from class: X.06bg
                    @Override // X.InterfaceC1682806bf
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC1682806bf
                    public final long LIZJ(C1683206bj event, long j) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        return j + 1;
                    }

                    @Override // X.InterfaceC1682806bf
                    public final void reset() {
                    }

                    @Override // X.InterfaceC1682806bf
                    public final boolean LIZLLL(long j, HashMap childConditions) {
                        Intrinsics.checkNotNullParameter(childConditions, "childConditions");
                        if (j > jLIZ) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC1682806bf
                    public final long LIZ(C1683206bj event, long j, HashMap<ConditionConstant$ConditionType, Condition> childConditions) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        Intrinsics.checkNotNullParameter(childConditions, "childConditions");
                        return 0L;
                    }
                });
                InterfaceC1683406bl interfaceC1683406blLIZJ2 = ClearGuideManager.LIZJ();
                ConditionConstant$ConditionType conditionConstant$ConditionType2 = ConditionConstant$ConditionType.SHOW_GIFT_EFFECT;
                final long jLIZIZ = ClearScreenHelper.LJIIJJI().LIZIZ();
                Condition condition2 = new Condition(conditionConstant$ConditionType2, interfaceC1683406blLIZJ2, new InterfaceC1682806bf() { // from class: X.06bg
                    @Override // X.InterfaceC1682806bf
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC1682806bf
                    public final long LIZJ(C1683206bj event, long j) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        return j + 1;
                    }

                    @Override // X.InterfaceC1682806bf
                    public final void reset() {
                    }

                    @Override // X.InterfaceC1682806bf
                    public final boolean LIZLLL(long j, HashMap childConditions) {
                        Intrinsics.checkNotNullParameter(childConditions, "childConditions");
                        if (j > jLIZIZ) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC1682806bf
                    public final long LIZ(C1683206bj event, long j, HashMap<ConditionConstant$ConditionType, Condition> childConditions) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        Intrinsics.checkNotNullParameter(childConditions, "childConditions");
                        return 0L;
                    }
                });
                ((HashMap) c1683106bi.LIZ.getValue()).put(condition.LIZ, condition);
                ((HashMap) c1683106bi.LIZ.getValue()).put(condition2.LIZ, condition2);
                ((HashMap) c1683106bi.LIZIZ.getValue()).put(c1683006bh.LIZ, c1683006bh);
                final String str3 = ProfileManager.VERSION;
                C1683006bh c1683006bh2 = new C1683006bh(conditionConstant$Target, new Runnable() { // from class: X.060a
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (ClearScreenHelper.LJ(null)) {
                            RxBus.LIZJ().LIZ(new C06XB(ClearScreenConst$GuideType.SHOW_CLICK_CLEAR, str3));
                        } else {
                            RxBus.LIZJ().LIZ(new C06XB(ClearScreenConst$GuideType.SHOW_CLEAR, str3));
                        }
                    }
                });
                conditionConstant$ConditionRepo.getId();
                String description2 = conditionConstant$ConditionRepo.getDescription();
                Intrinsics.checkNotNullExpressionValue(description2, "getDescription(...)");
                C1683106bi c1683106bi2 = new C1683106bi(description2);
                InterfaceC1683406bl interfaceC1683406blLIZJ3 = ClearGuideManager.LIZJ();
                ConditionConstant$ConditionType conditionConstant$ConditionType3 = ConditionConstant$ConditionType.CLAER_GUIDE_TRIGGER_2;
                Condition condition3 = new Condition(conditionConstant$ConditionType3, interfaceC1683406blLIZJ3, new InterfaceC1682806bf() { // from class: X.06bd
                    @Override // X.InterfaceC1682806bf
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC1682806bf
                    public final boolean LIZLLL(long j, HashMap childConditions) {
                        Intrinsics.checkNotNullParameter(childConditions, "childConditions");
                        return j > 5;
                    }

                    @Override // X.InterfaceC1682806bf
                    public final void reset() {
                    }

                    @Override // X.InterfaceC1682806bf
                    public final long LIZJ(C1683206bj event, long j) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        return 0L;
                    }

                    @Override // X.InterfaceC1682806bf
                    public final long LIZ(C1683206bj event, long j, HashMap<ConditionConstant$ConditionType, Condition> childConditions) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        Intrinsics.checkNotNullParameter(childConditions, "childConditions");
                        long j2 = 0;
                        for (Condition condition4 : childConditions.values()) {
                            Intrinsics.checkNotNullExpressionValue(condition4, "next(...)");
                            j2 += condition4.LJ;
                        }
                        return j2;
                    }
                });
                ConditionConstant$ConditionType conditionConstant$ConditionType4 = ConditionConstant$ConditionType.SHOW_CARD;
                condition3.LIZ(conditionConstant$ConditionType4, ClearGuideManager.LIZIZ(ClearGuideManager.LIZJ(), conditionConstant$ConditionType4, conditionConstant$ConditionType3));
                ConditionConstant$ConditionType conditionConstant$ConditionType5 = ConditionConstant$ConditionType.SHOW_SALE;
                condition3.LIZ(conditionConstant$ConditionType5, ClearGuideManager.LIZIZ(ClearGuideManager.LIZJ(), conditionConstant$ConditionType5, conditionConstant$ConditionType3));
                ConditionConstant$ConditionType conditionConstant$ConditionType6 = ConditionConstant$ConditionType.SHOW_PIN_COMMENT;
                condition3.LIZ(conditionConstant$ConditionType6, ClearGuideManager.LIZIZ(ClearGuideManager.LIZJ(), conditionConstant$ConditionType6, conditionConstant$ConditionType3));
                ConditionConstant$ConditionType conditionConstant$ConditionType7 = ConditionConstant$ConditionType.SHOW_BUBBLE;
                condition3.LIZ(conditionConstant$ConditionType7, ClearGuideManager.LIZIZ(ClearGuideManager.LIZJ(), conditionConstant$ConditionType7, conditionConstant$ConditionType3));
                condition3.LIZ(conditionConstant$ConditionType2, ClearGuideManager.LIZIZ(ClearGuideManager.LIZJ(), conditionConstant$ConditionType2, conditionConstant$ConditionType3));
                ((HashMap) c1683106bi2.LIZ.getValue()).put(condition3.LIZ, condition3);
                ((HashMap) c1683106bi2.LIZIZ.getValue()).put(c1683006bh2.LIZ, c1683006bh2);
                ClearGuideManager.LIZLLL().add(c1683106bi);
                ClearGuideManager.LIZLLL().add(c1683106bi2);
            }
            this.c = new Runnable() { // from class: X.06bb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = ClearGuideManager.LIZLLL().iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    boolean z = false;
                    while (true) {
                        boolean z2 = true;
                        if (!it.hasNext()) {
                            break;
                        }
                        C1683106bi c1683106bi3 = (C1683106bi) it.next();
                        if (c1683106bi3 != null) {
                            for (Object obj : ((HashMap) c1683106bi3.LIZ.getValue()).values()) {
                                Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                                Condition condition4 = (Condition) obj;
                                if (!condition4.LIZJ.LIZLLL(condition4.LJ, (HashMap) condition4.LJFF.getValue())) {
                                    z2 = false;
                                    break;
                                }
                            }
                            ClearGuideManager.LIZ();
                            if (c1683106bi3 != null) {
                                for (Object obj2 : ((HashMap) c1683106bi3.LIZIZ.getValue()).values()) {
                                    Intrinsics.checkNotNullExpressionValue(obj2, "next(...)");
                                    Runnable runnable = ((C1683006bh) obj2).LIZIZ;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                            }
                        } else {
                            z2 = false;
                            break;
                            break;
                        }
                        z = z2;
                    }
                    Iterator it2 = ClearGuideManager.LIZLLL().iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        C1683106bi c1683106bi4 = (C1683106bi) it2.next();
                        if (c1683106bi4 != null) {
                            for (Object obj3 : ((HashMap) c1683106bi4.LIZ.getValue()).values()) {
                                Intrinsics.checkNotNullExpressionValue(obj3, "next(...)");
                                ((Condition) obj3).LIZJ();
                            }
                        }
                    }
                    if (z) {
                        ClearMonitorServiceWidget clearMonitorServiceWidget = this.a;
                        RunnableC1682406bb runnableC1682406bb = clearMonitorServiceWidget.c;
                        if (runnableC1682406bb != null) {
                            QmiHandler.removeCallbacks2(clearMonitorServiceWidget.a, runnableC1682406bb);
                            return;
                        }
                        return;
                    }
                    ClearMonitorServiceWidget clearMonitorServiceWidget2 = this.a;
                    clearMonitorServiceWidget2.a.postDelayed(this, clearMonitorServiceWidget2.b);
                }
            };
        }
    }
}
