package com.bytedance.android.livesdk.gift.platform.core.preview;

import X.C1486800ogV;
import X.C1635670sYc;
import X.C1643170ski;
import X.C1643180skj;
import X.C1643510slG;
import X.C1644810snM;
import X.C17HY;
import X.C21231817w9;
import X.C21232417wF;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.gift.model.GiftUGCChangeResponse;
import com.bytedance.android.livesdk.gift.model.GiftUGCPoolResponse;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonParseException;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS619S0200000_43;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONException;

/* loaded from: classes39.dex */
public final class InteractGiftRepository {
    public List<C21232417wF> LIZ = new ArrayList();
    public List<C21232417wF> LIZIZ = new ArrayList();
    public List<Long> LIZJ = new ArrayList();
    public List<Long> LIZLLL = new ArrayList();
    public final CompositeDisposable LJ = new CompositeDisposable();
    public final RequestTimer LJFF = new RequestTimer();
    public int LJI = 1;
    public int LJII = 1;
    public final int LJIIIIZZ = ((Number) C1643510slG.LJJ.getValue(null, C1643510slG.LIZ[22])).intValue();

    public final void LIZJ(int i, Function2<? super List<C21232417wF>, ? super List<C21232417wF>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i2 = this.LJI;
        if (i2 > 1 && this.LJII != i2) {
            this.LJII = i2;
            LIZLLL(i, i2, new ALambdaS619S0200000_43((Function2) callback, (Function2<? super List<C21232417wF>, ? super List<C21232417wF>, Unit>) this, (InteractGiftRepository) 2));
        }
    }

    public static List LJ(List list, List other) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            Iterator it2 = other.iterator();
            while (true) {
                if (it2.hasNext()) {
                    Object next = it2.next();
                    if (((C21232417wF) next).LIZ == jLongValue) {
                        if (next != null) {
                            arrayList.add(next);
                        }
                    }
                }
            }
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        Intrinsics.checkNotNullParameter(mutableList, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(mutableList);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : other) {
            if (!mutableList.contains(obj)) {
                arrayList3.add(obj);
            }
        }
        arrayList2.addAll(arrayList3);
        return arrayList2;
    }

    public final void LIZLLL(final int i, final int i2, final Function2<? super List<C21232417wF>, ? super List<C21232417wF>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("page", Integer.valueOf(i2).toString());
        Integer num = 1;
        c1635670sYc.LIZ("fetch_from", num.toString());
        c1635670sYc.LIZ("count", Integer.valueOf(this.LJIIIIZZ).toString());
        Integer num2 = 0;
        c1635670sYc.LIZ("room_id", num2.toString());
        RxUtilKt.LIZIZ(RxUtilKt.LJ(((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/gift/ugc/pool/", TypesJVMKt.getJavaType(Reflection.typeOf(GiftUGCPoolResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ)).subscribe(new AConsumerS130S0100000_43((Function1) new Function1<ExtraResponse<GiftUGCPoolResponse, Extra>, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.core.preview.InteractGiftRepository$fetchUGCGiftList$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ExtraResponse<GiftUGCPoolResponse, Extra> extraResponse) throws JSONException {
                ArrayList arrayList;
                ArrayList arrayList2;
                ExtraResponse<GiftUGCPoolResponse, Extra> extraResponse2 = extraResponse;
                InteractGiftRepository interactGiftRepository = this.this$0;
                List<? extends IGift> list = extraResponse2.LIZJ.b;
                if (list != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(C21231817w9.LIZ((IGift) it.next()));
                    }
                } else {
                    arrayList = new ArrayList();
                }
                interactGiftRepository.LIZ = arrayList;
                InteractGiftRepository interactGiftRepository2 = this.this$0;
                List<? extends IGift> list2 = extraResponse2.LIZJ.c;
                if (list2 != null) {
                    arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(C21231817w9.LIZ((IGift) it2.next()));
                    }
                } else {
                    arrayList2 = new ArrayList();
                }
                interactGiftRepository2.LIZIZ = arrayList2;
                InteractGiftRepository interactGiftRepository3 = this.this$0;
                List<Long> arrayList3 = extraResponse2.LIZJ.d;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList<>();
                }
                interactGiftRepository3.LIZJ = arrayList3;
                InteractGiftRepository interactGiftRepository4 = this.this$0;
                List<Long> arrayList4 = extraResponse2.LIZJ.e;
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList<>();
                }
                interactGiftRepository4.LIZLLL = arrayList4;
                InteractGiftRepository interactGiftRepository5 = this.this$0;
                interactGiftRepository5.LIZ = InteractGiftRepository.LJ(interactGiftRepository5.LIZJ, interactGiftRepository5.LIZ);
                InteractGiftRepository interactGiftRepository6 = this.this$0;
                interactGiftRepository6.LJI = i2 + 1;
                callback.invoke(interactGiftRepository6.LIZ, interactGiftRepository6.LIZIZ);
                if (i == 1) {
                    List<C21232417wF> list3 = this.this$0.LIZIZ;
                    ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                    Iterator<C21232417wF> it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList5.add(Long.valueOf(it3.next().LIZIZ));
                    }
                    ((AssetsService) C1486800ogV.LIZ(AssetsService.class)).wa1(7, "fetchUGCGiftList", arrayList5, true);
                }
                return Unit.INSTANCE;
            }
        }, 198), new AConsumerS130S0100000_43((Function1) AFLambdaS358S0000000_6.get$arr$(225), 198)), this.LJ);
    }

    public final void LIZIZ(List<Long> topGiftIds, List<Long> dislikeGiftIds, int i, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(topGiftIds, "topGiftIds");
        Intrinsics.checkNotNullParameter(dislikeGiftIds, "dislikeGiftIds");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((Boolean) C1643510slG.LJIJJ.getValue(null, C1643510slG.LIZ[19])).booleanValue()) {
            Disposable disposable = this.LJFF.LIZ;
            if (disposable != null && !disposable.isDisposed()) {
                RequestTimer requestTimer = this.LJFF;
                requestTimer.getClass();
                requestTimer.LIZJ = topGiftIds;
                requestTimer.LIZLLL = dislikeGiftIds;
                requestTimer.LJ = i;
                requestTimer.LJFF = callback;
                return;
            }
            RequestTimer requestTimer2 = this.LJFF;
            requestTimer2.getClass();
            requestTimer2.LIZJ = topGiftIds;
            requestTimer2.LIZLLL = dislikeGiftIds;
            requestTimer2.LJ = i;
            requestTimer2.LJFF = callback;
            RequestTimer requestTimer3 = this.LJFF;
            Function4<List<? extends Long>, List<? extends Long>, Integer, Function0<? extends Unit>, Unit> function4 = new Function4<List<? extends Long>, List<? extends Long>, Integer, Function0<? extends Unit>, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.core.preview.InteractGiftRepository$changeUGCGiftList$1
                {
                    super(4);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends Long> list, List<? extends Long> list2, Integer num, Function0<? extends Unit> function0) {
                    List<? extends Long> finalTopIds = list;
                    List<? extends Long> finalDislikeIds = list2;
                    int iIntValue = num.intValue();
                    Function0<? extends Unit> finalCallback = function0;
                    Intrinsics.checkNotNullParameter(finalTopIds, "finalTopIds");
                    Intrinsics.checkNotNullParameter(finalDislikeIds, "finalDislikeIds");
                    Intrinsics.checkNotNullParameter(finalCallback, "finalCallback");
                    this.this$0.LIZ(finalTopIds, finalDislikeIds, iIntValue, finalCallback);
                    return Unit.INSTANCE;
                }
            };
            requestTimer3.getClass();
            requestTimer3.LIZ = Observable.timer(requestTimer3.LIZIZ, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43((Function4) function4, (Function4<? super List<Long>, ? super List<Long>, ? super Integer, ? super Function0<Unit>, Unit>) requestTimer3, (RequestTimer) 80), 197));
            return;
        }
        LIZ(topGiftIds, dislikeGiftIds, i, callback);
    }

    public final void LIZ(List<Long> list, List<Long> list2, int i, Function0<Unit> function0) {
        String json;
        String json2;
        try {
            json = GsonProtectorUtils.toJson(GsonHelper.get(), list);
            Intrinsics.checkNotNull(json);
        } catch (JsonParseException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.pre2.int114", "maidstj", "com/google/gson/JsonParseException", ProfileManager.VERSION);
            json = "";
        }
        try {
            json2 = GsonProtectorUtils.toJson(GsonHelper.get(), list2);
            Intrinsics.checkNotNull(json2);
        } catch (JsonParseException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.gi.pla.co.pre2.int114", "maidstj", "com/google/gson/JsonParseException", ProfileManager.VERSION);
            json2 = "";
        }
        C17HY c17hy = C17HY.LIZ;
        C1643170ski c1643170ski = new C1643170ski();
        c17hy.getClass();
        C1644810snM c1644810snM = new C1644810snM(c1643170ski.LJ);
        c1644810snM.LIZ("fetch_from", Integer.valueOf(i).toString());
        c1644810snM.LIZ("gift_ids", "");
        c1644810snM.LIZ("top_gift_ids", json);
        c1644810snM.LIZ("dislike_gift_ids", json2);
        INetworkService iNetworkService = (INetworkService) C1486800ogV.LIZ(INetworkService.class);
        INetworkService.Biz biz = INetworkService.Biz.Revenue;
        Observable observableLJ = RxUtilKt.LJ(iNetworkService.o1(biz, "/webcast/gift/ugc/change/", TypesJVMKt.getJavaType(Reflection.typeOf(GiftUGCChangeResponse.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI));
        C1643180skj c1643180skj = new C1643180skj();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        Integer num = 0;
        c1635670sYc.LIZ("page", num.toString());
        Integer num2 = 1;
        c1635670sYc.LIZ("fetch_from", num2.toString());
        Integer num3 = 0;
        c1635670sYc.LIZ("count", num3.toString());
        Integer num4 = 0;
        c1635670sYc.LIZ("room_id", num4.toString());
        RxUtilKt.LIZIZ(observableLJ.flatMap(new AFunctionS475S0100000_43((Function1) new ALambdaS899S0100000_15(RxUtilKt.LJ(((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(biz, "/webcast/gift/ugc/pool/", TypesJVMKt.getJavaType(Reflection.typeOf(GiftUGCPoolResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ)), (Observable<ExtraResponse<GiftUGCPoolResponse, Extra>>) 402), 48)).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(this, (InteractGiftRepository) function0, (Function0<Unit>) 79), 198), new AConsumerS130S0100000_43((Function1) AFLambdaS358S0000000_6.get$arr$(224), 198)), this.LJ);
    }
}
