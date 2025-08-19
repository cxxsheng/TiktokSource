package com.bytedance.android.live.profit.vote.transfer;

import X.C07VH;
import X.C20878916gK;
import X.C2481609hD;
import X.InterfaceC1641580si9;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.profit.vote.VoteUtilsKt;
import com.bytedance.android.livesdk.message.model.IGiftVoteMessage;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class VoteMessageClient implements C07VH {
    public final InterfaceC1641580si9 a;
    public Disposable b;
    public final PublishSubject<IGiftVoteMessage> c;
    public final PublishSubject d;

    @Override // X.C07VH
    public final void onStop() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = null;
        this.c.onComplete();
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1641580si9 interfaceC1641580si9 = this.a;
        C2481609hD.LIZIZ.getClass();
        this.b = interfaceC1641580si9.i91(C2481609hD.LJIJI, false, null).subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 145));
    }

    /* renamed from: com.bytedance.android.live.profit.vote.transfer.VoteMessageClient$onStart$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<IGiftVoteMessage, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, VoteMessageClient.class, "onMessage", "onMessage(Lcom/bytedance/android/livesdk/message/model/IGiftVoteMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IGiftVoteMessage iGiftVoteMessage) {
            invoke2(iGiftVoteMessage);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(IGiftVoteMessage p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            VoteMessageClient voteMessageClient = (VoteMessageClient) this.receiver;
            voteMessageClient.getClass();
            C20878916gK.LIZ("VoteMessageClient", VoteUtilsKt.LIZJ(p0));
            voteMessageClient.c.onNext(p0);
        }
    }

    public VoteMessageClient(InterfaceC1641580si9 roomMessageService) {
        Intrinsics.checkNotNullParameter(roomMessageService, "roomMessageService");
        this.a = roomMessageService;
        PublishSubject<IGiftVoteMessage> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.c = publishSubjectCreate;
        this.d = publishSubjectCreate;
    }
}
