package com.bytedance.android.live.messagewindow.business.card;

import X.AbstractC1625090sHY;
import X.C07YC;
import X.C1616760s47;
import X.C1624200sG7;
import X.C1625550sII;
import X.InterfaceC1623930sFg;
import X.InterfaceC1624110sFy;
import X.InterfaceC1625680sIV;
import Y.AConsumerS119S0100000_32;
import android.view.View;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint;
import com.bytedance.android.live.room.api.messagewindow.identity.CardTypeAndPriority;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PortraitBottomRightBannerCard extends AbstractC1625090sHY {

    /* renamed from: m, reason: collision with root package name */
    public final DataCenter f6006m;
    public final View n;
    public Disposable o;

    @Override // X.AbstractC1625090sHY, X.InterfaceC1625110sHa
    public final DataCenter getDataCenter() {
        return this.f6006m;
    }

    @Override // X.InterfaceC1625070sHW
    public final InterfaceC1624110sFy<?, ?> content() {
        InterfaceC1624110sFy.LIZ.getClass();
        return C1624200sG7.LIZIZ;
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIIZ() {
        super.LJJIIZ();
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIIZI() {
        View view;
        if (C07YC.LIZIZ() && (view = this.n) != null) {
            UtilityKotlinExtentionsKt.LJIJI(view);
        }
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIJ() {
        View view;
        if (C07YC.LIZIZ() && (view = this.n) != null) {
            UtilityKotlinExtentionsKt.LJIL(view);
        }
    }

    public final void LJJIZ() {
        CardConstraint cardConstraint = this.f;
        cardConstraint.getClass();
        CardConstraint cardConstraint2 = new CardConstraint(cardConstraint);
        cardConstraint2.LIZIZ(CardConstraint.Position.BottomRight);
        cardConstraint2.LIZ(new ALambdaS916S0100000_32(this, 18));
        LJJIJL(cardConstraint2);
    }

    public final void LJJJ() {
        CardConstraint cardConstraint = this.f;
        cardConstraint.getClass();
        CardConstraint cardConstraint2 = new CardConstraint(cardConstraint);
        cardConstraint2.LIZIZ(CardConstraint.Position.TopRight);
        cardConstraint2.LIZ(AFLambdaS390S0000000_32.get$arr$(24));
        LJJIJL(cardConstraint2);
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIIJZLJL() {
        Disposable disposableSubscribe;
        C1616760s47 c1616760s47LIZIZ;
        Observable<T> observable;
        LJIIIIZZ(new C1625550sII(this));
        LJIILJJIL(new InterfaceC1625680sIV() { // from class: X.0sG2
            @Override // X.InterfaceC1625680sIV
            public final Single<Boolean> LIZ() {
                return null;
            }

            @Override // X.InterfaceC1625680sIV
            public final Object getIdentity() {
                return null;
            }

            @Override // X.InterfaceC1625680sIV
            public final void onIntercept() {
            }

            @Override // X.InterfaceC1625680sIV
            public final boolean LIZIZ(AbstractC1625090sHY msgWindow) {
                IRoom iRoomMiddlewareRoom;
                IRoomAuthStatus roomAuthStatus;
                Intrinsics.checkNotNullParameter(msgWindow, "msgWindow");
                DataCenter dataCenter = this.LIZ.f6006m;
                if (dataCenter != null && (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) != null && (roomAuthStatus = iRoomMiddlewareRoom.getRoomAuthStatus()) != null && !roomAuthStatus.enableBanner()) {
                    return true;
                }
                return false;
            }
        });
        LJJIZ();
        InterfaceC1623930sFg interfaceC1623930sFgCardStateDispatcher = ((IMsgWindowService) ServiceManager.LJIIJ(IMsgWindowService.class)).cardStateDispatcher(this.f6006m);
        if (interfaceC1623930sFgCardStateDispatcher != null && (c1616760s47LIZIZ = interfaceC1623930sFgCardStateDispatcher.LIZIZ()) != null && (observable = c1616760s47LIZIZ.LIZIZ) != 0) {
            disposableSubscribe = observable.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 19), 18));
        } else {
            disposableSubscribe = null;
        }
        this.o = disposableSubscribe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortraitBottomRightBannerCard(DataCenter dataCenter, View view, CardTypeAndPriority cardTypeAndPriority) {
        super(dataCenter, cardTypeAndPriority.getType(), cardTypeAndPriority.getPriority());
        Intrinsics.checkNotNullParameter(cardTypeAndPriority, "cardTypeAndPriority");
        this.f6006m = dataCenter;
        this.n = view;
    }
}
