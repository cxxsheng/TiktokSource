package com.bytedance.android.live.liveinteract.plantform.linksecurity.rts;

import X.C0C58;
import X.C0CBI;
import X.C1627510sLS;
import X.C183P;
import X.C183Q;
import X.C310010Bym;
import X.C315370CHs;
import X.C315380CHt;
import X.C315440CHz;
import X.InterfaceC1162704Zy;
import X.InterfaceC315430CHy;
import Y.AConsumerS94S0100000_6;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class RTSVoiceWidget extends MiddlewareRoomWidget {
    public final C0CBI a;
    public final ILinkUserInfoCenter<ILinkPlayerInfoBridge> b;
    public final InterfaceC315430CHy c;
    public final C315440CHz d = new C315440CHz();
    public final CompositeDisposable e = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.e.clear();
        this.d.LIZ.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1162704Zy interfaceC1162704Zy;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162704Zy interfaceC1162704Zy2;
        Observable observableOnValueChanged2;
        Disposable disposableSubscribe2;
        super.onCreate();
        C0CBI c0cbi = this.a;
        if (c0cbi != null) {
            c0cbi.LJJJLIIL(this.d);
        }
        Pair pairLIZ = C183P.LIZ(RTSVoiceWidget$onCreate$pair$1.INSTANCE);
        C183Q.LIZ(C315380CHt.class, (C1627510sLS) pairLIZ.getFirst());
        this.e.add((Disposable) pairLIZ.getSecond());
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter = this.b;
        if (iLinkUserInfoCenter != null) {
            iLinkUserInfoCenter.K(new C310010Bym<ILinkPlayerInfoBridge>() { // from class: X.0CHx
                @Override // X.C0CAI
                public final void LJIIJ(List<ILinkPlayerInfoBridge> list) {
                    this.a.Ig(list);
                }
            });
        }
        C315440CHz c315440CHz = this.d;
        Object listener = pairLIZ.getFirst();
        c315440CHz.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!c315440CHz.LIZ.contains(listener)) {
            c315440CHz.LIZ.add(listener);
        }
        C315380CHt.h.getClass();
        C315380CHt c315380CHtLIZ = C315370CHs.LIZ();
        if (c315380CHtLIZ != null && (interfaceC1162704Zy2 = (InterfaceC1162704Zy) c315380CHtLIZ.d.LIZ(c315380CHtLIZ, C315380CHt.i[1])) != null && (observableOnValueChanged2 = interfaceC1162704Zy2.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 295), 132))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.e);
        }
        C315380CHt c315380CHtLIZ2 = C315370CHs.LIZ();
        if (c315380CHtLIZ2 != null && (interfaceC1162704Zy = (InterfaceC1162704Zy) c315380CHtLIZ2.e.LIZ(c315380CHtLIZ2, C315380CHt.i[2])) != null && (observableOnValueChanged = interfaceC1162704Zy.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 296), 132))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.e);
        }
    }

    public final void Ig(List<? extends ILinkPlayerInfoBridge> list) {
        C0CBI c0cbi;
        if (list != null) {
            for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : list) {
                if (IsNotNullOrEmptyKt.isNotNullOrEmpty(iLinkPlayerInfoBridge.getMInteractIdStr()) && !Intrinsics.areEqual(iLinkPlayerInfoBridge.getMInteractIdStr(), C0C58.LJIIL().LJFF) && iLinkPlayerInfoBridge.getSilenceStatus() == 0 && (c0cbi = this.a) != null) {
                    String mInteractIdStr = iLinkPlayerInfoBridge.getMInteractIdStr();
                    if (mInteractIdStr == null) {
                        mInteractIdStr = "";
                    }
                    c0cbi.LLLLLLZZ(mInteractIdStr, false, "rts user list changed voice", false);
                }
            }
        }
    }

    public RTSVoiceWidget(C0CBI c0cbi, ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter, InterfaceC315430CHy interfaceC315430CHy) {
        this.a = c0cbi;
        this.b = iLinkUserInfoCenter;
        this.c = interfaceC315430CHy;
    }
}
