package com.bytedance.android.live.messagewindow.business.presenter;

import X.C0AE9;
import X.C1483580obJ;
import Y.AConsumerS117S0100000_30;
import android.view.View;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

/* loaded from: classes25.dex */
public final class BottomRightCommonCardPresenter extends AbsCommonCardPresenter<C0AE9> {
    public final String e;
    public Float f;

    @Override // com.bytedance.android.live.messagewindow.business.presenter.AbsCommonCardPresenter
    public final String LJJJJLI() {
        return this.e;
    }

    @Deprecated(message = "新卡片不再使用该jsEvent通信")
    public final void LJJJLL() {
        this.c.add(((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).registerJsEventSubscriber("close_bottom_right_card").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 858), 376)));
    }

    @Deprecated(message = "新卡片不再使用该jsEvent通信")
    public final void LJJJLZIJ() {
        String ownerUserIdString;
        IRoom iRoom;
        CompositeDisposable compositeDisposable = this.c;
        IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
        DataCenter dataCenter = this.b;
        if (dataCenter == null || (iRoom = (IRoom) dataCenter.get("data_room", (String) null)) == null || (ownerUserIdString = iRoom.getOwnerUserIdString()) == null) {
            ownerUserIdString = "0";
        }
        compositeDisposable.add(iMiddlewareUserCenterUser.followStateChanged(ownerUserIdString).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(191), 376)));
    }

    public BottomRightCommonCardPresenter(DataCenter dataCenter) {
        super(dataCenter);
        this.e = "PortraitBottomRightCommonCardPresenter";
    }

    public final Disposable LJJJLIIL(View view, IRoom iRoom) {
        return RxBus.LIZJ().LIZIZ(C1483580obJ.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30(this, view, iRoom, 33), 376));
    }
}
