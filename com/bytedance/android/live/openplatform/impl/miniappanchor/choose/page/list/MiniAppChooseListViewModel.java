package com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list;

import X.AbstractC1472900oK5;
import X.AbstractC1473000oKF;
import X.AbstractC1473030oKI;
import X.AbstractC1473040oKJ;
import X.C04YG;
import X.C0A66;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1468990oDm;
import X.C1472930oK8;
import X.C1472950oKA;
import X.C1472970oKC;
import X.C1473100oKP;
import X.C1473110oKQ;
import X.C268930AZc;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppEntranceCell;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.repository.MiniAppListRepository;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.scope.MiniAppChooseScope;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

/* loaded from: classes25.dex */
public final class MiniAppChooseListViewModel extends AbstractC1472900oK5 {
    public MiniAppListRepository c;
    public final MutableLiveData<AbstractC1473000oKF> d = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1473040oKJ> e = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1473040oKJ> f = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1473030oKI> g = new MutableLiveData<>();

    @Override // X.AbstractC1472900oK5, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        C268930AZc.LIZJ("choose_list", "on choose list vm cleared");
        MiniAppListRepository miniAppListRepository = this.c;
        if (miniAppListRepository != null) {
            miniAppListRepository.dispose();
        }
    }

    @Override // X.AbstractC1472900oK5
    public final void Yk1() {
        MiniAppListRepository miniAppListRepository;
        Observable<Result<C1472930oK8>> observable;
        Observable<Result<C1472930oK8>> observable2;
        Observable<Result<C1472930oK8>> observable3;
        MiniAppChooseScope miniAppChooseScope = this.b;
        Observable<Result<C1472930oK8>> observable4 = null;
        if (miniAppChooseScope != null) {
            miniAppListRepository = (MiniAppListRepository) C1468990oDm.LIZIZ(miniAppChooseScope, MiniAppListRepository.class);
        } else {
            miniAppListRepository = null;
        }
        this.c = miniAppListRepository;
        MutableLiveData<AbstractC1473000oKF> mutableLiveData = this.d;
        if (miniAppListRepository != null) {
            observable = miniAppListRepository.b.LIZJ;
        } else {
            observable = null;
        }
        Zk1(mutableLiveData, observable, new ALambdaS914S0100000_30(this, 862));
        MutableLiveData<AbstractC1473040oKJ> mutableLiveData2 = this.e;
        MiniAppListRepository miniAppListRepository2 = this.c;
        if (miniAppListRepository2 != null) {
            observable2 = miniAppListRepository2.b.LIZJ;
        } else {
            observable2 = null;
        }
        Zk1(mutableLiveData2, observable2, new ALambdaS914S0100000_30(this, 863));
        MutableLiveData<AbstractC1473040oKJ> mutableLiveData3 = this.f;
        MiniAppListRepository miniAppListRepository3 = this.c;
        if (miniAppListRepository3 != null) {
            observable3 = miniAppListRepository3.b.LIZJ;
        } else {
            observable3 = null;
        }
        Zk1(mutableLiveData3, observable3, new ALambdaS914S0100000_30(this, 864));
        MutableLiveData<AbstractC1473030oKI> mutableLiveData4 = this.g;
        MiniAppListRepository miniAppListRepository4 = this.c;
        if (miniAppListRepository4 != null) {
            observable4 = miniAppListRepository4.b.LIZJ;
        }
        Zk1(mutableLiveData4, observable4, new ALambdaS914S0100000_30(this, 865));
    }

    public final AbstractC1473040oKJ al1(long j, Object obj) {
        Object obj2;
        List<MiniAppEntranceCell> list;
        boolean z;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk12;
        ShelfInfo value2;
        ShelfMicroAppInfo shelfMicroAppInfo;
        InterfaceC1162204Zt<Room> room;
        Room value3;
        Map<Long, List<MiniAppEntranceCell>> map;
        if (Result.m1873isSuccessimpl(obj)) {
            String str = null;
            if (Result.m1872isFailureimpl(obj)) {
                obj2 = null;
            } else {
                obj2 = obj;
            }
            C1472930oK8 c1472930oK8 = (C1472930oK8) obj2;
            if (c1472930oK8 != null && (map = c1472930oK8.LIZ) != null) {
                list = map.get(Long.valueOf(j));
            } else {
                list = null;
            }
            C0A66 c0a66LIZ = C1472970oKC.LIZ(j, obj);
            if (list != null && !list.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (!z && c0a66LIZ != null) {
                if (C1468990oDm.LIZLLL(this.b)) {
                    C1462200o2p.o.getClass();
                    C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                    if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && value.f == 1) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("room is punished, roomId: ");
                        long roomId = 0;
                        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value3 = room.getValue()) != null) {
                            roomId = value3.getRoomId();
                        }
                        sb.append(roomId);
                        sb.append(", appId: ");
                        C1462200o2p c1462200o2pLIZ2 = C1461930o2O.LIZ();
                        if (c1462200o2pLIZ2 != null && (interfaceC1162704ZyZk12 = c1462200o2pLIZ2.Zk1()) != null && (value2 = interfaceC1162704ZyZk12.getValue()) != null && (shelfMicroAppInfo = value2.a) != null) {
                            str = shelfMicroAppInfo.a;
                        }
                        sb.append(str);
                        C268930AZc.LIZJ("choose_list", StringBuilderCache.release(sb));
                        return C1473100oKP.LIZ;
                    }
                }
                return new C1472950oKA(list, c0a66LIZ);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("list is empty, groupId: ");
            sb2.append(j);
            C268930AZc.LIZJ("choose_list", StringBuilderCache.release(sb2));
            return C1473100oKP.LIZ;
        }
        return C1473110oKQ.LIZ;
    }
}
