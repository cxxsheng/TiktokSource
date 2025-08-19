package com.bytedance.android.live.broadcast.viewmodel;

import X.C0BJH;
import X.C1445440nbn;
import X.C1637570sbg;
import X.C941030aUE;
import X.C945080aal;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.api.BroadcastUserApi;
import com.bytedance.android.live.broadcast.api.LiveForenoticeApi;
import com.bytedance.android.live.broadcast.api.model.PermissionResult;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

/* loaded from: classes25.dex */
public final class ForenoticeEntryViewModel extends C0BJH {
    public final NextLiveData<Boolean> d = new NextLiveData<>();
    public final NextLiveData<ScheduledSettingInfo> e = new NextLiveData<>();
    public final NextLiveData<Boolean> f = new NextLiveData<>();
    public final NextLiveData<Boolean> g = new NextLiveData<>();
    public final NextLiveData<Boolean> h = new NextLiveData<>();
    public ScheduledSettingInfo i;
    public String j;

    @Override // X.C0BJH, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.i = null;
    }

    public final void Zk1() {
        ScheduledSettingInfo scheduledSettingInfo = this.i;
        if (scheduledSettingInfo != null) {
            this.e.postValue(scheduledSettingInfo);
            this.f.postValue(Boolean.TRUE);
        } else {
            Observable<C941030aUE<PermissionResult>> userPermissionWithId = ((BroadcastUserApi) LiveClient.get().getService(BroadcastUserApi.class)).getUserPermissionWithId(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getSecUid(), "open");
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Yk1(userPermissionWithId.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 298), 164), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 299), 164)));
        }
    }

    public final void al1(boolean z, boolean z2) {
        ScheduledSettingInfo value = this.e.getValue();
        if (value == null) {
            this.g.postValue(Boolean.FALSE);
            return;
        }
        Observable<C941030aUE<C1445440nbn>> observableUpdateSchedule = ((LiveForenoticeApi) LiveClient.get().getService(LiveForenoticeApi.class)).updateSchedule(z, value.getProfileSwitch(), value.getAnchorScheduledTime(), value.getAnchorScheduledDays(), z2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Yk1(observableUpdateSchedule.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 300), 164), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 301), 164)));
    }
}
