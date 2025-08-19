package com.bytedance.android.live.liveinteract.revenue.paid.widget;

import X.C0C62;
import X.C1627510sLS;
import X.C289910BHu;
import X.C294930BaS;
import X.C309360Bxj;
import X.C312290C5w;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702406ep;
import X.InterfaceC312270C5u;
import Y.AConsumerS94S0100000_6;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PaidLinkMicAudioWidget extends BasePaidLinkMicWidget {
    @Override // com.bytedance.android.live.liveinteract.revenue.paid.widget.BasePaidLinkMicWidget, X.AbstractC307930BvQ, X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.paid.widget.BasePaidLinkMicWidget, X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC312270C5u value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe;
        super.onCreate();
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJI(this).LJJ();
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS94S0100000_6((Function1) new AnonymousClass1(this), 168))) != null) {
            this.c.add(disposableSubscribe);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.paid.widget.BasePaidLinkMicWidget, X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1627510sLS roomContext = getRoomContext();
        if (roomContext != null && !roomContext.isCleared()) {
            C0C62 c0c62LJI = C309360Bxj.LJI(this);
            Intrinsics.checkNotNull(c0c62LJI);
            InterfaceC1162704Zy<List<ILinkmicInteractItem>> interfaceC1162704ZyLJII = c0c62LJI.LJII();
            if (interfaceC1162704ZyLJII != null) {
                interfaceC1162704ZyLJII.setValue(null);
            }
        }
    }

    /* renamed from: com.bytedance.android.live.liveinteract.revenue.paid.widget.PaidLinkMicAudioWidget$onCreate$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C312290C5w, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, PaidLinkMicAudioWidget.class, "uiLayoutChanged", "uiLayoutChanged(Lcom/bytedance/android/livesdk/chatroom/viewmodel/SwitchSceneEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C312290C5w c312290C5w) {
            invoke2(c312290C5w);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C312290C5w p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            BasePaidLinkMicWidget basePaidLinkMicWidget = (BasePaidLinkMicWidget) this.receiver;
            basePaidLinkMicWidget.getClass();
            basePaidLinkMicWidget.Kg(p0.LIZ, p0.LIZIZ);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.paid.widget.BasePaidLinkMicWidget
    public final void Jg(C294930BaS state) {
        Intrinsics.checkNotNullParameter(state, "state");
        super.Jg(state);
        if (state.LIZ) {
            PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.TALK_ROOOM_OPENED_PAID_LINKMIC;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        }
    }
}
