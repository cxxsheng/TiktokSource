package com.bytedance.android.live.room.navi.userinfo_p.flipper.business.executor;

import X.AbstractC1612970ry0;
import X.C1637570sbg;
import X.C945080aal;
import Y.AActionS592S0100000_32;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.model.UserInfoSubTitleAnimEvent;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DoubleLikeNextTabExecutor extends AbstractC1612970ry0 implements Observer<KVData> {
    public final DataCenter b;
    public UserInfoSubTitleAnimEvent c;
    public Disposable d;
    public Disposable e;

    @Override // X.InterfaceC1613910rzW
    public final Disposable execute() {
        LJI();
        this.b.observe("cmd_user_info_sub_title_anim", this);
        LJII();
        Disposable disposableLIZ = Disposables.LIZ(new AActionS592S0100000_32(this, 6));
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
        this.d = disposableLIZ;
        return disposableLIZ;
    }

    public final void LJI() {
        Disposable disposable = this.d;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        Disposable disposable2 = this.e;
        if (disposable2 != null && (!disposable2.isDisposed())) {
            disposable2.dispose();
        }
        this.b.removeObserver(this);
    }

    public final void LJII() {
        long durationInMs;
        UserInfoSubTitleAnimEvent userInfoSubTitleAnimEvent = this.c;
        if (userInfoSubTitleAnimEvent != null) {
            durationInMs = userInfoSubTitleAnimEvent.getDurationInMs();
        } else {
            durationInMs = 2000;
        }
        ALogger.d("DoubleLikeNextTabExecutor", "start next tab task by double like");
        Disposable disposable = this.e;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        Observable observableDelay = Observable.just("").delay(durationInMs, TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.e = observableDelay.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 96), 83));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == -777370727 && key.equals("cmd_user_info_sub_title_anim")) {
                Object data = kVData.getData();
                if (!(data instanceof UserInfoSubTitleAnimEvent)) {
                    data = null;
                }
                UserInfoSubTitleAnimEvent userInfoSubTitleAnimEvent = (UserInfoSubTitleAnimEvent) data;
                if (userInfoSubTitleAnimEvent != null) {
                    this.c = userInfoSubTitleAnimEvent;
                    LJII();
                }
            }
        }
    }

    public DoubleLikeNextTabExecutor(DataCenter dataCenter, UserInfoSubTitleAnimEvent userInfoSubTitleAnimEvent) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
        this.c = userInfoSubTitleAnimEvent;
    }
}
