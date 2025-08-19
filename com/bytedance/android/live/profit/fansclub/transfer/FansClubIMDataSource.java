package com.bytedance.android.live.profit.fansclub.transfer;

import X.AbstractC1635750sYk;
import X.C1635510sYM;
import X.C1635520sYN;
import X.C20878916gK;
import X.C2481609hD;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641580si9;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.message.model.IEcomFansClubMessage;
import com.bytedance.android.livesdk.message.model.IFansclubMessage;
import com.bytedance.android.livesdk.message.model.ISubscribeInfoMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class FansClubIMDataSource implements Disposable {
    public final CompositeDisposable a;
    public final PublishSubject<AbstractC1635750sYk> b;
    public final PublishSubject c;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.a.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.a.isDisposed();
    }

    /* renamed from: com.bytedance.android.live.profit.fansclub.transfer.FansClubIMDataSource$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, FansClubIMDataSource.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((FansClubIMDataSource) this.receiver).LIZ(p0);
        }
    }

    /* renamed from: com.bytedance.android.live.profit.fansclub.transfer.FansClubIMDataSource$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, FansClubIMDataSource.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((FansClubIMDataSource) this.receiver).LIZ(p0);
        }
    }

    /* renamed from: com.bytedance.android.live.profit.fansclub.transfer.FansClubIMDataSource$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, FansClubIMDataSource.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((FansClubIMDataSource) this.receiver).LIZ(p0);
        }
    }

    public FansClubIMDataSource(InterfaceC1641580si9 roomMessageService) {
        Intrinsics.checkNotNullParameter(roomMessageService, "roomMessageService");
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.a = compositeDisposable;
        PublishSubject<AbstractC1635750sYk> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.b = publishSubjectCreate;
        this.c = publishSubjectCreate;
        C2481609hD.LIZIZ.getClass();
        RxUtilKt.LIZIZ(roomMessageService.i91(C2481609hD.LJIILLIIL, false, null).subscribe(new AConsumerS119S0100000_32((Function1) new AnonymousClass1(this), 45)), compositeDisposable);
        RxUtilKt.LIZIZ(roomMessageService.i91(C2481609hD.LJIIZILJ, false, null).subscribe(new AConsumerS119S0100000_32((Function1) new AnonymousClass2(this), 45)), compositeDisposable);
        RxUtilKt.LIZIZ(roomMessageService.i91(C2481609hD.LJIJ, false, null).subscribe(new AConsumerS119S0100000_32((Function1) new AnonymousClass3(this), 45)), compositeDisposable);
    }

    public final void LIZ(InterfaceC1638720sdX interfaceC1638720sdX) {
        try {
            if (interfaceC1638720sdX instanceof IFansclubMessage) {
                int action = ((IFansclubMessage) interfaceC1638720sdX).getAction();
                if (action != 1) {
                    if (action != 2) {
                        if (action != 4) {
                            if (action != 5) {
                                if (action != 6) {
                                    if (action == 7) {
                                        PublishSubject<AbstractC1635750sYk> publishSubject = this.b;
                                        IBaseUser user = ((IFansclubMessage) interfaceC1638720sdX).getUser();
                                        Intrinsics.checkNotNull(user);
                                        publishSubject.onNext(new C1635520sYN(((IFansclubMessage) interfaceC1638720sdX).getLeftDiamond(), user) { // from class: X.0sYl
                                            {
                                                Intrinsics.checkNotNullParameter(user, "user");
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                PublishSubject<AbstractC1635750sYk> publishSubject2 = this.b;
                                final IBaseUser user2 = ((IFansclubMessage) interfaceC1638720sdX).getUser();
                                Intrinsics.checkNotNull(user2);
                                publishSubject2.onNext(new C1635520sYN(user2) { // from class: X.0sYm
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(null, user2);
                                        Intrinsics.checkNotNullParameter(user2, "user");
                                    }
                                });
                                return;
                            }
                            PublishSubject<AbstractC1635750sYk> publishSubject3 = this.b;
                            final IBaseUser user3 = ((IFansclubMessage) interfaceC1638720sdX).getUser();
                            Intrinsics.checkNotNull(user3);
                            publishSubject3.onNext(new C1635520sYN(user3) { // from class: X.0sYn
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(null, user3);
                                    Intrinsics.checkNotNullParameter(user3, "user");
                                }
                            });
                            return;
                        }
                        PublishSubject<AbstractC1635750sYk> publishSubject4 = this.b;
                        final IBaseUser user4 = ((IFansclubMessage) interfaceC1638720sdX).getUser();
                        Intrinsics.checkNotNull(user4);
                        publishSubject4.onNext(new C1635520sYN(user4) { // from class: X.0sYo
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(null, user4);
                                Intrinsics.checkNotNullParameter(user4, "user");
                            }
                        });
                        return;
                    }
                    PublishSubject<AbstractC1635750sYk> publishSubject5 = this.b;
                    IBaseUser user5 = ((IFansclubMessage) interfaceC1638720sdX).getUser();
                    Intrinsics.checkNotNull(user5);
                    publishSubject5.onNext(new C1635520sYN(((IFansclubMessage) interfaceC1638720sdX).getLeftDiamond(), user5) { // from class: X.0sYO
                        {
                            Intrinsics.checkNotNullParameter(user5, "user");
                        }
                    });
                    return;
                }
                PublishSubject<AbstractC1635750sYk> publishSubject6 = this.b;
                final IBaseUser user6 = ((IFansclubMessage) interfaceC1638720sdX).getUser();
                Intrinsics.checkNotNull(user6);
                publishSubject6.onNext(new C1635520sYN(user6) { // from class: X.0sYj
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(null, user6);
                        Intrinsics.checkNotNullParameter(user6, "user");
                    }
                });
                return;
            }
            if (interfaceC1638720sdX instanceof IEcomFansClubMessage) {
                this.b.onNext(new C1635510sYM(((IEcomFansClubMessage) interfaceC1638720sdX).getUser(), ((IEcomFansClubMessage) interfaceC1638720sdX).getAction()));
            } else if (interfaceC1638720sdX instanceof ISubscribeInfoMessage) {
                PublishSubject<AbstractC1635750sYk> publishSubject7 = this.b;
                ((ISubscribeInfoMessage) interfaceC1638720sdX).isMember();
                publishSubject7.onNext(new AbstractC1635750sYk() { // from class: X.0sYd
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.pro9.fan1.tra.fan7", "ome", "java/lang/Throwable", ProfileManager.VERSION);
            C20878916gK.LIZJ("FansClubIMDataSource", th);
        }
    }
}
