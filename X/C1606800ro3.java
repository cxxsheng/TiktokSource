package X;

import Y.AConsumerS119S0100000_32;
import Y.AFunctionS237S0000000_37;
import android.view.View;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;

/* renamed from: X.0ro3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1606800ro3 extends BaseDataSubscriber<CloseableReference<PooledByteBuffer>> {
    public final /* synthetic */ View LIZ;
    public final /* synthetic */ boolean LIZIZ;
    public final /* synthetic */ InterfaceC1606790ro2 LIZJ;

    @Override // com.facebook.datasource.BaseDataSubscriber
    public final void onFailureImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
        InterfaceC1606790ro2 interfaceC1606790ro2 = this.LIZJ;
        if (interfaceC1606790ro2 != null) {
            interfaceC1606790ro2.onFail(new RuntimeException());
        }
    }

    @Override // com.facebook.datasource.BaseDataSubscriber
    public final void onNewResultImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
        if (dataSource != null && dataSource.isFinished() && dataSource.getResult() != null && dataSource.getResult().get() != null) {
            Observable map = Observable.just(dataSource.getResult().get()).subscribeOn(Schedulers.io()).map(new AFunctionS237S0000000_37(0));
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            map.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32(this, 122), RxUtil.LIZIZ);
        }
    }

    public C1606800ro3(View view, boolean z, InterfaceC1606790ro2 interfaceC1606790ro2) {
        this.LIZ = view;
        this.LIZIZ = z;
        this.LIZJ = interfaceC1606790ro2;
    }
}
