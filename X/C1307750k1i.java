package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.teen.profile.api.TeenProfileApi;
import com.ss.android.ugc.aweme.teen.profile.intro.datamodel.TeenNewUserIntroAgeResp;
import com.ss.android.ugc.aweme.teen.profile.intro.viewmodel.Status;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k1i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307750k1i {
    public final TeenProfileApi LIZ;
    public final WeakReference<FragmentActivity> LIZIZ;

    public final void LIZ() {
        this.LIZ.getTeenGuidePageInfo().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<TeenNewUserIntroAgeResp>() { // from class: X.0k2A
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C1308050k2C c1308050k2CLIZ = C08C7.LIZ(this.a.LIZIZ.get());
                if (c1308050k2CLIZ != null) {
                    c1308050k2CLIZ.a.setValue(new C777770UWe<>(null, Status.RESP_ERR));
                }
            }

            @Override // io.reactivex.Observer
            public final void onNext(TeenNewUserIntroAgeResp resp) {
                Intrinsics.checkNotNullParameter(resp, "resp");
                C1308050k2C c1308050k2CLIZ = C08C7.LIZ(this.a.LIZIZ.get());
                if (c1308050k2CLIZ != null) {
                    c1308050k2CLIZ.a.setValue(new C777770UWe<>(resp, Status.SUCCESS));
                }
            }
        });
    }

    public C1307750k1i(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        TeenProfileApi.LIZ.getClass();
        this.LIZ = TeenProfileApi.Companion.LIZ();
        this.LIZIZ = new WeakReference<>(fragmentActivity);
    }
}
