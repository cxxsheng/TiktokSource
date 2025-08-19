package X;

import Y.AConsumerS115S0100000_28;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.LIVE_VIDEO_COMMENT_AWEME_LIST_FIRST_PAGE_REQUEST_COUNT;
import com.bytedance.android.livesdk.LIVE_VIDEO_COMMENT_AWEME_LIST_PAGE_REQUEST_COUNT;
import com.bytedance.android.livesdk.linkvideo.LinkVideoApi;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.182I, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C182I extends ViewModel {
    public Long c;
    public MutableLiveData<C182L> a = new MutableLiveData<>();
    public CompositeDisposable b = new CompositeDisposable();
    public Boolean d = Boolean.TRUE;
    public List<C409370Fue> e = new ArrayList();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        CompositeDisposable compositeDisposable = this.b;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    public final void Yk1(C182T viewAction) {
        Integer value;
        boolean zIsNeedProtectUnderage;
        Intrinsics.checkNotNullParameter(viewAction, "viewAction");
        if (viewAction.LIZ) {
            if (viewAction.LIZIZ) {
                this.c = null;
            }
            this.d = Boolean.TRUE;
            ((ArrayList) this.e).clear();
            this.a.setValue(C182R.LIZ);
        }
        if (this.c == null) {
            value = LIVE_VIDEO_COMMENT_AWEME_LIST_FIRST_PAGE_REQUEST_COUNT.INSTANCE.getValue();
        } else {
            value = LIVE_VIDEO_COMMENT_AWEME_LIST_PAGE_REQUEST_COUNT.INSTANCE.getValue();
        }
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null) {
            zIsNeedProtectUnderage = iMiddleWareHostContext.isNeedProtectUnderage();
        } else {
            zIsNeedProtectUnderage = false;
        }
        LinkVideoApi linkVideoApi = (LinkVideoApi) LiveClient.get().getService(LinkVideoApi.class);
        Long l = this.c;
        Intrinsics.checkNotNull(value);
        Observable<C941030aUE<C407580Frl>> observableVideoList = linkVideoApi.videoList(3, l, null, value.intValue(), zIsNeedProtectUnderage, "webcast_intro_video");
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableVideoList.compose(new C945080aal()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS927S0100000_43(this, 393), 11), new AConsumerS115S0100000_28((Function1) new ALambdaS927S0100000_43(this, 394), 11));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.b);
        }
    }
}
