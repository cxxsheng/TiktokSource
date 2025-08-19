package X;

import Y.AConsumerS141S0300000_6;
import Y.AConsumerS94S0100000_6;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.live.api.RoomStatApi;
import com.bytedance.android.livesdk.live.api.RoomStateApi;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* renamed from: X.0AlL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C276200AlL extends C0BJH {
    public final MutableLiveData<Map<String, C276210AlM>> d = new MutableLiveData<>();
    public final boolean e;
    public final List<String> f;

    public C276200AlL() {
        C275330Ajw c275330Ajw = C275330Ajw.LIZ;
        this.e = c275330Ajw.getValue().LIZ();
        this.f = c275330Ajw.getValue().LJ();
    }

    public final void Zk1(String str, String str2, List list) {
        if (Lists.isEmpty(list)) {
            this.d.setValue(new HashMap());
            return;
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Room room = (Room) it.next();
            if (room != null) {
                linkedList.add(Long.valueOf(room.getId()));
                linkedList3.add(3);
                linkedList2.add(room.getOwnerUserIdString());
            }
        }
        String strJoin = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, linkedList);
        String strJoin2 = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, linkedList3);
        String strJoin3 = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, linkedList2);
        String str3 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.livesdk.live.data.RoomStatsViewModel$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second;
        if (this.f != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            if (this.e && !this.f.contains(strRelease)) {
                ((RoomStateApi) LiveClient.get().getService(RoomStateApi.class)).checkUserLiveStatus(strJoin3, strJoin2, null, null, null, null, str3, "inner_interval", null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS141S0300000_6(this, linkedList2, linkedList, 5), new AConsumerS94S0100000_6(this, 395));
                return;
            }
        }
        ((RoomStatApi) LiveClient.get().getService(RoomStatApi.class)).checkRoom(str3, strJoin).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6(this, 396), new AConsumerS94S0100000_6(this, 397));
    }
}
