package com.bytedance.android.live.liveinteract.interactivesong.panel;

import X.C12M5;
import X.C1637570sbg;
import X.C309360Bxj;
import X.C656510PiI;
import X.C656620PiT;
import X.C656630PiU;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import Y.AConsumerS102S0100000_15;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.model.interact.IGetMVListResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IMVTab;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS238S0300000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MvSelectViewModel extends ViewModel {
    public C656510PiI c;
    public final MutableLiveData<C656620PiT> e;
    public final CompositeDisposable a = new CompositeDisposable();
    public String b = "";
    public final Map<String, C656630PiU> d = new LinkedHashMap();

    public MvSelectViewModel() {
        MutableLiveData<C656620PiT> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(new C656620PiT(0));
        this.e = mutableLiveData;
    }

    public final void Yk1(IMVTab tabName) {
        long roomId;
        IRoom value;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        if (((LinkedHashMap) this.d).get(tabName.getName()) == null) {
            this.d.put(tabName.getName(), new C656630PiU(tabName, 2));
        }
        C656630PiU c656630PiU = (C656630PiU) ((LinkedHashMap) this.d).get(tabName.getName());
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        Observable<C12M5<IGetMVListResponse>> mvList = ((LinkApi) LiveClient.get().getService(LinkApi.class)).getMvList(roomId, tabName.getId(), this.b);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(mvList.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS238S0300000_15(c656630PiU, this, tabName, 6), 83), new AConsumerS102S0100000_15((Function1) AFLambdaS354S0000000_2.get$arr$(27), 83)), this.a);
    }
}
