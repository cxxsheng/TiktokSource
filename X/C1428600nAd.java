package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.annie.api.data.subscribe.BaseDataObsProvider;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

/* renamed from: X.0nAd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428600nAd extends BaseDataObsProvider<User> {
    public DataCenter b;
    public final Disposable c;

    public C1428600nAd() {
        this(0);
    }

    @Override // com.bytedance.android.annie.api.data.subscribe.BaseDataObsProvider, com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final String key() {
        return IStateObservingService.ObservableState.CurrentUser.LIZIZ.getKeyString();
    }

    @Override // X.InterfaceC1428420nAL
    public final void onRelease() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final Object LIZJ() {
        IUser currentUser;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Object obj;
        DataCenter dataCenter = this.b;
        if (dataCenter != null && (obj = dataCenter.get("data_user_in_room", (String) null)) != null) {
            return obj;
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User.getCurrentUser();
        } else {
            currentUser = null;
        }
        if (!(currentUser instanceof User)) {
            return null;
        }
        return currentUser;
    }

    public C1428600nAd(int i) {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Observable<IUser> observableObserveCurrentUser;
        Disposable disposableSubscribe = null;
        this.b = null;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (observableObserveCurrentUser = interfaceC1485280oe3User.observeCurrentUser()) != null) {
            observableObserveCurrentUser.observeOn(AndroidSchedulers.mainThread());
            disposableSubscribe = observableObserveCurrentUser.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 780), 340));
        }
        this.c = disposableSubscribe;
    }
}
