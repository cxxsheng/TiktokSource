package X;

import Y.AConsumerS130S0100000_43;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.network.LinkCrossRoomApi;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;

/* renamed from: X.17K2, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17K2 extends C17KT {
    public C17K2(C17K4 c17k4) {
        super(c17k4);
    }

    @Override // X.C17KT
    public final void LIZJ(int i, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rivalsType:");
        sb.append(i);
        sb.append(",isRefresh:");
        sb.append(z);
        C17NR.LIZ(0, "fetch_user_start", "", StringBuilderCache.release(sb));
        Observable<C1430760nE7<C0ARV, C0AMM>> observableRivalsList = ((LinkCrossRoomApi) LiveClient.get().getService(LinkCrossRoomApi.class)).rivalsList(i, false);
        C1634400sWZ c1634400sWZLIZJ = C1634400sWZ.LIZJ(this.LIZIZ.c.getLifecycleOwner(), Lifecycle.Event.ON_DESTROY);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC918970Zue) observableRivalsList.as(C1634230sWI.LIZ(c1634400sWZLIZJ, new C945080aal()))).LIZJ(new AConsumerS130S0100000_43(this, 68), new AConsumerS130S0100000_43(this, 69));
    }
}
