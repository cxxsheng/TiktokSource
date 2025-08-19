package com.bytedance.android.live.livepkaudience.vm;

import X.AbstractC19783912Ly;
import X.C12M5;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C294260BYn;
import X.C941030aUE;
import X.C945080aal;
import Y.AConsumerS94S0100000_6;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.model.PrepareApplyListData;
import com.bytedance.android.live.liveinteract.plantform.model.PrepareApplyUser;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.model.IPrepareApplyResult;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.vivo.push.BuildConfig;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS23S0200100_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PkAudiencePreApplyViewModel extends C1627510sLS {
    public final DataCenter b;
    public String c = "";
    public final C294260BYn d = new C294260BYn(0);
    public final C294260BYn e = new C294260BYn(1);
    public boolean f = true;
    public final MutableLiveData<Text> g;
    public final MutableLiveData<PrepareApplyUser> h;
    public final MutableLiveData<List<Object>> i;
    public final CompositeDisposable j;
    public boolean k;

    public PkAudiencePreApplyViewModel(DataCenter dataCenter) {
        this.b = dataCenter;
        MutableLiveData<Text> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(null);
        this.g = mutableLiveData;
        MutableLiveData<PrepareApplyUser> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(null);
        this.h = mutableLiveData2;
        MutableLiveData<List<Object>> mutableLiveData3 = new MutableLiveData<>();
        mutableLiveData3.setValue(null);
        this.i = mutableLiveData3;
        this.j = new CompositeDisposable();
    }

    public final void Zk1(Room room) {
        if (room != null) {
            Single<AbstractC19783912Ly> singlePrepareApplyCancel = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).prepareApplyCancel(room.getRoomId());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.j.add(singlePrepareApplyCancel.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 502), 242), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(171), 242)));
        }
    }

    public final void al1(Room room) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<C12M5<IPrepareApplyResult>> singlePrepareApply = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).prepareApply(room.getId(), 4, 2, 0);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.j.add(singlePrepareApply.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 95), 242), new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(jCurrentTimeMillis, this, room, 37), 242)));
    }

    public final void bl1(Room room, boolean z) {
        if (z) {
            this.c = "";
            List<Object> value = this.i.getValue();
            if (value != null) {
                value.clear();
            }
            if (room == null || this.k) {
                return;
            }
        } else if (!this.f || room == null || this.k) {
            return;
        }
        this.k = true;
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        Intrinsics.checkNotNull(room);
        Single<C941030aUE<PrepareApplyListData>> prepareApplyList = linkApi.getPrepareApplyList(room.getId(), this.c, 50);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(prepareApplyList.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 503), 242), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, BuildConfig.VERSION_CODE), 242)), this.j);
    }
}
