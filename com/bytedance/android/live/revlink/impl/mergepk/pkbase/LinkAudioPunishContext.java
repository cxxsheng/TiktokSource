package com.bytedance.android.live.revlink.impl.mergepk.pkbase;

import X.C0AHR;
import X.C1627510sLS;
import X.C2482709hO;
import X.C2482809hP;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641590siA;
import X.InterfaceC20901816k1;
import X.InterfaceC20970616v7;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.link.model.IAnchorLinkAudioPunishMessage;
import com.bytedance.android.livesdk.link.model.IAudioPunishInfo;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkAudioPunishMessageBridge;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class LinkAudioPunishContext extends C1627510sLS implements InterfaceC20970616v7 {
    public final InterfaceC20901816k1 b;
    public final InterfaceC1641590siA c;
    public final CompositeDisposable d;
    public final MutableLiveData<IAudioPunishInfo> e;

    @Override // X.InterfaceC20970616v7
    public final MutableLiveData getAudioPunishInfo() {
        return this.e;
    }

    @Override // X.InterfaceC20970616v7
    public final void reset() {
        this.e.postValue(null);
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.mergepk.pkbase.LinkAudioPunishContext$1, reason: invalid class name */
    /* loaded from: classes51.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, LinkAudioPunishContext.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            LinkAudioPunishContext linkAudioPunishContext = (LinkAudioPunishContext) this.receiver;
            linkAudioPunishContext.getClass();
            if (p0 instanceof IAnchorLinkAudioPunishMessageBridge) {
                linkAudioPunishContext.e.postValue(((IAnchorLinkAudioPunishMessage) ((FlexModel) p0).castTo(IAnchorLinkAudioPunishMessage.class)).getAudioPunishInfo());
            }
        }
    }

    public LinkAudioPunishContext(InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1641590siA interfaceC1641590siA) {
        Disposable disposableSubscribe;
        this.b = interfaceC20901816k1;
        this.c = interfaceC1641590siA;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.d = compositeDisposable;
        this.e = new MutableLiveData<>();
        if (interfaceC1641590siA != null) {
            C2482709hO c2482709hO = C2482709hO.LJFF;
            Lazy lazy = C2482809hP.LIZ;
            Intrinsics.checkNotNullParameter(c2482709hO, "<this>");
            Observable observableI91 = interfaceC1641590siA.i91((C0AHR) C2482809hP.LJIIZILJ.getValue(), false, null);
            if (observableI91 != null && (disposableSubscribe = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 580))) != null) {
                DisposableKt.bind(disposableSubscribe, compositeDisposable);
            }
        }
        DisposableKt.bind(Yk1().subscribe(new AActionS602S0100000_43(this, 31)), compositeDisposable);
    }
}
