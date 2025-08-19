package com.bytedance.android.live.profit.livepet.container;

import X.C07VH;
import X.C21064317Ok;
import X.C21223317um;
import X.C2481609hD;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.message.model.IGiftPlayEventMessage;
import com.bytedance.android.livesdk.message.model.IPetEffectInfo;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class LivePetMessageDispatcher implements C07VH {
    public final InterfaceC1642330sjM a;
    public final InterfaceC1641580si9 b;
    public final CompositeDisposable c;
    public final C21064317Ok<IPetEffectInfo> d;

    @Override // X.C07VH
    public final void onStop() {
        this.d.LIZIZ.clear();
        this.c.dispose();
    }

    @Override // X.C07VH
    public final void onStart() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomId = ");
        sb.append(this.a.k6().getId());
        C21223317um.LIZ("LivePet/MessageDispatcher", StringBuilderCache.release(sb));
        InterfaceC1641580si9 interfaceC1641580si9 = this.b;
        C2481609hD.LIZIZ.getClass();
        RxUtilKt.LIZIZ(interfaceC1641580si9.i91(C2481609hD.LJJJJLL, false, null).subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 117)), this.c);
    }

    /* renamed from: com.bytedance.android.live.profit.livepet.container.LivePetMessageDispatcher$onStart$1, reason: invalid class name */
    /* loaded from: classes51.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<IGiftPlayEventMessage, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, LivePetMessageDispatcher.class, "onMessage", "onMessage(Lcom/bytedance/android/livesdk/message/model/IGiftPlayEventMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IGiftPlayEventMessage iGiftPlayEventMessage) {
            invoke2(iGiftPlayEventMessage);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(IGiftPlayEventMessage p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            LivePetMessageDispatcher livePetMessageDispatcher = (LivePetMessageDispatcher) this.receiver;
            livePetMessageDispatcher.getClass();
            if (p0.getBizType() == 1) {
                Iterator<T> it = p0.getPetEffectInfo().iterator();
                while (it.hasNext()) {
                    livePetMessageDispatcher.LIZ((IPetEffectInfo) it.next(), "IM");
                }
            }
        }
    }

    public LivePetMessageDispatcher(InterfaceC1642330sjM roomDataService, InterfaceC1641580si9 roomMessageService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(roomMessageService, "roomMessageService");
        this.a = roomDataService;
        this.b = roomMessageService;
        this.c = new CompositeDisposable();
        this.d = new C21064317Ok<>("PetEffectInfo");
    }

    public final void LIZ(IPetEffectInfo petEffectInfo, String source) {
        Intrinsics.checkNotNullParameter(petEffectInfo, "petEffectInfo");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatch pet effect info, source = ");
        sb.append(source);
        sb.append(", actionType = ");
        sb.append(petEffectInfo.getActionType());
        sb.append(", actionExtra = ");
        sb.append(petEffectInfo.getActionExtra());
        sb.append(", petMeta = ");
        sb.append(petEffectInfo.getPetMeta());
        C21223317um.LIZLLL("LivePet/MessageDispatcher", StringBuilderCache.release(sb));
        this.d.LIZ(petEffectInfo);
    }
}
