package X;

import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.api.FansClubApi;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

/* renamed from: X.06m1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1747006m1 extends C06GX<InterfaceC1747106m2> {
    public final void LJJJJL(String str) {
        C1713006gX.LIZLLL().getClass();
        Observable observableLJI = ((C1631590sS2) ((FansClubApi) LiveClient.get().getService(FansClubApi.class)).setPreferFansClub(str).as(new C923850a2W())).LJI(3L);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableLJI.compose(new C945080aal()).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS91S0100000_3(this, 129), new AConsumerS91S0100000_3(this, 130));
    }
}
