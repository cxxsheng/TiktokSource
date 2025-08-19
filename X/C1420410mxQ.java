package X;

import Y.AConsumerS33S0110000_30;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.api.BanTalkApi;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.0mxQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420410mxQ {
    public InterfaceC1420420mxR LIZ;
    public final CompositeDisposable LIZIZ = new CompositeDisposable();

    public final void LIZ(long j, String str, String str2, boolean z) {
        C1713006gX.LIZLLL().getClass();
        BanTalkApi banTalkApi = (BanTalkApi) LiveClient.get().getService(BanTalkApi.class);
        if (z) {
            CompositeDisposable compositeDisposable = this.LIZIZ;
            Observable<C941030aUE<Object>> observableSilence = banTalkApi.silence(j, str, str2);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            compositeDisposable.add(observableSilence.compose(new C945080aal()).subscribe(new AConsumerS33S0110000_30(this, z, 0), new AConsumerS33S0110000_30(this, z, 1)));
            return;
        }
        CompositeDisposable compositeDisposable2 = this.LIZIZ;
        Observable<C941030aUE<Object>> observableUnsilence = banTalkApi.unsilence(j, str, str2);
        C1637570sbg c1637570sbg2 = RxUtil.LIZ;
        compositeDisposable2.add(observableUnsilence.compose(new C945080aal()).subscribe(new AConsumerS33S0110000_30(this, z, 2), new AConsumerS33S0110000_30(this, z, 3)));
    }
}
