package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.LongSparseArray;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.CouponDetail;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.CouponListResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.CouponStatusInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.FansGroupCouponApi;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.MultiCouponStatusResponse;
import com.ss.android.ugc.aweme.im.sdk.common.ListViewModel;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cdj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2239161Cdj extends ListViewModel<CouponDetail> {
    public Context e;
    public long h;
    public boolean k;
    public long f = -1;
    public long g = -1;
    public final long i = 20;
    public boolean j = true;
    public final ArrayList<CouponDetail> l = new ArrayList<>();

    /* renamed from: m, reason: collision with root package name */
    public final String f4646m = "CouponListModel";

    public final void kl1(final boolean z) {
        long j = 0;
        if (this.g >= 0 && this.f >= 0) {
            if (z) {
                j = this.h;
            }
            FansGroupCouponApi.LIZ.getClass();
            Single.fromObservable(FansGroupCouponApi.Companion.LIZ().getGroupCouponList(this.g, this.f, j, this.i)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<CouponListResponse>() { // from class: X.1Cdh
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.a.bl1().LIZIZ(e);
                    String str = this.a.f4646m;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getGroupCouponList isLoadMore = ");
                    sb.append(z);
                    sb.append(" Throwable = ");
                    sb.append(e);
                    IMLog.e(str, StringBuilderCache.release(sb));
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(CouponListResponse couponListResponse) {
                    List<CouponDetail> value;
                    CouponListResponse result = couponListResponse;
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (result.status_code != 0) {
                        C398470Fd4.LIZ(this.a.e, result.status_msg);
                        return;
                    }
                    Long nextCursor = result.getNextCursor();
                    if (nextCursor != null) {
                        this.a.h = nextCursor.longValue();
                    }
                    Boolean hasMore = result.getHasMore();
                    if (hasMore != null) {
                        this.a.j = hasMore.booleanValue();
                    }
                    List<CouponDetail> listLJJLIIIJLLLLLLLZ = result.LJJLIIIJLLLLLLLZ();
                    List<CouponDetail> listLJJLIIIJLJLI = result.LJJLIIIJLJLI();
                    if (this.a.Yk1().getValue() == null) {
                        this.a.Yk1().setValue(new ArrayList());
                    }
                    if (!z) {
                        List<CouponDetail> value2 = this.a.Yk1().getValue();
                        if (value2 != null) {
                            value2.clear();
                        }
                        this.a.k = false;
                    }
                    if (listLJJLIIIJLLLLLLLZ != null && (!listLJJLIIIJLLLLLLLZ.isEmpty()) && (value = this.a.Yk1().getValue()) != null) {
                        value.addAll(CollectionsKt___CollectionsKt.toMutableList((Collection) listLJJLIIIJLLLLLLLZ));
                    }
                    if (listLJJLIIIJLJLI != null && (!listLJJLIIIJLJLI.isEmpty())) {
                        if (!this.a.k) {
                            CouponDetail couponDetail = new CouponDetail();
                            couponDetail.setShowType(2);
                            List<CouponDetail> value3 = this.a.Yk1().getValue();
                            if (value3 != null) {
                                value3.add(couponDetail);
                            }
                            this.a.k = true;
                        }
                        List<CouponDetail> value4 = this.a.Yk1().getValue();
                        if (value4 != null) {
                            value4.addAll(CollectionsKt___CollectionsKt.toMutableList((Collection) listLJJLIIIJLJLI));
                        }
                    }
                    if (z) {
                        C1AZ8<CouponDetail> c1az8Al1 = this.a.al1();
                        C2239161Cdj c2239161Cdj = this.a;
                        c1az8Al1.LIZJ = c2239161Cdj.j;
                        c2239161Cdj.al1().LIZLLL();
                        return;
                    }
                    C1AZ8<CouponDetail> c1az8Bl1 = this.a.bl1();
                    C2239161Cdj c2239161Cdj2 = this.a;
                    c1az8Bl1.LIZJ = c2239161Cdj2.j;
                    c2239161Cdj2.bl1().LIZLLL();
                }
            });
        }
    }

    public final void ll1(boolean z) {
        if (z) {
            kl1(false);
            return;
        }
        if (this.g < 0 || this.l.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<CouponDetail> it = this.l.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            CouponDetail next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            CouponDetail couponDetail = next;
            C577130MdY c577130MdY = new C577130MdY();
            c577130MdY.LIZ(couponDetail.getCouponMetaId());
            c577130MdY.LIZIZ(couponDetail.getServerMessageId());
            arrayList.add(c577130MdY);
        }
        FansGroupCouponApi.LIZ.getClass();
        Single.fromObservable(FansGroupCouponApi.Companion.LIZ().getCouponStatus(this.g, GsonUtil.LJIIJJI(arrayList))).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<MultiCouponStatusResponse>() { // from class: X.1Cdi
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                String str = this.a.f4646m;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onResumeRefreshModels Throwable = ");
                sb.append(e);
                IMLog.e(str, StringBuilderCache.release(sb));
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(MultiCouponStatusResponse multiCouponStatusResponse) {
                CouponStatusInfo[] couponStatusList;
                MultiCouponStatusResponse result = multiCouponStatusResponse;
                Intrinsics.checkNotNullParameter(result, "result");
                if (result.status_code == 0 && result.getCouponStatusList() != null && (couponStatusList = result.getCouponStatusList()) != null && couponStatusList.length != 0) {
                    LongSparseArray longSparseArray = new LongSparseArray();
                    CouponStatusInfo[] couponStatusList2 = result.getCouponStatusList();
                    if (couponStatusList2 != null) {
                        for (CouponStatusInfo couponStatusInfo : couponStatusList2) {
                            longSparseArray.put(couponStatusInfo.getServerMessageId(), couponStatusInfo);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    List<CouponDetail> value = this.a.Yk1().getValue();
                    if (value != null) {
                        for (CouponDetail couponDetail2 : value) {
                            CouponStatusInfo couponStatusInfo2 = (CouponStatusInfo) longSparseArray.get(couponDetail2.getServerMessageId());
                            if (couponStatusInfo2 != null) {
                                couponDetail2.setCouponStatus(couponStatusInfo2.getCouponStatus());
                                if (!TextUtils.isEmpty(couponStatusInfo2.getShowExpireTime())) {
                                    couponDetail2.setShowExpireTime(couponStatusInfo2.getShowExpireTime());
                                }
                                arrayList2.add(couponDetail2);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        EventBusWrapper.post(new C577090MdU((CouponDetail[]) arrayList2.toArray(new CouponDetail[0])));
                    }
                    C1AZ8<CouponDetail> c1az8Bl1 = this.a.bl1();
                    C2239161Cdj c2239161Cdj = this.a;
                    c1az8Bl1.LIZJ = c2239161Cdj.j;
                    c2239161Cdj.bl1().LIZLLL();
                } else {
                    C398470Fd4.LIZ(this.a.e, result.status_msg);
                }
                this.a.l.clear();
            }
        });
    }
}
