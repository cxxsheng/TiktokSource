package com.bytedance.android.ec.core.utils;

import X.C0D3Q;
import X.C329550CpC;
import Y.AComparatorS61S0000000_7;
import Y.AConsumerS95S0100000_7;
import Y.AFunctionS441S0100000_7;
import Y.AOSubscribeS8S1001000_7;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.widget.CenterBitmapImageSpan;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS0S1200002_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SpanUtil {
    public static final SpanUtil INSTANCE = new SpanUtil();
    public static final float IMAGE_MARGIN_RIGHT = 2.0f;
    public static final LRUCache<String, SoftReference<Bitmap>> bmpLruCache = new LRUCache<>(20);
    public static final LRUCache<String, Bitmap> lruCache = new LRUCache<>(20);

    public final int getFinalLineAveragePixel(Bitmap bitmap) {
        int height = bitmap.getHeight() - 1;
        int width = bitmap.getWidth();
        int i = width - 1;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i; i6++) {
            int iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmap, i6, height);
            i2 += ((-16777216) & iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel) >> 24;
            i5 += (16711680 & iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel) >> 16;
            i3 += (65280 & iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel) >> 8;
            i4 += iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel & 255;
        }
        return ((i2 / width) << 24) | ((i5 / width) << 16) | ((i3 / width) << 8) | (i4 / width);
    }

    private final Observable<C329550CpC> createBitmapTask(final ECUrlModel eCUrlModel, final int i) {
        Observable<C329550CpC> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0Ck7
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<C329550CpC> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                ECUrlModel eCUrlModel2 = eCUrlModel;
                final int i2 = i;
                ECFrescoHelper.loadBitmapSynchronized(eCUrlModel2, 0, 0, new ECFrescoHelper.ConsumerC() { // from class: X.0Ck8
                    @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.ConsumerC
                    public final void accept(Object obj) {
                        Bitmap bitmap = (Bitmap) obj;
                        if (!emitter.isDisposed()) {
                            if (bitmap == null) {
                                emitter.onError(new Throwable("load remote url fails"));
                            } else {
                                emitter.onNext(new C329550CpC(i2, null, bitmap));
                                emitter.onComplete();
                            }
                        }
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    private final Observable<C329550CpC> createBitmapTask(String str, int i) {
        Observable<C329550CpC> observableCreate = Observable.create(new AOSubscribeS8S1001000_7(str, i, 0));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public final void getPictureBitmap(String str, final Function1<? super Integer, Unit> getColor) {
        Intrinsics.checkNotNullParameter(getColor, "getColor");
        if (str != null) {
            INSTANCE.createBitmapTask(str, 0).map(new AFunctionS441S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(27), 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new Function1<Integer, Unit>() { // from class: com.bytedance.android.ec.core.utils.SpanUtil$getPictureBitmap$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    Integer num2 = num;
                    Function1<Integer, Unit> function1 = getColor;
                    Intrinsics.checkNotNull(num2);
                    function1.invoke(num2);
                    return Unit.INSTANCE;
                }
            }, 10), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(28), 10));
        }
    }

    public final Disposable buildPicturesTextSpan(List<? extends ECUrlModel> list, final String str, final float f, final float f2, final TextView tv, final Float f3) {
        Intrinsics.checkNotNullParameter(tv, "tv");
        tv.setText(str);
        int i = 0;
        if (list != null && !list.isEmpty()) {
            final ArrayList arrayList = new ArrayList();
            List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listFilterNotNull) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Observable<C329550CpC> observableCreateBitmapTask = INSTANCE.createBitmapTask((ECUrlModel) obj, i);
                if (observableCreateBitmapTask != null) {
                    arrayList2.add(observableCreateBitmapTask);
                }
                i = i2;
            }
            return Observable.zip(arrayList2, new AFunctionS441S0100000_7((Function1) new Function1<Object[], Unit>() { // from class: com.bytedance.android.ec.core.utils.SpanUtil.buildPicturesTextSpan.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr) {
                    C329550CpC c329550CpC;
                    Object[] rets = objArr;
                    Intrinsics.checkNotNullParameter(rets, "rets");
                    List listSortedWith = ArraysKt___ArraysKt.sortedWith(rets, new AComparatorS61S0000000_7(0));
                    List<Bitmap> list2 = arrayList;
                    for (Object obj2 : listSortedWith) {
                        if ((obj2 instanceof C329550CpC) && (c329550CpC = (C329550CpC) obj2) != null) {
                            list2.add(c329550CpC.LIZIZ);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new Function1<Unit, Unit>() { // from class: com.bytedance.android.ec.core.utils.SpanUtil.buildPicturesTextSpan.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Unit unit) {
                    SpanUtil.INSTANCE.loadBitmaps(arrayList, str, f, f2, tv, f3);
                    return Unit.INSTANCE;
                }
            }, 10), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.ec.core.utils.SpanUtil.buildPicturesTextSpan.4
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable th2 = th;
                    Intrinsics.checkNotNull(th2);
                    String message = th2.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    ECExceptionMonitor.ensureNotReachHere(th2, message);
                    return Unit.INSTANCE;
                }
            }, 10));
        }
        loadBitmaps(CollectionsKt__CollectionsKt.emptyList(), str, f, f2, tv, f3);
        return null;
    }

    public final Disposable buildPicturesTextSpanNew(String ritTagKey, Map<String, ? extends List<ECRitTag>> map, String str, float f, float f2, TextView tv) {
        Observable<C329550CpC> observableCreateBitmapTask;
        Intrinsics.checkNotNullParameter(ritTagKey, "ritTagKey");
        Intrinsics.checkNotNullParameter(tv, "tv");
        tv.setText(str);
        if (map != null) {
            List<ECRitTag> list = map.get(ritTagKey);
            int i = 0;
            if (list != null && !list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String firstIconUrl = ((ECRitTag) obj).getFirstIconUrl();
                    if (firstIconUrl != null && (observableCreateBitmapTask = INSTANCE.createBitmapTask(firstIconUrl, i)) != null) {
                        arrayList2.add(observableCreateBitmapTask);
                    }
                    i = i2;
                }
                return Observable.zip(arrayList2, new AFunctionS441S0100000_7((Function1) new ALambdaS891S0100000_7(arrayList, (List<C0D3Q>) 32), 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS0S1200002_7(arrayList, str, f, f2, tv, 0), 10), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.ec.core.utils.SpanUtil.buildPicturesTextSpanNew.4
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        Throwable th2 = th;
                        Intrinsics.checkNotNull(th2);
                        String message = th2.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        ECExceptionMonitor.ensureNotReachHere(th2, message);
                        return Unit.INSTANCE;
                    }
                }, 10));
            }
        }
        loadBitmaps(CollectionsKt__CollectionsKt.emptyList(), str, f, f2, tv, null);
        return null;
    }

    public final void loadBitmaps(List<Bitmap> list, String str, float f, float f2, TextView textView, Float f3) {
        int dp;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (Bitmap bitmap : list) {
            if (!bitmap.isRecycled()) {
                int iDip2Px = (int) com.bytedance.common.utility.UIUtils.dip2Px(textView.getContext(), f2);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, (int) (((iDip2Px * 1.0f) / bitmap.getHeight()) * bitmap.getWidth()), iDip2Px, true);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                SpannableString spannableString = new SpannableString(" ");
                Context context = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                CenterBitmapImageSpan centerBitmapImageSpan = new CenterBitmapImageSpan(context, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, -1, 0, 0);
                if (list.indexOf(bitmap) == list.size() - 1) {
                    centerBitmapImageSpan.setMarginRight(com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(Float.valueOf(f)));
                } else {
                    if (f3 != null) {
                        dp = com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(f3);
                    } else {
                        dp = com.bytedance.commerce.base.dimens.DimensUtilKt.getDp(Float.valueOf(IMAGE_MARGIN_RIGHT));
                    }
                    centerBitmapImageSpan.setMarginRight(dp);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, centerBitmapImageSpan, 0, 1, 17);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
        }
        if (str != null && str.length() > 0) {
            spannableStringBuilder.append((CharSequence) str);
        }
        textView.setText(spannableStringBuilder);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
    
        if (r4.isEmpty() != false) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.disposables.Disposable buildPicturesTextSpanNewOpt(java.lang.String r13, java.util.Map<java.lang.String, ? extends java.util.List<com.bytedance.android.ec.model.response.ECRitTag>> r14, java.lang.String r15, float r16, float r17, android.widget.TextView r18) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.utils.SpanUtil.buildPicturesTextSpanNewOpt(java.lang.String, java.util.Map, java.lang.String, float, float, android.widget.TextView):io.reactivex.disposables.Disposable");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Disposable buildPicturesTextSpanNewPartialCached(String ritTagKey, Map<String, ? extends List<ECRitTag>> map, String str, float f, float f2, TextView tv) {
        Observable<C329550CpC> observableCreateBitmapTask;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(ritTagKey, "ritTagKey");
        Intrinsics.checkNotNullParameter(tv, "tv");
        tv.setText(str);
        if (map != null) {
            List<ECRitTag> list = map.get(ritTagKey);
            int i = 0;
            if (list != null && !list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    String firstIconUrl = ((ECRitTag) it.next()).getFirstIconUrl();
                    if (firstIconUrl != null) {
                        arrayList.add(firstIconUrl);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    SoftReference softReference = (SoftReference) bmpLruCache.LIZIZ(it2.next());
                    if (softReference != null && (bitmap = (Bitmap) softReference.get()) != null && (!bitmap.isRecycled())) {
                        arrayList2.add(bitmap);
                    }
                }
                if (arrayList2.size() == arrayList.size()) {
                    loadBitmaps(arrayList2, str, f, f2, tv, null);
                    return null;
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String firstIconUrl2 = ((ECRitTag) obj).getFirstIconUrl();
                    if (firstIconUrl2 != null && (observableCreateBitmapTask = INSTANCE.createBitmapTask(firstIconUrl2, i)) != null) {
                        arrayList4.add(observableCreateBitmapTask);
                    }
                    i = i2;
                }
                return Observable.zip(arrayList4, new AFunctionS441S0100000_7((Function1) new ALambdaS891S0100000_7(arrayList3, (List<C0D3Q>) 34), 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS0S1200002_7(arrayList3, str, f, f2, tv, 2), 10), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.ec.core.utils.SpanUtil.buildPicturesTextSpanNewPartialCached.3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        Throwable th2 = th;
                        Intrinsics.checkNotNull(th2);
                        String message = th2.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        ECExceptionMonitor.ensureNotReachHere(th2, message);
                        return Unit.INSTANCE;
                    }
                }, 10));
            }
        }
        loadBitmaps(CollectionsKt__CollectionsKt.emptyList(), str, f, f2, tv, null);
        return null;
    }

    public final Disposable buildPicturesTextSpanCompact(String ritTagKey, Map<String, ? extends List<ECRitTag>> map, List<? extends ECUrlModel> list, String str, float f, float f2, TextView tv) {
        List<ECRitTag> list2;
        Intrinsics.checkNotNullParameter(ritTagKey, "ritTagKey");
        Intrinsics.checkNotNullParameter(tv, "tv");
        if (map != null && (list2 = map.get(ritTagKey)) != null && (!list2.isEmpty())) {
            return buildPicturesTextSpanNew(ritTagKey, map, str, f, f2, tv);
        }
        return buildPicturesTextSpan(list, str, f, f2, tv, null);
    }
}
