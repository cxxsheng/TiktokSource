package X;

import Y.AConsumerS94S0100000_6;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.awemeplay.api.LiveVideoCommentApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C4e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C311850C4e extends ViewModel {
    public final int a;
    public Long d;
    public Long e;
    public final MutableLiveData<AbstractC311820C4b> b = new MutableLiveData<>();
    public final CompositeDisposable c = new CompositeDisposable();
    public Boolean f = Boolean.TRUE;
    public final List<C0C4H> g = new ArrayList();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.c.dispose();
    }

    public C311850C4e(int i) {
        this.a = i;
    }

    public final void Yk1(C311890C4i viewAction) {
        int iIntValue;
        boolean zIsNeedProtectUnderage;
        Intrinsics.checkNotNullParameter(viewAction, "viewAction");
        if (viewAction.LIZ) {
            if (viewAction.LIZIZ) {
                this.e = null;
                this.d = null;
            }
            this.f = Boolean.TRUE;
            ((ArrayList) this.g).clear();
            this.b.setValue(C311870C4g.LIZ);
        }
        if (this.d == null) {
            iIntValue = ((Number) C0Q6Y.LJII.getValue(null, C0Q6Y.LIZ[6])).intValue();
        } else {
            iIntValue = ((Number) C0Q6Y.LJIIIIZZ.getValue(null, C0Q6Y.LIZ[7])).intValue();
        }
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null) {
            zIsNeedProtectUnderage = iMiddleWareHostContext.isNeedProtectUnderage();
        } else {
            zIsNeedProtectUnderage = false;
        }
        Observable<C941030aUE<C311970C4q>> observableVideoList = ((LiveVideoCommentApi) LiveClient.get().getService(LiveVideoCommentApi.class)).videoList(this.a, this.d, this.e, iIntValue, zIsNeedProtectUnderage, "webcast_share_video");
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableVideoList.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 68), 32), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 69), 32));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.c);
        }
    }
}
