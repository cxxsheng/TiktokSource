package com.bytedance.android.live.room.navi.tetris.desc;

import X.C06M3;
import X.C06XK;
import X.C06YB;
import X.C1616906Eq;
import X.C1619206Fn;
import X.C1699506eM;
import X.InterfaceC1162204Zt;
import X.InterfaceC2291911Egc;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class A11yInteractionShowDescriptor extends TetrisDescriptor<MiddlewareBaseLayerContext> {
    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
    public final Tetris LIZ() {
        return new A11yInteractionTetris();
    }

    public static final class A11yInteractionTetris extends Tetris implements Observer<KVData> {
        public Button p;
        public final CompositeDisposable o = new CompositeDisposable();
        public final C06M3 q = new InterfaceC2291911Egc() { // from class: X.06M3
            @Override // X.InterfaceC2291911Egc
            public final void onTouchExplorationStateChanged(boolean z) {
                this.a.LJJIZ(z);
            }
        };

        @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            super.onStateChanged(lifecycleOwner, event);
        }

        public final InterfaceC1162204Zt<Boolean> LJJJ() {
            C06XK c06xkProvideVSPlayerViewControlService;
            C06YB c06ybProvideContext;
            IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
            if (iVSPlayerService != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter())) != null && (c06ybProvideContext = c06xkProvideVSPlayerViewControlService.provideContext()) != null) {
                return c06ybProvideContext.cl1();
            }
            return null;
        }

        @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
        public final void onDestroy() {
            Context context;
            super.onDestroy();
            this.o.clear();
            if (LiveAccessibilityHelper.INSTANCE != null) {
                Button button = this.p;
                if (button != null) {
                    context = button.getContext();
                } else {
                    context = null;
                }
                LiveAccessibilityHelper.LJIIL(context, this.q);
            }
            DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
            if (dataCenter != null) {
                dataCenter.removeObserver("data_is_hiding_landscape_buttons", this);
            }
        }

        @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
        public final void LJJIJLIJ() {
            Observable<Boolean> observableOnValueChanged;
            Disposable disposableSubscribe;
            Context context;
            Context context2 = null;
            if (LiveAccessibilityHelper.INSTANCE != null) {
                Button button = this.p;
                if (button != null) {
                    context = button.getContext();
                } else {
                    context = null;
                }
                LiveAccessibilityHelper.LJ(context, this.q);
            }
            Button button2 = this.p;
            if (button2 != null) {
                context2 = button2.getContext();
            }
            LJJIZ(LiveAccessibilityHelper.LJIIIZ(context2));
            Intrinsics.checkNotNullParameter((MiddlewareBaseLayerContext) LJJIJIIJI(), "<this>");
            if (!C1616906Eq.LIZ(r1)) {
                DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
                if (dataCenter != null) {
                    dataCenter.observe("data_is_hiding_landscape_buttons", this);
                    return;
                }
                return;
            }
            MiddlewareRoomContext middlewareRoomContext = ((MiddlewareBaseLayerContext) LJJIJIIJI()).LJI;
            if (middlewareRoomContext == null) {
                return;
            }
            if (C1619206Fn.LJII((MiddlewareBaseLayerContext) LJJIJIIJI())) {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJJ = LJJJ();
                if (interfaceC1162204ZtLJJJ != null) {
                    LJJIL(interfaceC1162204ZtLJJJ.getValue().booleanValue());
                    RxUtilKt.LIZIZ(interfaceC1162204ZtLJJJ.onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 128), 59)), this.o);
                }
            } else {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNn1 = middlewareRoomContext.Nn1();
                if (interfaceC1162204ZtNn1 != null) {
                    LJJIL(interfaceC1162204ZtNn1.getValue().booleanValue());
                    RxUtilKt.LIZIZ(interfaceC1162204ZtNn1.onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 129), 59)), this.o);
                }
            }
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI = middlewareRoomContext.LJI();
            if (interfaceC1162204ZtLJI == null || (observableOnValueChanged = interfaceC1162204ZtLJI.onValueChanged()) == null || (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, middlewareRoomContext, 15), 59))) == null) {
                return;
            }
            RxUtilKt.LIZIZ(disposableSubscribe, this.o);
        }

        public final void LJJIL(boolean z) {
            String str;
            if (z) {
                str = "隐藏播控";
            } else {
                str = "展示播控";
            }
            if (LiveAccessibilityHelper.INSTANCE != null) {
                LiveAccessibilityHelper.LIZIZ(this.p, str, true);
            }
        }

        public final void LJJIZ(boolean z) {
            if (!z) {
                Button button = this.p;
                if (button != null) {
                    button.setVisibility(8);
                    return;
                }
                return;
            }
            Button button2 = this.p;
            if (button2 == null) {
                return;
            }
            button2.setVisibility(0);
        }

        @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
        public final View LJJIIZ(C1699506eM inflater) {
            Button button;
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d3dc8);
            if (viewLIZJ != null) {
                button = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.cdw);
            } else {
                button = null;
            }
            this.p = button;
            if (button != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS41S0100000_3(this, 87));
            }
            return viewLIZJ;
        }

        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            String key;
            KVData kVData = (KVData) obj;
            Object obj2 = null;
            if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 1883240861 && key.equals("data_is_hiding_landscape_buttons")) {
                if (kVData != null) {
                    Object data = kVData.getData();
                    if (data instanceof Boolean) {
                        obj2 = data;
                    }
                    if (Intrinsics.areEqual(obj2, Boolean.TRUE)) {
                        Button button = this.p;
                        if (button != null) {
                            ViewCompat.setImportantForAccessibility(button, 1);
                        }
                        if (LiveAccessibilityHelper.INSTANCE != null) {
                            LiveAccessibilityHelper.LIZIZ(this.p, "显示控件", true);
                            return;
                        }
                        return;
                    }
                }
                if (LiveAccessibilityHelper.INSTANCE == null) {
                    return;
                }
                LiveAccessibilityHelper.LJIIJJI(this.p);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        layerContext2.getElementList().getClass();
        return MiddlewareBaseLayerContext.MiddlewareElements.LJJIFFI;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (C1616906Eq.LIZ(layerContext2)) {
            return LayerIndex.INDEX_4;
        }
        return LayerIndex.INDEX_6;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return LJIJ(new ALambdaS887S0100000_3(layerContext2, 130));
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        MiddlewareRoomContext middlewareRoomContext;
        InterfaceC1162204Zt<Room> room;
        Room value;
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (C1619206Fn.LIZ(layerContext2)) {
            return false;
        }
        if (!(!C1616906Eq.LIZ(layerContext2))) {
            if (!C1616906Eq.LIZ(layerContext2) || (middlewareRoomContext = layerContext2.LJI) == null || (room = middlewareRoomContext.getRoom()) == null || (value = room.getValue()) == null) {
                return false;
            }
            StreamUrl streamUrl = value.getStreamUrl();
            if (streamUrl == null || streamUrl.streamOrientation != 2) {
                StreamUrlExtra streamUrlExtraSafely = value.getStreamUrlExtraSafely();
                if (streamUrlExtraSafely.getWidth() <= streamUrlExtraSafely.getHeight()) {
                    return false;
                }
            }
        }
        return true;
    }
}
