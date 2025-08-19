package X;

import Y.AConsumerS100S0100000_13;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.following.reminder.FollowSetUpdateApi;
import com.ss.android.ugc.aweme.following.reminder.bean.FollowBellPushListResp;
import com.ss.android.ugc.aweme.following.reminder.bean.UpdateSettingDataType;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Los, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C558670Los extends ViewModel {
    public Disposable d;
    public final NextLiveData<List<C556320Ll5>> a = new NextLiveData<>();
    public final NextLiveData<Integer> b = new NextLiveData<>();
    public final NextLiveData<C556320Ll5> c = new NextLiveData<>();
    public final List<User> e = new ArrayList();
    public final List<User> f = new ArrayList();
    public final C556330Ll6 g = new C05GQ() { // from class: X.0Ll6
        @Override // X.C05GQ
        public final void LIZ(C556320Ll5 data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.LIZ.c.setValue(data);
        }
    };

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Disposable disposable;
        super.onCleared();
        Disposable disposable2 = this.d;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.d) != null) {
            disposable.dispose();
        }
    }

    public final void init() {
        this.b.setValue(1);
        FollowSetUpdateApi.LIZ.getClass();
        Observable<FollowBellPushListResp> observableOnErrorResumeNext = C1104720ekF.LIZ().getBellPushList(0L, ProfileManager.VERSION, 2, 30).onErrorResumeNext(new ObservableSource() { // from class: X.0G7S
            @Override // io.reactivex.ObservableSource
            public final void subscribe(Observer<? super FollowBellPushListResp> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                FollowBellPushListResp followBellPushListResp = new FollowBellPushListResp(new ArrayList(), false, 0L);
                followBellPushListResp.status_code = -1;
                it.onNext(followBellPushListResp);
            }
        });
        Observable<FollowBellPushListResp> observableOnErrorResumeNext2 = C1104720ekF.LIZ().getBellPushList(0L, ProfileManager.VERSION, 1, 30).onErrorResumeNext(new ObservableSource() { // from class: X.0G7R
            @Override // io.reactivex.ObservableSource
            public final void subscribe(Observer<? super FollowBellPushListResp> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                FollowBellPushListResp followBellPushListResp = new FollowBellPushListResp(new ArrayList(), false, 0L);
                followBellPushListResp.status_code = -1;
                it.onNext(followBellPushListResp);
            }
        });
        final AFLambdaS426S0000000_13 aFLambdaS426S0000000_13 = AFLambdaS426S0000000_13.get$arr$(21);
        Observable observableZip = Observable.zip(observableOnErrorResumeNext, observableOnErrorResumeNext2, new BiFunction(aFLambdaS426S0000000_13) { // from class: X.0Lot
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS426S0000000_13, "function");
                this.LIZ = aFLambdaS426S0000000_13;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableZip, "zip(...)");
        this.d = RxExtKt.LIZ(observableZip).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 168), 30));
    }

    public final void Yk1() {
        ArrayList arrayList = new ArrayList();
        if (((ArrayList) this.e).size() > 0) {
            arrayList.add(new C556320Ll5(null, C840820Wrt.LIZJ().getString(R.string.__res_0x7f113212), true, UpdateSettingDataType.TITLE, null));
            Iterator it = ((ArrayList) this.e).iterator();
            while (it.hasNext()) {
                arrayList.add(new C556320Ll5((User) it.next(), null, true, UpdateSettingDataType.USER, this.g));
            }
        }
        if (((ArrayList) this.f).size() > 0) {
            arrayList.add(new C556320Ll5(null, C840820Wrt.LIZJ().getString(R.string.__res_0x7f113210), false, UpdateSettingDataType.TITLE, null));
            Iterator it2 = ((ArrayList) this.f).iterator();
            while (it2.hasNext()) {
                arrayList.add(new C556320Ll5((User) it2.next(), null, true, UpdateSettingDataType.USER, this.g, true));
            }
        }
        this.a.setValue(arrayList);
    }

    public final void Zk1(int i, boolean z, int i2, User user) {
        List<User> list;
        if (i != i2 && user != null) {
            if (!z) {
                list = this.e;
            } else {
                list = this.f;
            }
            Iterator<User> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (Intrinsics.areEqual(it.next().getUid(), user.getUid())) {
                    it.remove();
                    break;
                }
            }
            Yk1();
        }
    }
}
