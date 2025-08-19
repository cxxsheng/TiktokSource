package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0hl1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1220520hl1 extends ViewModel {
    public Map<ListenableFuture, MutableLiveData<LiveDataWrapper>> a;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a = null;
    }

    public final MutableLiveData Yk1(ListenableFuture listenableFuture) {
        if (this.a == null) {
            this.a = new HashMap();
        }
        MutableLiveData mutableLiveData = (MutableLiveData) ((HashMap) this.a).get(listenableFuture);
        if (mutableLiveData == null) {
            final MutableLiveData mutableLiveData2 = new MutableLiveData();
            Futures.addCallback(listenableFuture, new FutureCallback<Object>() { // from class: X.0lFP
                @Override // com.google.common.util.concurrent.FutureCallback
                public final void onFailure(Throwable th) {
                    mutableLiveData2.setValue(LiveDataWrapper.LIZ(LiveDataWrapper.STATUS.ERROR, th));
                }

                @Override // com.google.common.util.concurrent.FutureCallback
                public final void onSuccess(Object obj) {
                    mutableLiveData2.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.SUCCESS, obj));
                }
            }, MainThreadExecutor.INSTANCE);
            ((HashMap) this.a).put(listenableFuture, mutableLiveData2);
            return mutableLiveData2;
        }
        return mutableLiveData;
    }
}
