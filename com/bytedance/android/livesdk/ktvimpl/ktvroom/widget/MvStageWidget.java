package com.bytedance.android.livesdk.ktvimpl.ktvroom.widget;

import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.C0PV5;
import X.C0PVZ;
import X.C1621630sBy;
import X.C269190Aa2;
import X.C269920AbD;
import X.C269950AbG;
import X.C648950PQs;
import X.C650040PUx;
import X.C668970Q5s;
import X.C909610ZfY;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import X.InterfaceC649440PSp;
import X.InterfaceC918970Zue;
import Y.AConsumerS102S0100000_15;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.frame.AbsKWidgetViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.previewsongs.KtvPreviewSongsViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class MvStageWidget extends KtvStageWidget {
    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvStageWidget, X.C0PX3, X.C0PR3, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0PX3
    public final AbsKWidgetViewModel Kg() {
        final KtvContext ktvContext = this.f;
        final C0PV5 c0pv5 = this.g;
        return new KtvRoomViewModel(ktvContext, c0pv5) { // from class: X.0PT1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(ktvContext, c0pv5);
                Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
                Intrinsics.checkNotNullParameter(c0pv5, "dataEntity");
            }
        };
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvStageWidget, X.InterfaceC649980PUr
    public final void Oe0() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MvStageWidget onBizEnterKtvRoom");
        sb.append(", invoke class :");
        sb.append(MvStageWidget.class.getSimpleName());
        ALogger.i("logKtvMainPath", StringBuilderCache.release(sb));
        TimonTransmit.android_view_View_post(this.contentView, new Runnable() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.MvStageWidget$onBizEnterRoom$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
                Observable<Boolean> observableOnValueChanged;
                InterfaceC918970Zue interfaceC918970Zue;
                InterfaceC1616790s4A<Boolean> interfaceC1616790s4ACl1;
                PublishSubject publishSubjectOnEvent;
                Disposable disposableSubscribe;
                Disposable disposableLl1;
                InterfaceC1162704Zy<KtvPreviewSongsViewModel> interfaceC1162704ZyDl1;
                KtvPreviewSongsViewModel value;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
                Observable<Boolean> observableOnValueChanged2;
                InterfaceC918970Zue interfaceC918970Zue2;
                NextLiveData<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> nextLiveData;
                MvStageWidget mvStageWidget = this.a;
                if (mvStageWidget.widgetCallback != null) {
                    try {
                        mvStageWidget.enableSubWidgetManager();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.w.MvStageWidget$onBizEnterRoom$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("KtvStageWidget", "enableSubWidgetManager fail");
                    }
                }
                MvStageWidget mvStageWidget2 = this.a;
                mvStageWidget2.r = Boolean.TRUE;
                WidgetManager widgetManager = mvStageWidget2.subWidgetManager;
                if (widgetManager != null) {
                    widgetManager.dataCenter = mvStageWidget2.g.getDataCenter();
                }
                MvStageWidget mvStageWidget3 = this.a;
                mvStageWidget3.f.o.observe(mvStageWidget3, mvStageWidget3.w);
                this.a.f.jl1().setValue(Integer.valueOf(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c3f)));
                KtvLoggerHelper.LJJL();
                KtvLoggerHelper.LJJJLL();
                MvStageWidget mvStageWidget4 = this.a;
                KtvRoomViewModel ktvRoomViewModel = (KtvRoomViewModel) mvStageWidget4.d;
                if (ktvRoomViewModel != null && (nextLiveData = ktvRoomViewModel.k) != null) {
                    nextLiveData.observe(mvStageWidget4, mvStageWidget4.A);
                }
                KtvMvControlAreaWidget ktvMvControlAreaWidget = this.a.i;
                if (ktvMvControlAreaWidget != null) {
                    C650040PUx.o.getClass();
                    C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
                    if (c650040PUxLIZ != null && (interfaceC1162704ZyDl1 = c650040PUxLIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null && (interfaceC1162204ZtBl1 = value.bl1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtBl1.onValueChanged()) != null && (interfaceC918970Zue2 = (InterfaceC918970Zue) observableOnValueChanged2.as(ktvMvControlAreaWidget.autoDispose())) != null) {
                        interfaceC918970Zue2.LIZ(new AConsumerS102S0100000_15((Function1) new KtvMvControlAreaWidget$onRoomContextInit$1(ktvMvControlAreaWidget), 280));
                    }
                    int i = C648950PQs.g;
                    C648950PQs c648950PQsLIZ = C269920AbD.LIZ();
                    if (c648950PQsLIZ != null && (disposableLl1 = c648950PQsLIZ.ll1(null, false, new AConsumerS102S0100000_15(ktvMvControlAreaWidget, 293))) != null) {
                        RxUtilKt.LIZIZ(disposableLl1, ktvMvControlAreaWidget.q);
                    }
                    C650040PUx c650040PUxLIZ2 = C269190Aa2.LIZ();
                    if (c650040PUxLIZ2 != null && (interfaceC1616790s4ACl1 = c650040PUxLIZ2.cl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ACl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(ktvMvControlAreaWidget, 630), 280))) != null) {
                        RxUtilKt.LIZIZ(disposableSubscribe, ktvMvControlAreaWidget.q);
                    }
                    ktvMvControlAreaWidget.xh(C269950AbG.LJ(ktvMvControlAreaWidget.b));
                    InterfaceC649440PSp interfaceC649440PSp = ktvMvControlAreaWidget.c;
                    if (interfaceC649440PSp != null) {
                        interfaceC649440PSp.LIZIZ(ktvMvControlAreaWidget.containerView, new KtvMvControlAreaWidget$onRoomContextInit$4(ktvMvControlAreaWidget));
                    }
                }
                KtvMvControlAreaWidget ktvMvControlAreaWidget2 = this.a.i;
                if (ktvMvControlAreaWidget2 != null) {
                    ktvMvControlAreaWidget2.uh(true);
                }
                C650040PUx.o.getClass();
                C650040PUx c650040PUxLIZ3 = C269190Aa2.LIZ();
                if (c650040PUxLIZ3 != null && (interfaceC1162204ZtHl1 = c650040PUxLIZ3.hl1()) != null && (observableOnValueChanged = interfaceC1162204ZtHl1.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(this.a.autoDispose())) != null) {
                    interfaceC918970Zue.LIZ(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this.a, 635), 286));
                }
            }
        });
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvStageWidget, X.InterfaceC649980PUr
    public final void sU0() {
        KtvMvControlAreaWidget ktvMvControlAreaWidget;
        NextLiveData<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> nextLiveData;
        KtvRoomViewModel ktvRoomViewModel = (KtvRoomViewModel) this.d;
        if (ktvRoomViewModel != null && (nextLiveData = ktvRoomViewModel.k) != null) {
            nextLiveData.observe(this, this.A);
        }
        this.r = Boolean.FALSE;
        if (C668970Q5s.LJIILJJIL() && (ktvMvControlAreaWidget = this.i) != null) {
            ktvMvControlAreaWidget.uh(false);
        }
        WidgetManager widgetManager = this.subWidgetManager;
        if (widgetManager != null) {
            widgetManager.dataCenter = null;
        }
        this.f.o.removeObserver(this.w);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MvStageWidget(KtvContext ktvContext, C0PV5 dataEntity) {
        super(ktvContext, dataEntity);
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        Intrinsics.checkNotNullParameter(dataEntity, "dataEntity");
        this.r = Boolean.FALSE;
    }
}
