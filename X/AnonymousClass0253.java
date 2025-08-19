package X;

import X.C437901gM;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.visitor.impl.network.VisitorNetworkApi;
import com.ss.ugc.aweme.visitor.impl.ui.model.UserProfileInfoResponse;
import com.ss.ugc.aweme.visitor.impl.ui.presenter.VisitorProfileViewModel$fetchUserInfo$disposable$2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0253, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0253 extends ViewModel {
    public final List<C1190940gzJ> a = new ArrayList();
    public final CompositeDisposable b = new CompositeDisposable();
    public final MutableLiveData<User> c = new MutableLiveData<>();
    public LogPbBean d;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.b.dispose();
    }

    public final void Yk1() {
        Observable<UserProfileInfoResponse> observableObserveOn = VisitorNetworkApi.LIZ.fetchUserProfileInfo().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<UserProfileInfoResponse, Unit> function1 = new Function1<UserProfileInfoResponse, Unit>() { // from class: com.ss.ugc.aweme.visitor.impl.ui.presenter.VisitorProfileViewModel$fetchUserInfo$disposable$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UserProfileInfoResponse userProfileInfoResponse) {
                User userLIZ;
                UserProfileInfoResponse userProfileInfoResponse2 = userProfileInfoResponse;
                C437901gM c437901gMLJJLIIIJLJLI = userProfileInfoResponse2.LJJLIIIJLJLI();
                if (c437901gMLJJLIIIJLJLI != null) {
                    userLIZ = c437901gMLJJLIIIJLJLI.LIZ();
                } else {
                    userLIZ = null;
                }
                this.this$0.c.setValue(userLIZ);
                this.this$0.d = userProfileInfoResponse2.getLogPb();
                return Unit.INSTANCE;
            }
        };
        Consumer<? super UserProfileInfoResponse> consumer = new Consumer(function1) { // from class: X.0254
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(function1, "function");
                this.a = function1;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.a.invoke(obj);
            }
        };
        final VisitorProfileViewModel$fetchUserInfo$disposable$2 visitorProfileViewModel$fetchUserInfo$disposable$2 = (VisitorProfileViewModel$fetchUserInfo$disposable$2) new Function1<Throwable, Unit>() { // from class: com.ss.ugc.aweme.visitor.impl.ui.presenter.VisitorProfileViewModel$fetchUserInfo$disposable$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                return Unit.INSTANCE;
            }
        };
        this.b.add(observableObserveOn.subscribe(consumer, new Consumer(visitorProfileViewModel$fetchUserInfo$disposable$2) { // from class: X.0254
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(visitorProfileViewModel$fetchUserInfo$disposable$2, "function");
                this.a = visitorProfileViewModel$fetchUserInfo$disposable$2;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.a.invoke(obj);
            }
        }));
    }
}
