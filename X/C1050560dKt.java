package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.ec.model.response.PromotionCommentActionDTO;
import com.bytedance.android.ec.model.response.PromotionCommentsDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dKt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050560dKt extends ViewModel implements InterfaceC1050640dL1 {
    public static final /* synthetic */ int i = 0;
    public C1051640dMd a;
    public boolean d;
    public int g;
    public final MutableLiveData<List<PromotionProductCommentDTO>> b = new MutableLiveData<>();
    public final MutableLiveData<Pair<Boolean, Integer>> c = new MutableLiveData<>();
    public boolean e = true;
    public int f = 1;
    public final HashMap<String, Boolean> h = new HashMap<>();

    @Override // X.InterfaceC1050640dL1
    public final boolean Kv0() {
        return this.e;
    }

    @Override // X.InterfaceC1050640dL1
    public final int Vl() {
        return this.f;
    }

    @Override // X.InterfaceC1050640dL1
    public final MutableLiveData<Pair<Boolean, Integer>> Wk0() {
        return this.c;
    }

    @Override // X.InterfaceC1050640dL1
    public final int hi() {
        return this.g;
    }

    @Override // X.InterfaceC1050640dL1
    public final <T> MutableLiveData<List<T>> p01() {
        MutableLiveData<List<T>> mutableLiveData = (MutableLiveData<List<T>>) this.b;
        Intrinsics.checkNotNull(mutableLiveData, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<kotlin.collections.List<T of com.ss.android.ugc.aweme.commerce.sdk.commentlist.viewmodel.ProductCommentViewModel.commentList>>");
        return mutableLiveData;
    }

    @Override // X.InterfaceC1050640dL1
    public final void UG(String commentId) {
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        this.h.put(commentId, Boolean.TRUE);
    }

    @Override // X.InterfaceC1050640dL1
    public final boolean Vx0(String commentId) {
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Boolean bool = this.h.get(commentId);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC1050640dL1
    public final void hD(C1050590dKw requestParam) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        if (this.d) {
            return;
        }
        this.f = 2;
        Yk1(requestParam);
    }

    public final void Yk1(C1050590dKw c1050590dKw) {
        this.d = true;
        c1050590dKw.LJIIIZ = 1;
        C1050550dKs.a.getClass();
        Observable<PromotionCommentsDTO> observableSubscribeOn = C1050550dKs.b.request(c1050590dKw).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        observableSubscribeOn.observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PromotionCommentsDTO>() { // from class: X.0dKy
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
                C1050560dKt c1050560dKt = this.a;
                c1050560dKt.d = false;
                c1050560dKt.c.postValue(new Pair<>(Boolean.FALSE, 0));
            }

            @Override // io.reactivex.Observer
            public final void onNext(PromotionCommentsDTO promotionCommentsDTO) {
                int size;
                PromotionCommentsDTO t2 = promotionCommentsDTO;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (t2.getStatusCode() == 0) {
                    ArrayList arrayList = new ArrayList();
                    List<PromotionProductCommentDTO> value = this.a.b.getValue();
                    if (value != null) {
                        arrayList.addAll(value);
                    }
                    List<PromotionProductCommentDTO> comments = t2.getComments();
                    if (comments != null) {
                        arrayList.addAll(comments);
                    }
                    C1051640dMd c1051640dMd = this.a.a;
                    if (c1051640dMd != null) {
                        c1051640dMd.LIZ(arrayList, null, null);
                    }
                    this.a.b.postValue(arrayList);
                    this.a.g = arrayList.size();
                    this.a.e = t2.getHasMore();
                    MutableLiveData<Pair<Boolean, Integer>> mutableLiveData = this.a.c;
                    Boolean boolValueOf = Boolean.valueOf(t2.getHasMore());
                    List<PromotionProductCommentDTO> comments2 = t2.getComments();
                    if (comments2 != null) {
                        size = comments2.size();
                    } else {
                        size = 0;
                    }
                    mutableLiveData.postValue(new Pair<>(boolValueOf, Integer.valueOf(size)));
                } else {
                    this.a.c.postValue(new Pair<>(Boolean.FALSE, 0));
                }
                this.a.d = false;
            }
        });
    }

    @Override // X.InterfaceC1050640dL1
    public final void jJ(C1050590dKw requestParam) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        if (this.d) {
            return;
        }
        this.b.postValue(new ArrayList());
        this.d = false;
        this.e = true;
        this.g = 0;
        this.h.clear();
        this.f = 1;
        Yk1(requestParam);
    }

    @Override // X.InterfaceC1050640dL1
    public final void h91(final C1030310coE requestParams, final Function1<? super C1030210co4, Unit> function1) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        C1050550dKs.a.getClass();
        Observable<PromotionCommentActionDTO> observableSubscribeOn = C1050550dKs.c.request(requestParams).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        observableSubscribeOn.observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PromotionCommentActionDTO>() { // from class: X.0coF
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onNext(PromotionCommentActionDTO promotionCommentActionDTO) {
                boolean z;
                long j;
                Object next;
                PromotionCommentActionDTO t2 = promotionCommentActionDTO;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (requestParams.LIZIZ == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (t2.getStatusCode() == 0) {
                    C1030310coE c1030310coE = requestParams;
                    if (z) {
                        j = c1030310coE.LIZJ + 1;
                    } else {
                        j = c1030310coE.LIZJ - 1;
                    }
                    List<PromotionProductCommentDTO> value = this.b.getValue();
                    if (value != null) {
                        C1030310coE c1030310coE2 = requestParams;
                        Iterator<T> it = value.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                Long id = ((PromotionProductCommentDTO) next).getId();
                                long j2 = c1030310coE2.LIZ;
                                if (id != null && id.longValue() == j2) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        PromotionProductCommentDTO promotionProductCommentDTO = (PromotionProductCommentDTO) next;
                        if (promotionProductCommentDTO != null) {
                            promotionProductCommentDTO.setLiked(Boolean.valueOf(z));
                            promotionProductCommentDTO.setLikes(Long.valueOf(j));
                        }
                    }
                    Function1<C1030210co4, Unit> function12 = function1;
                    if (function12 != null) {
                        String.valueOf(requestParams.LIZ);
                        function12.invoke(new C1030210co4(j, z, 8));
                        return;
                    }
                    return;
                }
                Function1<C1030210co4, Unit> function13 = function1;
                if (function13 == null) {
                    return;
                }
                String.valueOf(requestParams.LIZ);
                function13.invoke(new C1030210co4(requestParams.LIZJ, !z, 8));
            }
        });
    }
}
