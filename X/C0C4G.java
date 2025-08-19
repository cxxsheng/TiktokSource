package X;

import Y.AConsumerS94S0100000_6;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.awemeplay.api.LiveVideoCommentApi;
import com.bytedance.android.live.liveinteract.awemeplay.model.VideoTab;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0211100_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C4G, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C4G extends ViewModel {
    public final MutableLiveData<C0C4L> a = new MutableLiveData<>();
    public final MutableLiveData<C0C4H> b = new MutableLiveData<>();
    public final MutableLiveData<VideoTab> c = new MutableLiveData<>();
    public final CompositeDisposable d = new CompositeDisposable();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.d.dispose();
    }

    public final void Yk1(AbstractC311560C3b action) {
        IRoom value;
        long jLongValue;
        Observable<C941030aUE<C311980C4r>> observableVideoShare;
        Disposable disposableSubscribe;
        IRoom value2;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C311550C3a) {
            this.a.setValue(C0C4S.LIZ);
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value2 = room.getValue()) != null) {
                Observable<C941030aUE<C0C4I>> observableVideoTab = ((LiveVideoCommentApi) LiveClient.get().getService(LiveVideoCommentApi.class)).videoTab(value2.getId());
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Disposable disposableSubscribe2 = observableVideoTab.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 65), 31), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 66), 31));
                if (disposableSubscribe2 != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe2, this.d);
                    return;
                }
                return;
            }
            this.a.setValue(C0C4T.LIZ);
            return;
        }
        if (!(action instanceof C311720C3r)) {
            return;
        }
        C311720C3r c311720C3r = (C311720C3r) action;
        C0C4H c0c4h = c311720C3r.LIZ;
        int i = c311720C3r.LIZIZ;
        boolean z = c311720C3r.LIZJ;
        this.a.setValue(C0C4R.LIZ);
        InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
        if (room2 == null || (value = room2.getValue()) == null) {
            return;
        }
        long id = value.getId();
        Long lLIZIZ = c0c4h.LIZIZ();
        if (lLIZIZ == null) {
            return;
        }
        long jLongValue2 = lLIZIZ.longValue();
        Long lLIZJ = c0c4h.LIZJ();
        if (lLIZJ != null) {
            jLongValue = lLIZJ.longValue();
        } else {
            jLongValue = 0;
        }
        LiveVideoCommentApi liveVideoCommentApi = (LiveVideoCommentApi) LiveClient.get().getService(LiveVideoCommentApi.class);
        if (liveVideoCommentApi == null || (observableVideoShare = liveVideoCommentApi.videoShare(id, jLongValue2, jLongValue, i)) == null) {
            return;
        }
        C1637570sbg c1637570sbg2 = RxUtil.LIZ;
        Observable<R> observableCompose = observableVideoShare.compose(new C945080aal());
        if (observableCompose == 0 || (disposableSubscribe = observableCompose.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS0S0211100_6(this, id, z, c0c4h, i, 0), 31), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 67), 31))) == null) {
            return;
        }
        RxUtilKt.LIZIZ(disposableSubscribe, this.d);
    }
}
