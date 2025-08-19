package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.ad.comment.fragment.api.AdCommentApi;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.AppAdCommentModel;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.DiggResultModel;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.FeedBackModel;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;

/* renamed from: X.0djv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066080djv extends ViewModel {
    public static final /* synthetic */ int k = 0;
    public boolean f;
    public final MutableLiveData<List<FeedBackModel>> a = new MutableLiveData<>();
    public final MutableLiveData<Pair<Boolean, Integer>> b = new MutableLiveData<>();
    public final MutableLiveData<Long> c = new MutableLiveData<>();
    public final MutableLiveData<AppAdCommentModel> d = new MutableLiveData<>();
    public final MutableLiveData<DiggResultModel> e = new MutableLiveData<>();
    public boolean g = true;
    public int h = 1;
    public int i = 1;
    public final HashMap<String, Boolean> j = new HashMap<>();

    public final void Yk1(C1066120djz requestParam) {
        this.f = true;
        C1066110djy c1066110djy = C1066100djx.LIZ;
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        Observable<AppAdCommentModel> observableSubscribeOn = C1066100djx.LIZ.request(requestParam).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        observableSubscribeOn.observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<AppAdCommentModel>() { // from class: X.0djw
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
                C1066080djv c1066080djv = this.a;
                c1066080djv.f = false;
                c1066080djv.b.postValue(new Pair<>(Boolean.FALSE, 0));
            }

            @Override // io.reactivex.Observer
            public final void onNext(AppAdCommentModel appAdCommentModel) {
                int size;
                AppAdCommentModel t2 = appAdCommentModel;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (t2.getCode() == 0) {
                    ArrayList arrayList = new ArrayList();
                    List<FeedBackModel> value = this.a.a.getValue();
                    if (value != null) {
                        arrayList.addAll(value);
                    }
                    List<FeedBackModel> feedBackList = t2.getFeedBackList();
                    if (feedBackList != null) {
                        arrayList.addAll(feedBackList);
                    }
                    this.a.a.postValue(arrayList);
                    this.a.d.postValue(t2);
                    C1066080djv c1066080djv = this.a;
                    c1066080djv.i++;
                    c1066080djv.g = t2.getHasMore();
                    C1066080djv c1066080djv2 = this.a;
                    MutableLiveData<Pair<Boolean, Integer>> mutableLiveData = c1066080djv2.b;
                    Boolean boolValueOf = Boolean.valueOf(c1066080djv2.g);
                    List<FeedBackModel> feedBackList2 = t2.getFeedBackList();
                    if (feedBackList2 != null) {
                        size = feedBackList2.size();
                    } else {
                        size = 0;
                    }
                    mutableLiveData.postValue(new Pair<>(boolValueOf, Integer.valueOf(size)));
                    this.a.c.postValue(Long.valueOf(t2.getTotal()));
                } else {
                    this.a.b.postValue(new Pair<>(Boolean.FALSE, 0));
                }
                this.a.f = false;
            }
        });
    }

    public final void Zk1(C1066120djz requestParam) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        if (this.f) {
            return;
        }
        this.a.postValue(new ArrayList());
        this.f = false;
        this.g = true;
        this.i = 1;
        this.j.clear();
        this.c.postValue(0L);
        this.h = 1;
        Yk1(requestParam);
    }

    public final void al1(final FeedBackModel feedBackModel) {
        int i;
        Intrinsics.checkNotNullParameter(feedBackModel, "feedBackModel");
        if (feedBackModel.getUserDigged()) {
            i = 2;
        } else {
            i = 1;
        }
        C1066110djy c1066110djy = C1066100djx.LIZ;
        int id = feedBackModel.getId();
        AdCommentApi.LIZ.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("feedback_id", id);
        jSONObject.put("action_type", i);
        AdCommentApi adCommentApi = C1066130dk0.LIZIZ;
        RequestBody requestBodyCreate = RequestBody.create(MediaType.get("application/json"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(...)");
        Observable<DiggResultModel> observableSubscribeOn = adCommentApi.praiseComment(requestBodyCreate).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        observableSubscribeOn.observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<DiggResultModel>() { // from class: X.0dju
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
                MutableLiveData<DiggResultModel> mutableLiveData = this.e;
                DiggResultModel diggResultModel = new DiggResultModel();
                diggResultModel.setCode(GeckoXAdapter.INVALID_BUCKET_ID);
                mutableLiveData.postValue(diggResultModel);
            }

            @Override // io.reactivex.Observer
            public final void onNext(DiggResultModel diggResultModel) {
                DiggResultModel t2 = diggResultModel;
                Intrinsics.checkNotNullParameter(t2, "t");
                feedBackModel.setDiggCount(t2.getDiggCount());
                feedBackModel.setUserDigged(t2.getUserDigged());
                t2.setFeedBackModel(feedBackModel);
                this.e.postValue(t2);
            }
        });
    }
}
