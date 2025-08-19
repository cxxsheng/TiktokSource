package X;

import Y.AConsumerS119S0100000_32;
import Y.AFunctionS237S0000000_37;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;

/* renamed from: X.0s06, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1614270s06 extends BaseDataSubscriber<CloseableReference<PooledByteBuffer>> {
    public final /* synthetic */ boolean LIZ;
    public final /* synthetic */ InterfaceC1614280s07 LIZIZ;

    @Override // com.facebook.datasource.BaseDataSubscriber
    public final void onFailureImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
        InterfaceC1614280s07 interfaceC1614280s07 = this.LIZIZ;
        if (interfaceC1614280s07 != null) {
            new RuntimeException();
            interfaceC1614280s07.onFail();
        }
    }

    @Override // com.facebook.datasource.BaseDataSubscriber
    public final void onNewResultImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
        if (dataSource != null && dataSource.isFinished() && dataSource.getResult() != null && dataSource.getResult().get() != null) {
            Observable map = Observable.just(dataSource.getResult().get()).subscribeOn(Schedulers.io()).map(new AFunctionS237S0000000_37(1));
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            map.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32(this, 123), RxUtil.LIZIZ);
        }
    }

    public C1614270s06(boolean z, InterfaceC1614280s07 interfaceC1614280s07) {
        this.LIZ = z;
        this.LIZIZ = interfaceC1614280s07;
    }
}
