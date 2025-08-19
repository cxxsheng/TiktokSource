package com.bytedance.android.live.room.navi.userinfo_p.flipper.business.load.monit;

import X.AbstractC1613000ry3;
import X.C1613010ry4;
import X.C1613040ry7;
import X.C1613180ryL;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C945080aal;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.model.UserInfoSubTitleAnimEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DoubleLikeDataMonitor extends AbstractC1613000ry3 {
    public final C1613010ry4 h;
    public final Lazy i;
    public final Lazy j;
    public Disposable k;

    @Override // X.AbstractC1613000ry3, X.InterfaceC1613160ryJ
    public final void LIZ() {
        this.b.observe("cmd_user_info_sub_title_anim", this);
    }

    @Override // X.AbstractC1613000ry3, X.InterfaceC1613160ryJ
    public final void reset() {
        super.reset();
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        this.k = null;
        this.b.removeObserver(this);
    }

    @Override // X.AbstractC1613000ry3, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((KVData) obj);
    }

    @Override // X.AbstractC1613000ry3
    /* renamed from: LJFF */
    public final void onChanged(KVData kVData) {
        if (kVData == null) {
            return;
        }
        String key = kVData.getKey();
        if (key.hashCode() == -777370727 && key.equals("cmd_user_info_sub_title_anim")) {
            Object data = kVData.getData();
            if (!(data instanceof UserInfoSubTitleAnimEvent)) {
                data = null;
            }
            UserInfoSubTitleAnimEvent userInfoSubTitleAnimEvent = (UserInfoSubTitleAnimEvent) data;
            if (userInfoSubTitleAnimEvent != null) {
                this.h.LJ = userInfoSubTitleAnimEvent;
                LJ((C1613040ry7) this.i.getValue());
                Disposable disposable = this.k;
                if (disposable != null) {
                    disposable.dispose();
                }
                Observable observableDelay = Observable.just("").delay(userInfoSubTitleAnimEvent.getDurationInMs() + 300, TimeUnit.MILLISECONDS);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                this.k = observableDelay.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 108), 88));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleLikeDataMonitor(int i, int i2, C1627510sLS c1627510sLS, DataCenter dataCenter, IRoom iRoom) {
        super(c1627510sLS, dataCenter, iRoom);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        C1613010ry4 c1613010ry4 = new C1613010ry4(new C1613180ryL() { // from class: X.0ryU
        });
        c1613010ry4.LIZIZ = i;
        c1613010ry4.LIZLLL = i2;
        c1613010ry4.LIZJ = DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false);
        this.h = c1613010ry4;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 49));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 50));
    }
}
