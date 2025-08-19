package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.teen.profile.api.TeenProfileApi;
import com.ss.android.ugc.aweme.teen.profile.subscribe.list.SubscribeUserListResp;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08mQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2259108mQ extends ViewModel {
    public final MutableLiveData<SubscribeUserListResp> a = new MutableLiveData<>();

    public final void LJLIL() {
        long cursor;
        AbstractC1515405pl<SubscribeUserListResp> abstractC1515405pl = new AbstractC1515405pl<SubscribeUserListResp>() { // from class: X.08mR
            @Override // X.AbstractC1515405pl, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.a.setValue(null);
            }

            @Override // X.AbstractC1515405pl, io.reactivex.Observer
            public final void onNext(Object obj) {
                SubscribeUserListResp t2 = (SubscribeUserListResp) obj;
                Intrinsics.checkNotNullParameter(t2, "t");
                t2.setUserListRequestId();
                this.a.a.setValue(t2);
            }
        };
        SubscribeUserListResp value = this.a.getValue();
        if (value != null) {
            cursor = value.getCursor();
        } else {
            cursor = 0;
        }
        TeenProfileApi.LIZ.getClass();
        TeenProfileApi.Companion.LIZ().subscribeAuthor(cursor, 10L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(abstractC1515405pl);
    }
}
