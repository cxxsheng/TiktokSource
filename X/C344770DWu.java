package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.shopping.commentfeed.model.CommentListResponse;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DWu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344770DWu extends ViewModel {
    public int c;
    public final MutableLiveData<List<PromotionProductCommentDTO>> a = new MutableLiveData<>();
    public final MutableLiveData<Pair<Boolean, Integer>> b = new MutableLiveData<>();
    public boolean d = true;

    public final void Yk1(C0DX7 requestParam) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        C344780DWv.a.getClass();
        Observable<CommentListResponse> observableSubscribeOn = C344780DWv.b.request(requestParam).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        observableSubscribeOn.observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<CommentListResponse>() { // from class: X.0DWt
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
                this.a.getClass();
            }

            @Override // io.reactivex.Observer
            public final void onNext(CommentListResponse commentListResponse) {
                CommentListResponse t2 = commentListResponse;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (t2.getStatusCode() == 0) {
                    C344780DWv c344780DWv = C344780DWv.a;
                    int cursor = t2.getCursor();
                    c344780DWv.getClass();
                    C344780DWv.d = cursor;
                    ArrayList arrayList = new ArrayList();
                    List<PromotionProductCommentDTO> value = this.a.a.getValue();
                    if (value != null) {
                        arrayList.addAll(value);
                    }
                    List<PromotionProductCommentDTO> comments = t2.getComments();
                    if (comments != null) {
                        arrayList.addAll(comments);
                    }
                    this.a.a.postValue(arrayList);
                    this.a.d = t2.getHasMore();
                    this.a.b.postValue(new Pair<>(Boolean.TRUE, Integer.valueOf(arrayList.size())));
                } else {
                    this.a.b.postValue(new Pair<>(Boolean.FALSE, 0));
                }
                this.a.getClass();
            }
        });
    }
}
