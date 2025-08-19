package X;

import com.ss.android.ugc.aweme.discover.model.IAwemeList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ymt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC888680Ymt<T extends IAwemeList> extends C0Z3G<Aweme, T> {
    public abstract Observable<T> LJIJJ();

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public boolean isHasMore() {
        T t2 = this.mData;
        if (t2 == null || t2.getIHasMore() != 1) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        List<Aweme> iAwemeList;
        T t2 = this.mData;
        if (t2 == null || (iAwemeList = t2.getIAwemeList()) == null) {
            return new ArrayList();
        }
        return iAwemeList;
    }

    public final void LJIIZILJ() throws Throwable {
        Single.fromObservable(LJIJJ()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((SingleObserver) new SingleObserver<T>(this) { // from class: X.0Ymc
            public final /* synthetic */ AbstractC888680Ymt<T> a;

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            {
                this.a = this;
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                AbstractC888680Ymt<T> abstractC888680Ymt = this.a;
                abstractC888680Ymt.mIsLoading = false;
                List<InterfaceC410620Fwf> list = abstractC888680Ymt.mNotifyListeners;
                if (list != null) {
                    Iterator<InterfaceC410620Fwf> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().onFailed((Exception) e);
                    }
                }
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(Object obj) {
                IAwemeList t2 = (IAwemeList) obj;
                Intrinsics.checkNotNullParameter(t2, "t");
                AbstractC888680Ymt<T> abstractC888680Ymt = this.a;
                abstractC888680Ymt.mIsLoading = false;
                abstractC888680Ymt.handleData(t2);
                List<InterfaceC410620Fwf> list = this.a.mNotifyListeners;
                if (list != null) {
                    Iterator<InterfaceC410620Fwf> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().onSuccess();
                    }
                }
            }
        });
    }

    @Override // X.AbstractC1023460cdB
    public void loadMoreList(Object... params) throws Throwable {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIZILJ();
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) throws Throwable {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIZILJ();
    }

    @Override // X.C0G80
    /* renamed from: LJIL */
    public void handleData(T t2) {
        List<Aweme> iAwemeList;
        List<Aweme> arrayList;
        T t3;
        if (t2 != null) {
            iAwemeList = t2.getIAwemeList();
        } else {
            iAwemeList = null;
        }
        T t4 = this.mData;
        if (t4 == null || (arrayList = t4.getIAwemeList()) == null) {
            arrayList = new ArrayList<>();
        }
        if (iAwemeList != null && !iAwemeList.isEmpty()) {
            if (this.mListQueryType != 1) {
                Iterator<Aweme> it = iAwemeList.iterator();
                while (it.hasNext()) {
                    if (arrayList.indexOf(it.next()) >= 0) {
                        it.remove();
                    }
                }
            }
            int i = this.mListQueryType;
            if (i != 1) {
                if (i == 4) {
                    List<Aweme> iAwemeList2 = this.mData.getIAwemeList();
                    if (iAwemeList2 != null) {
                        iAwemeList2.addAll(iAwemeList);
                    }
                    this.mData.updateData(t2);
                    return;
                }
                return;
            }
            this.mData = t2;
            return;
        }
        if (this.mListQueryType == 1) {
            this.mData = t2;
            if (t2 != null) {
                t2.setIHasMore(0);
            }
        }
        if (this.mListQueryType != 2 && (t3 = this.mData) != null) {
            t3.setIHasMore(0);
        }
    }
}
